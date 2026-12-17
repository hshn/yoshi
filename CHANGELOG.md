# Changelog

## [0.7.0](https://github.com/hshn/yoshi/compare/v0.6.0...v0.7.0) (2026-12-17)


### Features

* accept a cursor-derived path in .at on Either ([#271](https://github.com/hshn/yoshi/issues/271)) ([04569b9](https://github.com/hshn/yoshi/commit/04569b9e0d2103055451cdddbdaf239a0337b447))
* expose the input on ValidationCursor ([#269](https://github.com/hshn/yoshi/issues/269)) ([1dc04cd](https://github.com/hshn/yoshi/commit/1dc04cd5c7d794cf85fe6ba743ad1ed6c578516d))

## [0.6.0](https://github.com/hshn/yoshi/compare/v0.5.0...v0.6.0) (2026-10-22)


### Features

* build a Violations tree from keyed children ([#217](https://github.com/hshn/yoshi/issues/217)) ([aeae979](https://github.com/hshn/yoshi/commit/aeae979830adf4f587d6d970adb644aeebab074a))
* give a single result and a tuple the same continuation steps ([#225](https://github.com/hshn/yoshi/issues/225)) ([ff506fd](https://github.com/hshn/yoshi/commit/ff506fdcdb248181077861caa55c9b2db93f14e4))
* lift a smart constructor returning Either into a Validation ([#236](https://github.com/hshn/yoshi/issues/236)) ([661594a](https://github.com/hshn/yoshi/commit/661594a655d77a398dbaeef7dc5a37534bbbc4c7))
* place a cross-field rule's violation beside an input ([#237](https://github.com/hshn/yoshi/issues/237)) ([48ea40f](https://github.com/hshn/yoshi/commit/48ea40fffd6bb41ce4a2110b01fe9e10f94abfc4))

## [0.5.0](https://github.com/hshn/yoshi/compare/v0.4.0...v0.5.0) (2026-09-14)


### ⚠ BREAKING CHANGES

* move the Set validation instance from cats to core ([#214](https://github.com/hshn/yoshi/issues/214))
* move the zio.Chunk instances into a new yoshi-zio module ([#211](https://github.com/hshn/yoshi/issues/211))
* reach zio-prelude instances through import yoshi.* ([#204](https://github.com/hshn/yoshi/issues/204))

### Features

* move the Set validation instance from cats to core ([#214](https://github.com/hshn/yoshi/issues/214)) ([71c9b8f](https://github.com/hshn/yoshi/commit/71c9b8f1223798db9a698a8e4a3086798b69ea80))
* move the zio.Chunk instances into a new yoshi-zio module ([#211](https://github.com/hshn/yoshi/issues/211)) ([5e57cc7](https://github.com/hshn/yoshi/commit/5e57cc7bf0f3ba6a638ff04b4145cd5dc8446516))
* reach zio-prelude instances through import yoshi.* ([#204](https://github.com/hshn/yoshi/issues/204)) ([01fc39d](https://github.com/hshn/yoshi/commit/01fc39d0cb1df5c99f25d306594c60fc50cc0fb3))

## [0.4.0](https://github.com/hshn/yoshi/compare/v0.3.0...v0.4.0) (2026-09-09)


### ⚠ BREAKING CHANGES

* resolve validations by the exact output type ([#198](https://github.com/hshn/yoshi/issues/198))

### Features

* support cats data types as validation targets ([#203](https://github.com/hshn/yoshi/issues/203)) ([8c9e6f4](https://github.com/hshn/yoshi/commit/8c9e6f4eac4defab83c4d4ea8b1e0f7b9ed1459c))


### Bug Fixes

* resolve validations by the exact output type ([#198](https://github.com/hshn/yoshi/issues/198)) ([02094f4](https://github.com/hshn/yoshi/commit/02094f461ed41679f2dde310672db0ffb2a9acff))

## [0.3.0](https://github.com/hshn/yoshi/compare/v0.2.2...v0.3.0) (2026-08-27)


### Features

* validate an optional input into a required domain type ([#191](https://github.com/hshn/yoshi/issues/191)) ([89efbf5](https://github.com/hshn/yoshi/commit/89efbf5d089e6c9ef7febfc86ecd2022cd26c4a0))

## [0.2.2](https://github.com/hshn/yoshi/compare/v0.2.1...v0.2.2) (2026-08-22)


### Bug Fixes

* **deps:** update docusaurus monorepo to v3.10.2 ([#167](https://github.com/hshn/yoshi/issues/167)) ([2109bd1](https://github.com/hshn/yoshi/commit/2109bd125b5874f264bc6440d0c7d6dd4e13975d))
* **docs:** show latest stable release version instead of snapshot ([#153](https://github.com/hshn/yoshi/issues/153)) ([789f567](https://github.com/hshn/yoshi/commit/789f5677c089c98c230901b0dc8b11864564d23c))

## [0.2.1](https://github.com/hshn/yoshi/compare/v0.2.0...v0.2.1) (2026-06-15)


### Bug Fixes

* deny core-js build script to unblock pnpm v11 install ([#147](https://github.com/hshn/yoshi/issues/147)) ([b54c50d](https://github.com/hshn/yoshi/commit/b54c50dc72d7e3bf831aa9006346bf50e07467d3))
* **deps:** update docusaurus monorepo to v3.10.1 ([#130](https://github.com/hshn/yoshi/issues/130)) ([7c5ab55](https://github.com/hshn/yoshi/commit/7c5ab55feaaefec7866727ed054c98312324ea26))
* stop forcing repo-wide ESM that breaks devbox corepack ([#146](https://github.com/hshn/yoshi/issues/146)) ([cde65e4](https://github.com/hshn/yoshi/commit/cde65e40be16ff213cd054ed44ed956ae7a8f149))
* use yoshi-docs project id so docs build runs on sbt 2 ([#148](https://github.com/hshn/yoshi/issues/148)) ([cf0f758](https://github.com/hshn/yoshi/commit/cf0f758ef49fc752d21b543b0c43552479e8d0b9))

## [0.2.0](https://github.com/hshn/yoshi/compare/v0.1.0...v0.2.0) (2026-05-15)


### Features

* add contramap to Validation ([#85](https://github.com/hshn/yoshi/issues/85)) ([eddc9fa](https://github.com/hshn/yoshi/commit/eddc9fae9fd55ca17eb5ea2bb59f722406c56247))
* add documentation site with mdoc + Docusaurus ([#102](https://github.com/hshn/yoshi/issues/102)) ([b621593](https://github.com/hshn/yoshi/commit/b621593b789c323c9cef53ba17d097c429b629b6))
* add mapError to Validation ([#89](https://github.com/hshn/yoshi/issues/89)) ([5b8ec2f](https://github.com/hshn/yoshi/commit/5b8ec2f56c4ca139ee73f6fc03b8262e549a507a))
* add numeric validators (min, max, positive) ([#93](https://github.com/hshn/yoshi/issues/93)) ([56db66b](https://github.com/hshn/yoshi/commit/56db66b964fd0500fa638f656160f7ffbfaf4d89))
* add optional, Option/Seq auto-derivation for Validation ([#88](https://github.com/hshn/yoshi/issues/88)) ([1e6f0ff](https://github.com/hshn/yoshi/commit/1e6f0ff08a00ff62f95ed71f9a4eb096a90bc690))
* add orElse for fallback validation ([#90](https://github.com/hshn/yoshi/issues/90)) ([9792cc7](https://github.com/hshn/yoshi/commit/9792cc759b549905bd8dc8cf62537f7d4ffe2fe6))
* add Validation.cursor API with compile-time field name extraction ([#100](https://github.com/hshn/yoshi/issues/100)) ([d9a1d6e](https://github.com/hshn/yoshi/commit/d9a1d6e2d91a66b13257736e4b292efe17ae16fd))
* add Validation.succeed and Validation.fail ([#83](https://github.com/hshn/yoshi/issues/83)) ([c03e320](https://github.com/hshn/yoshi/commit/c03e3201e9b0839daefb761e09c405d90dc90b6c))
* add Violations.toList for tree flattening ([#87](https://github.com/hshn/yoshi/issues/87)) ([9da99fb](https://github.com/hshn/yoshi/commit/9da99fb8a854fea53561056bb399b33348de2f83))
* add zio-prelude module ([#97](https://github.com/hshn/yoshi/issues/97)) ([039dbc0](https://github.com/hshn/yoshi/commit/039dbc00c268b6f6fe6bb12950ef4586a7080962))
* initial implmentation ([#1](https://github.com/hshn/yoshi/issues/1)) ([be08589](https://github.com/hshn/yoshi/commit/be08589e93146551438ac7095399782cc991b0ff))
* parallelize validateN execution ([#57](https://github.com/hshn/yoshi/issues/57)) ([#81](https://github.com/hshn/yoshi/issues/81)) ([c13c0e9](https://github.com/hshn/yoshi/commit/c13c0e91d465be8efd49117441a83c4da5c1bb24))
* remove andValidate, keep &gt;&gt; for sequential composition ([#64](https://github.com/hshn/yoshi/issues/64)) ([#84](https://github.com/hshn/yoshi/issues/84)) ([01dfc44](https://github.com/hshn/yoshi/commit/01dfc441e7d438e5eb7d235aea4d8da10609c917))
* replace TupleOperationGenerator with typeclass-based tuple validation ([#76](https://github.com/hshn/yoshi/issues/76)) ([d9eb931](https://github.com/hshn/yoshi/commit/d9eb9310559f806ff724bcdc869e57a4ba9b744a))
* replace ValidateAsPartiallyApplied with ValidatedAs bridge typeclass ([#96](https://github.com/hshn/yoshi/issues/96)) ([5c13cb0](https://github.com/hshn/yoshi/commit/5c13cb09367b6f44cbcb4dbb852ad1556b4ef91d))
* replace ViolationFactory with direct error parameters ([#86](https://github.com/hshn/yoshi/issues/86)) ([8eb3e22](https://github.com/hshn/yoshi/commit/8eb3e223f08cd8a5a5ec15c769779cd25e3db622))
* seal Validation class and hide constructor ([#80](https://github.com/hshn/yoshi/issues/80)) ([01070e7](https://github.com/hshn/yoshi/commit/01070e79897e8d607ce775234532dd7857269503))
* sort violations by path for deterministic toList output ([#120](https://github.com/hshn/yoshi/issues/120)) ([b149335](https://github.com/hshn/yoshi/commit/b149335bd40c61a7011becb5f3a01747023e13aa))
* upgrade to scala3 ([#74](https://github.com/hshn/yoshi/issues/74)) ([d4fb8f0](https://github.com/hshn/yoshi/commit/d4fb8f06b5c716d6ee9b80697d63a2a46e92cb13))


### Bug Fixes

* avoid docusaurusCreateSite redirect overwriting index.html ([#108](https://github.com/hshn/yoshi/issues/108)) ([b4f0056](https://github.com/hshn/yoshi/commit/b4f0056d834ccc71ae120b7e4dadb95844c0ec2f))
* **ci:** force Scala version switch with ++! ([#110](https://github.com/hshn/yoshi/issues/110)) ([19b9b5b](https://github.com/hshn/yoshi/commit/19b9b5b7a46b8b4e18fbe9d375d9a1f61e8e9a99))
* **deps:** update react monorepo to v19 ([#107](https://github.com/hshn/yoshi/issues/107)) ([f88698e](https://github.com/hshn/yoshi/commit/f88698e9f7c2b06de760c1c6fcd25ca2a645df15))
* make |+| left-biased instead of throwing RuntimeException ([#77](https://github.com/hshn/yoshi/issues/77)) ([aabcf20](https://github.com/hshn/yoshi/commit/aabcf2055ef7932dc697c4fc3623a13c2b5f5d95))
* use blacklist approach for renovate minor automerge ([#55](https://github.com/hshn/yoshi/issues/55)) ([6d62ffe](https://github.com/hshn/yoshi/commit/6d62ffe61444dbf75885d1b9b7363590ead0527f))
* use correct package name for Scala in Renovate config ([#113](https://github.com/hshn/yoshi/issues/113)) ([ddd8df2](https://github.com/hshn/yoshi/commit/ddd8df2aa2eae39277b9767eb5559f05d9d9d85f))
