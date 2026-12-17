package yoshi

import yoshi.Violations.Path
import yoshi.Violations.Paths
import yoshi.internal.fieldNames
import yoshi.syntax.ValidatedAs

/** A cursor over a value of type `A` that provides field access with automatic path tracking.
  *
  * Obtained via [[Validation.cursor]]. The cursor extracts field names from accessor lambdas at compile time, so violations automatically
  * carry the correct path without manual `.at("field")` calls.
  *
  * {{{
  * Validation.cursor[FormInput] { c =>
  *   (
  *     c.validateAs[String](_.name),                    // path "name" derived from accessor
  *     c.validateAs[Int](_.age),                        // path "age" derived from accessor
  *     c.validateAs[String](_.address.zip),             // path "address.zip" (nested)
  *     c.field(_.name).at("alias").validateAs[String],  // path overridden to "alias"
  *   ).validateN { ... }
  * }
  * }}}
  *
  * Read [[value]] for input that needs no validation, such as a field passed through as it is or one that only picks a branch. Unlike
  * [[field]], it derives no path:
  *
  * {{{
  * Validation.cursor[AddRoleInput] { c =>
  *   (
  *     c.validateAs[TenantId](_.tenantId),
  *     c.validateAs[NonEmptyString](_.name),
  *   ).validateN { (tenantId, name) =>
  *     AddRole(tenantId, name, description = c.value.description)
  *   }
  * }
  * }}}
  *
  * @param value
  *   the input the cursor stands on, unvalidated
  *
  * @see
  *   [[Validation.cursor]] for the factory method
  * @see
  *   [[CursorField]] for the result of `field()`
  */
final class ValidationCursor[A](val value: A):

  /** Extract a field value and derive the path from the accessor at compile time.
    *
    * For nested accessors like `_.address.zip`, the full path is preserved.
    *
    * {{{
    * cursor.field(_.name)         // CursorField with path "name"
    * cursor.field(_.address.zip)  // CursorField with path "address.zip"
    * }}}
    */
  inline def field[B](inline f: A => B): CursorField[B] =
    new CursorField(f(value), Paths(fieldNames(f).map(Path.Key(_))))

  /** Validate a field in one step — extracts the field, validates it, and attaches the path.
    *
    * {{{
    * c.validateAs[String](_.name)
    * c.validateAs[Int](_.age)
    * c.validateAs[String](_.address.zip)  // nested paths supported
    * }}}
    *
    * Equivalent to `c.field(_.name).validateAs[String]`. Use [[field]] when you need to override the path with `.at()`.
    */
  inline def validateAs[B] = new CursorValidateAs[A, B](value)

  /** Derive the path of a field from the accessor at compile time, the same way [[field]] does, without reading the value.
    *
    * Use it to place a violation that no single field owns beside one of the inputs:
    *
    * {{{
    * (
    *   c.validateAs[Instant](_.since),
    *   c.validateAs[Instant](_.until),
    * ).andValidateAs[Period](c.path(_.until))
    * }}}
    *
    * Or to place the result for a value decided by more than one field, such as a header that takes precedence over a form field:
    *
    * {{{
    * c.value.headerClientId.orElse(c.value.clientId).validateAs[String].at(c.path(_.clientId))
    * }}}
    *
    * `.at` moves every violation of the result, so keep it off one that already carries its path, such as that of [[validateAs]].
    */
  inline def path[B](inline f: A => B): Paths =
    Paths(fieldNames(f).map(Path.Key(_)))

/** Intermediate class for `cursor.validateAs[B](_.field)`.
  *
  * Not intended for direct use; obtained via [[ValidationCursor.validateAs]].
  */
final class CursorValidateAs[A, B](private val underlying: A):
  inline def apply[F](inline f: A => F)(using va: ValidatedAs[F, B]): Either[Violations[va.Err], B] =
    val paths = Paths(fieldNames(f).map(Path.Key(_)))
    va.run(f(underlying)).left.map(_.asChild(paths))

/** A field value paired with its auto-derived path, obtained via [[ValidationCursor.field]].
  *
  * Call [[validateAs]] to run validation with the path automatically attached, or [[at]] to override the path before validating.
  *
  * {{{
  * cursor.field(_.name).validateAs[String]                     // path "name"
  * cursor.field(_.address.zip).validateAs[String]              // path "address.zip"
  * cursor.field(_.name).at("display_name").validateAs[String]  // path "display_name"
  * }}}
  *
  * @tparam B
  *   the field value type
  */
final class CursorField[B](val value: B, val path: Paths):

  /** Validate this field, automatically attaching the derived (or overridden) path to any violations. */
  def validateAs[C](using va: ValidatedAs[B, C]): Either[Violations[va.Err], C] =
    va.run(value).left.map(_.asChild(path))

  /** Override the auto-derived path.
    *
    * Returns a new [[CursorField]] with the same value but a different path. Useful when the domain field name differs from the input field
    * name.
    *
    * {{{
    * cursor.field(_.name).at("display_name").validateAs[String]
    * // violations will report path "display_name" instead of "name"
    * }}}
    */
  def at(customPath: String): CursorField[B] =
    new CursorField(value, Paths(List(Path.Key(customPath))))
