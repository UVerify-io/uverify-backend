# Changelog

## [1.25.1](https://github.com/UVerify-io/uverify-backend/compare/v1.25.0...v1.25.1) (2026-12-23)


### Bug Fixes

* **test:** bump Yano to 0.1.0-pre22 and cardano-client-lib to 0.8.0-pre8 for the yaci block-fetch fixes ([6a685ba](https://github.com/UVerify-io/uverify-backend/commit/6a685bae88ce32090ce4c0b5e825dc95ea6d94ed))
* **test:** keep block-fetch ranges set while a batch streams (bloxbean/yaci[#264](https://github.com/UVerify-io/uverify-backend/issues/264)) ([edc2fb9](https://github.com/UVerify-io/uverify-backend/commit/edc2fb9cdede1df24b0ff7761a6973bdd8b3b3e1))
* **test:** keep the scalus ledger engine on Yano 0.1.0-pre22 ([8d2830e](https://github.com/UVerify-io/uverify-backend/commit/8d2830ebe794c3ea7c983140bb256fa015efae15))
* **test:** keep Yano's UTXO lag task from racing snapshot restores ([752cb7c](https://github.com/UVerify-io/uverify-backend/commit/752cb7cb8fa255d7d13409a0765ed1dae2dfe4b5))

## [1.25.0](https://github.com/UVerify-io/uverify-backend/compare/v1.24.3...v1.25.0) (2026-12-13)


### Features

* **aym:** chapter progress endpoint for story restore ([dbd1314](https://github.com/UVerify-io/uverify-backend/commit/dbd1314a27d123caa54ba1a947c1641174f194c5))
* **aym:** chapter progress endpoint for story restore ([daefee7](https://github.com/UVerify-io/uverify-backend/commit/daefee726635816fe16c06b675eec08e3b88fb10))
* **aym:** compute completion certificate on demand instead of storing it ([3ae8930](https://github.com/UVerify-io/uverify-backend/commit/3ae8930b48d68eb1275dce587ac90ebda0203af8))
* **aym:** data minimisation and 24-month retention ([b27d42b](https://github.com/UVerify-io/uverify-backend/commit/b27d42be7f28c2170b76d871793510d68b01059c))
* **aym:** data minimisation and 24-month retention ([9d28b6f](https://github.com/UVerify-io/uverify-backend/commit/9d28b6f4bd866a647f0083c990c54f725e754008))


### Bug Fixes

* **aym:** renumber chapter progress migration to V12, move bookmark logic into service ([4858533](https://github.com/UVerify-io/uverify-backend/commit/4858533b15d249c2198771b6d544766d225fd53d))

## [1.24.3](https://github.com/UVerify-io/uverify-backend/compare/v1.24.2...v1.24.3) (2026-10-22)


### Bug Fixes

* build the docker image with JDK 25 ([9ece22b](https://github.com/UVerify-io/uverify-backend/commit/9ece22b98e7e694f90f64262b50977215531b889))
* build the docker image with JDK 25 ([5bc1dd0](https://github.com/UVerify-io/uverify-backend/commit/5bc1dd0113f7ef45c06629701c04436d28005460))

## [1.24.2](https://github.com/UVerify-io/uverify-backend/compare/v1.24.1...v1.24.2) (2026-10-22)


### Bug Fixes

* restart the devnet sync when the indexer stalls in tests ([7b45fce](https://github.com/UVerify-io/uverify-backend/commit/7b45fcea4ac8a7a8a3d148e419cf7b3c9e2f0b20))
* restart the devnet sync when the indexer stalls in tests ([8ae0e17](https://github.com/UVerify-io/uverify-backend/commit/8ae0e17e7ab3162b56d5fa033e6dbe5bd925215b))
* verify the KERI binding proof before reporting keriVerified ([dc160ac](https://github.com/UVerify-io/uverify-backend/commit/dc160ac93b8815dd57e407f64b0e99265166d08a))
* verify the KERI binding proof before reporting keriVerified ([f7c0188](https://github.com/UVerify-io/uverify-backend/commit/f7c0188f3493a934b7697acdb63d980817702fac))

## [1.24.1](https://github.com/UVerify-io/uverify-backend/compare/v1.24.0...v1.24.1) (2026-09-23)


### Bug Fixes

* do not cache the state contract reward address fallback ([6482f6d](https://github.com/UVerify-io/uverify-backend/commit/6482f6d4f58de7fa0275be0848179aa6d10e4ed0))
* flush JPA changes made inside yaci-store block transactions ([b391671](https://github.com/UVerify-io/uverify-backend/commit/b391671521150204e3bfb6f15173ea259bca6813))

## [1.24.0](https://github.com/UVerify-io/uverify-backend/compare/v1.23.0...v1.24.0) (2026-09-18)


### Features

* reject oversized batches and transactions at build time ([8df3c2d](https://github.com/UVerify-io/uverify-backend/commit/8df3c2d05ac6499aa034a1e734542fd3c20826e4))


### Bug Fixes

* count cardano academy badges as student certification ([00d60f8](https://github.com/UVerify-io/uverify-backend/commit/00d60f8a6ab749c3c3e02088d12488d32778200c))

## [1.23.0](https://github.com/UVerify-io/uverify-backend/compare/v1.22.2...v1.23.0) (2026-08-23)


### Features

* **aym:** 48h MPF root anchoring and registration certificates ([27a3ba7](https://github.com/UVerify-io/uverify-backend/commit/27a3ba78af0e4c43d94b613792b8ab171a44e6eb))
* **aym:** AYM Vision extension — Phase B (B1–B7) ([091461b](https://github.com/UVerify-io/uverify-backend/commit/091461bfd2fa6665552a75743ba9c7e088fd6187))
* **aym:** B2 user registry + content endpoints ([06927d7](https://github.com/UVerify-io/uverify-backend/commit/06927d74bdf4d38442cd70a3d5b2324190d669bb))
* **aym:** B3 voucher creation (master) and atomic redemption ([8a70ba8](https://github.com/UVerify-io/uverify-backend/commit/8a70ba834aead7a95edbcc2f954787cfd9616ac6))
* **aym:** B4 Stripe checkout session verification and content grant ([2e95bc0](https://github.com/UVerify-io/uverify-backend/commit/2e95bc05fb177f45da66203a5a17ee6e09f588be))
* **aym:** B7 public profile endpoint and cached course material proxy ([4498a9e](https://github.com/UVerify-io/uverify-backend/commit/4498a9e59f232b94b364d12b93ee3a2d220af845))
* **aym:** keep MPF in sync with ownership changes ([c663231](https://github.com/UVerify-io/uverify-backend/commit/c663231b07d42a9a42f537d8ca11f8da14597dee))
* **aym:** MPF over user content state with proofs ([7411931](https://github.com/UVerify-io/uverify-backend/commit/7411931c63b0453ef34cdcb008a7d43ed3d06351))
* **aym:** nonce challenge + Ed25519 handshake verification ([fe78e44](https://github.com/UVerify-io/uverify-backend/commit/fe78e44d1a6200110914bbabaa9f1872d7fa83b4))
* **aym:** public profile endpoint and cached course material proxy ([fef6e51](https://github.com/UVerify-io/uverify-backend/commit/fef6e511f1f0dc5fa02ae361b988e05e5ce19e9b))
* **aym:** voucher notes, Stripe hash fix, content signature fix ([4469679](https://github.com/UVerify-io/uverify-backend/commit/4469679ae35e74b6aa9053a7205f1daea184dc77))


### Bug Fixes

* **aym:** align HTTP header names with frontend (X-Aym-Public-Key) ([e112622](https://github.com/UVerify-io/uverify-backend/commit/e112622b948701a146f7c5689035baa4c6d7b2bc))

## [1.22.2](https://github.com/UVerify-io/uverify-backend/compare/v1.22.1...v1.22.2) (2026-08-07)


### Bug Fixes

* reload the proxy library utxo lazily when building the upgrade tx ([2565f30](https://github.com/UVerify-io/uverify-backend/commit/2565f309db708b8c6d848ff535a31053b5b3815c))
* reload the proxy library utxo lazily when building the upgrade tx ([f07f744](https://github.com/UVerify-io/uverify-backend/commit/f07f744511c4141596d0130c3610d6c227d857fb))

## [1.22.1](https://github.com/UVerify-io/uverify-backend/compare/v1.22.0...v1.22.1) (2026-08-01)


### Bug Fixes

* upgrade yaci-store 0.1.6 to 2.0.2.1 for post-PV11 preprod sync ([57ddd42](https://github.com/UVerify-io/uverify-backend/commit/57ddd4246ec93476812d923f83a5ca9a04b2881c))
* upgrade yaci-store 0.1.6 to 2.0.2.1 for post-PV11 preprod sync ([2e08450](https://github.com/UVerify-io/uverify-backend/commit/2e08450651b24f77d54c4d89f2586563c6eea524))

## [1.22.0](https://github.com/UVerify-io/uverify-backend/compare/v1.21.0...v1.22.0) (2026-07-16)


### Features

* add short_link table, entity and repositories ([0c7d2eb](https://github.com/UVerify-io/uverify-backend/commit/0c7d2ebd0706d0a5e1ccac031010b6372bdaabea))
* derive deterministic base62 short codes from certificate hashes ([b363824](https://github.com/UVerify-io/uverify-backend/commit/b363824c4f033517b139491e9f49a852a18b8564))
* derive open graph data from certificate metadata with verified placeholders ([102d96d](https://github.com/UVerify-io/uverify-backend/commit/102d96ddc93990cf0a0df48b0062d4024242c7b5))
* port update policy resolution from the UI reference implementation ([1589940](https://github.com/UVerify-io/uverify-backend/commit/1589940d41e38020f4c400f3689a3b605ea84931))
* resolve short codes to certificate hashes with lazy mapping ([9f6474c](https://github.com/UVerify-io/uverify-backend/commit/9f6474c9adb1d8b6208a66036cc093b7770e81b9))
* resolve state script versions dynamically from the on-chain library ([6b9d757](https://github.com/UVerify-io/uverify-backend/commit/6b9d75794aff3fc178f14fe83e92286479f0b3d1))
* serve short link previews with open graph tags and redirect ([ec15acf](https://github.com/UVerify-io/uverify-backend/commit/ec15acff545eb3b19f1f230d21cdab020956b676))


### Bug Fixes

* fall back to unfiltered utxo paging when resolving the state utxo ([ad0ab82](https://github.com/UVerify-io/uverify-backend/commit/ad0ab827da2edd8c142caf17edc6e81fec8b967f))
* handle concurrent short link creation on first resolve ([2e9169c](https://github.com/UVerify-io/uverify-backend/commit/2e9169c4e5c05ffc754120f2938f48cf4fef528a))
* ignore malformed certificate hashes during short link resolution ([7498f0b](https://github.com/UVerify-io/uverify-backend/commit/7498f0b2afd3c17534fb9c207d43ca6133ada9fc))
* initialize short link builder defaults and clear persistence context on click updates ([755dbd2](https://github.com/UVerify-io/uverify-backend/commit/755dbd2e9266002bbbf71c67ef89e73b1d207b37))
* keep salted param values in og:url so re-shared links stay verifiable ([fc2f570](https://github.com/UVerify-io/uverify-backend/commit/fc2f5702ff45a080ee4a9e1b4f67e86c8f5d52e5))
* page through proxy address utxos when resolving the state utxo ([47c3b97](https://github.com/UVerify-io/uverify-backend/commit/47c3b972753c90f242678de992e407b21f3b4bb6))
* resolve proxy state utxo from a full page of address utxos ([c88f237](https://github.com/UVerify-io/uverify-backend/commit/c88f237a42f0c456b703d6ec74a789b9aa7a692e))

## [1.21.0](https://github.com/UVerify-io/uverify-backend/compare/v1.20.0...v1.21.0) (2026-07-05)


### Features

* resolve uv_tid alias for the certificate template id ([3559ea4](https://github.com/UVerify-io/uverify-backend/commit/3559ea4c3ee70d33ef599e149f1f913a174aedd9))
* resolve uv_tid alias for the certificate template id ([cd24638](https://github.com/UVerify-io/uverify-backend/commit/cd2463800e6066c58a75f4a2c64779bbe3cf5fc8))

## [1.20.0](https://github.com/UVerify-io/uverify-backend/compare/v1.19.1...v1.20.0) (2026-07-04)


### Features

* **stats:** add categorize helper and streaming extra projection ([6800b03](https://github.com/UVerify-io/uverify-backend/commit/6800b037a303babd30804901dd769067da9bddc4))
* **stats:** add CROSS_CHAIN_ATTESTATION category for blockforce template ([0265ae7](https://github.com/UVerify-io/uverify-backend/commit/0265ae7a17eefa3ebaaadae27d69309c9a41c3de))
* **stats:** add uverify_statistic table, entity, and repository ([b2c7d93](https://github.com/UVerify-io/uverify-backend/commit/b2c7d9391f19700973c8d7cdbdb3779b92e73890))
* **stats:** serve precomputed stats from table, recompute on 10-minute schedule ([4271e52](https://github.com/UVerify-io/uverify-backend/commit/4271e52e55245f062cde033898de45d80435887e))


### Bug Fixes

* **stats:** count transaction fee once per transaction, not per certificate ([0c35c15](https://github.com/UVerify-io/uverify-backend/commit/0c35c157aad83473956a211d7d289a5fa6ece55c))

## [1.19.1](https://github.com/UVerify-io/uverify-backend/compare/v1.19.0...v1.19.1) (2026-06-07)


### Bug Fixes

* repair faucet wait behavior by making sure that also faucet address utxos will be processed ([bc5f4b0](https://github.com/UVerify-io/uverify-backend/commit/bc5f4b0a5ce1af06582be09e1d367cea60a8eec3))

## [1.19.0](https://github.com/UVerify-io/uverify-backend/compare/v1.18.0...v1.19.0) (2026-05-27)


### Features

* add clear error messages for bad requests ([9379af6](https://github.com/UVerify-io/uverify-backend/commit/9379af66dd4e24f528e98b4bb0cea5f759e6adbf))

## [1.18.0](https://github.com/UVerify-io/uverify-backend/compare/v1.17.1...v1.18.0) (2026-05-27)


### Features

* add tests around bootstrap datum with restricted access ([df479c7](https://github.com/UVerify-io/uverify-backend/commit/df479c7fcc676f7f2845751cc952288d42e8a560))


### Bug Fixes

* adjust sql structure to add h2 support ([314b3e3](https://github.com/UVerify-io/uverify-backend/commit/314b3e3270b08a14b158dcb57dc609067cc81d94))
* allow having more uverify transactions in the same block ([5798fdf](https://github.com/UVerify-io/uverify-backend/commit/5798fdfebe481a819facf0b3f0a7923b2446ed31))

## [1.17.1](https://github.com/UVerify-io/uverify-backend/compare/v1.17.0...v1.17.1) (2026-05-24)


### Bug Fixes

* register cache names ([13dbe9c](https://github.com/UVerify-io/uverify-backend/commit/13dbe9c353b7af47a9b9d704d636e615c576a93b))

## [1.17.0](https://github.com/UVerify-io/uverify-backend/compare/v1.16.0...v1.17.0) (2026-05-24)


### Features

* add keri based identity and credential registration and validation ([93e23b7](https://github.com/UVerify-io/uverify-backend/commit/93e23b72d3d4137b03985dd30bf21348c7f4cdf3))


### Bug Fixes

* prevent confirming transaction before also confirmed by blockfrost ([02aacad](https://github.com/UVerify-io/uverify-backend/commit/02aacad96dcd8723297baf27d1d375e549525f7f))

## [1.16.0](https://github.com/UVerify-io/uverify-backend/compare/v1.15.0...v1.16.0) (2026-05-16)


### Features

* enable ip rate limits and max request body size for the production environment ([f611b0f](https://github.com/UVerify-io/uverify-backend/commit/f611b0f1d75eecb33f895ce0dd3065ad678a7a68))


### Bug Fixes

* keep an eye on threads and enable virtual threads and caching to protect the service and host machine. Fixes [#49](https://github.com/UVerify-io/uverify-backend/issues/49) ([69b94d3](https://github.com/UVerify-io/uverify-backend/commit/69b94d3b54240c90d54018bb627b8cb4eaa05a1d))

## [1.15.0](https://github.com/UVerify-io/uverify-backend/compare/v1.14.2...v1.15.0) (2026-05-16)


### Features

* allow fetching from different source than backend service ([11f24bc](https://github.com/UVerify-io/uverify-backend/commit/11f24bcbc3bfb8465cab38353addddc7916da6e3))
* implement a better utxo management and proper error messages ([a151dc8](https://github.com/UVerify-io/uverify-backend/commit/a151dc8e7d79598caceedd8762613dbe95c4ce3c))
* implement a better utxo management and proper error messages ([da5ea3f](https://github.com/UVerify-io/uverify-backend/commit/da5ea3faf0611688e3d4663ea330f01f13408fb1))

## [1.14.2](https://github.com/UVerify-io/uverify-backend/compare/v1.14.1...v1.14.2) (2026-04-24)


### Bug Fixes

* finding more than one state if the other is not fully consumed ([eeba5e8](https://github.com/UVerify-io/uverify-backend/commit/eeba5e82a64752ebd5032df552dc45c55f159238))

## [1.14.1](https://github.com/UVerify-io/uverify-backend/compare/v1.14.0...v1.14.1) (2026-04-24)


### Bug Fixes

* fork new state once the transactions of a state are fully consumed ([5578804](https://github.com/UVerify-io/uverify-backend/commit/5578804b90b56e56fc24822ee9d0108c2f85ee80))

## [1.14.0](https://github.com/UVerify-io/uverify-backend/compare/v1.13.2...v1.14.0) (2026-04-23)


### Features

* select the bootstrap datum and auto fork if no state is available ([95a2e7b](https://github.com/UVerify-io/uverify-backend/commit/95a2e7bcf445bfeea896f2bff04e1fabe175fce9))

## [1.13.2](https://github.com/UVerify-io/uverify-backend/compare/v1.13.1...v1.13.2) (2026-04-21)


### Bug Fixes

* make tokenizable and fractionized api work with new contract versions ([8aef9d2](https://github.com/UVerify-io/uverify-backend/commit/8aef9d222dc6db63fbe4f56e7d9bcc81a0dff85d))

## [1.13.1](https://github.com/UVerify-io/uverify-backend/compare/v1.13.0...v1.13.1) (2026-04-05)


### Bug Fixes

* set uverify validator hash in backend ([96837d1](https://github.com/UVerify-io/uverify-backend/commit/96837d1e658f3915c4b39e3cdf49a70d59b0a486))

## [1.13.0](https://github.com/UVerify-io/uverify-backend/compare/v1.12.1...v1.13.0) (2026-03-31)


### Features

* add fractionized and tokenizable certificates ([992f7d6](https://github.com/UVerify-io/uverify-backend/commit/992f7d6d97907e753797498ad9e6abc381c113fe))
* certificates can now be tokenized and fractionized ([bb58f4f](https://github.com/UVerify-io/uverify-backend/commit/bb58f4f074e05809925c86418b42503f682b083c))


### Bug Fixes

* remove unused cert token ([7646e7a](https://github.com/UVerify-io/uverify-backend/commit/7646e7a0f4af7edda04d33eaf19a9632cc84e4ea))

## [1.12.1](https://github.com/UVerify-io/uverify-backend/compare/v1.12.0...v1.12.1) (2026-03-13)


### Bug Fixes

* add logging to endpoints to avoid 500er without internal messages ([80f0004](https://github.com/UVerify-io/uverify-backend/commit/80f00049f9a9b0c9e0e8dc6f3b15cd4b906e2a60))

## [1.12.0](https://github.com/UVerify-io/uverify-backend/compare/v1.11.3...v1.12.0) (2026-03-11)


### Features

* enhance api docs and apply best practices ([0909451](https://github.com/UVerify-io/uverify-backend/commit/090945111788e9ebf26fef7d0c3adc4bf97e9d3e))
* return boostrap information as part of the certificate data ([f039953](https://github.com/UVerify-io/uverify-backend/commit/f0399531487ae792cfdba9eba5a3b60106c5c16f))

## [1.11.3](https://github.com/UVerify-io/uverify-backend/compare/v1.11.2...v1.11.3) (2026-03-05)


### Bug Fixes

* repair broken import ([6822729](https://github.com/UVerify-io/uverify-backend/commit/68227298aeea993f9a554355f531ba230f1e6d3e))

## [1.11.2](https://github.com/UVerify-io/uverify-backend/compare/v1.11.1...v1.11.2) (2026-03-05)


### Bug Fixes

* repair broken import ([2b49004](https://github.com/UVerify-io/uverify-backend/commit/2b49004037213a2c0c57b02b543a9b6484f09c6a))

## [1.11.1](https://github.com/UVerify-io/uverify-backend/compare/v1.11.0...v1.11.1) (2026-03-05)


### Bug Fixes

* use latest utxo set in transaction building ([8419310](https://github.com/UVerify-io/uverify-backend/commit/8419310e9dd9d0d390ee7e212dc4c03aa4467b81))

## [1.11.0](https://github.com/UVerify-io/uverify-backend/compare/v1.10.1...v1.11.0) (2026-03-05)


### Features

* add transaction verification endpoint ([5cccada](https://github.com/UVerify-io/uverify-backend/commit/5cccadaae752aad7a9cb5c475d2cf413eb346d15))

## [1.10.1](https://github.com/UVerify-io/uverify-backend/compare/v1.10.0...v1.10.1) (2026-03-05)


### Bug Fixes

* split the faucet utxos correctly ([633f717](https://github.com/UVerify-io/uverify-backend/commit/633f7173c4fa118545744392b4814afc8dbca67b))

## [1.10.0](https://github.com/UVerify-io/uverify-backend/compare/v1.9.0...v1.10.0) (2026-03-04)


### Features

* introduce a testnet faucet for UVerify to make the onboarding more frictionless ([dcaac1c](https://github.com/UVerify-io/uverify-backend/commit/dcaac1c2a1bde91617f09912332e8e6863570892))

## [1.9.0](https://github.com/UVerify-io/uverify-backend/compare/v1.8.0...v1.9.0) (2026-03-01)


### Features

* make network depended constants optional environment variables ([18eb555](https://github.com/UVerify-io/uverify-backend/commit/18eb5553bdb21139729f2875621d254bdbb04668))

## [1.8.0](https://github.com/UVerify-io/uverify-backend/compare/v1.7.0...v1.8.0) (2026-02-18)


### Features

* introduce a library service and fetching deployments automatically from the chain. Closes [#25](https://github.com/UVerify-io/uverify-backend/issues/25) ([dd300a4](https://github.com/UVerify-io/uverify-backend/commit/dd300a4720beddd883616a4158ce08d0f8363a78))

## [1.7.0](https://github.com/UVerify-io/uverify-backend/compare/v1.6.0...v1.7.0) (2026-02-11)


### Features

* add new contracts and minting logic ([345a217](https://github.com/UVerify-io/uverify-backend/commit/345a217993e4f639af959f4dff239f24064b55b1))
* rewrite transaction controller to use UVerify v2 contracts ([c10030c](https://github.com/UVerify-io/uverify-backend/commit/c10030cefadafa68e9fb87f8b58c710187039829))


### Bug Fixes

* apply fee in the correct state update ([3615851](https://github.com/UVerify-io/uverify-backend/commit/3615851e92eb571dd9deb67fababa699f86f6467))

## [1.6.0](https://github.com/UVerify-io/uverify-backend/compare/v1.5.1...v1.6.0) (2025-08-13)


### Features

* Just store the important utxos and transactions. This decreases the space needed from >13GB to ~5MB.

* add statistics endpoint to collect UVerify total fees and certificate use-cases ([1a6234a](https://github.com/UVerify-io/uverify-backend/commit/1a6234ae320545c5d6ebb0d3583fd70861d57160))

## [1.5.1](https://github.com/UVerify-io/uverify-backend/compare/v1.5.0...v1.5.1) (2025-06-03)


### Bug Fixes

* write N/A to spreadsheet if beneficiary signing date is empty ([f944217](https://github.com/UVerify-io/uverify-backend/commit/f944217410838fdc7e9809d670213df24949ef83))

## [1.5.0](https://github.com/UVerify-io/uverify-backend/compare/v1.4.6...v1.5.0) (2025-05-30)


### Features

* make file logging optional ([dd6d442](https://github.com/UVerify-io/uverify-backend/commit/dd6d442bbcbc3ee7d3d894892834ae7ce16d0aa9))

## [1.4.6](https://github.com/UVerify-io/uverify-backend/compare/v1.4.5...v1.4.6) (2025-05-30)


### Bug Fixes

* exclude BeneficiarySigningDate from google sheet ([66459dd](https://github.com/UVerify-io/uverify-backend/commit/66459dd30a9c90defa995a4e1cb527cf8e06e961))
* exclude BeneficiarySigningDate from google sheet ([00e5227](https://github.com/UVerify-io/uverify-backend/commit/00e52275599008b87d7330ab502796ffc55dfb79))
* formatDate process nullable ([fd70b90](https://github.com/UVerify-io/uverify-backend/commit/fd70b90a5867451afaa3768b42743e738ebb1fef))
* set BeneficiarySigningDate as nullable ([b756576](https://github.com/UVerify-io/uverify-backend/commit/b756576c4dd985f70779ee6a071083d7f2d5c63e))
* sql table to have nullable ([49d24f5](https://github.com/UVerify-io/uverify-backend/commit/49d24f52b777e4031db5d907354b996666757e76))

## [1.4.5](https://github.com/UVerify-io/uverify-backend/compare/v1.4.4...v1.4.5) (2025-05-29)


### Bug Fixes

* add log level configuration and log error in tadamon controller ([7054eab](https://github.com/UVerify-io/uverify-backend/commit/7054eabff771f6bdaabbe01b97e57d15c9994333))

## [1.4.4](https://github.com/UVerify-io/uverify-backend/compare/v1.4.3...v1.4.4) (2025-05-26)


### Bug Fixes

* **tadamon:** make beneficiary signing date optional ([820158a](https://github.com/UVerify-io/uverify-backend/commit/820158ac9ae7e02891879e8fbfad33a3caf43503))

## [1.4.3](https://github.com/UVerify-io/uverify-backend/compare/v1.4.2...v1.4.3) (2025-05-24)


### Bug Fixes

* store transaction id from value instead of a message coming from the response ([ae2280b](https://github.com/UVerify-io/uverify-backend/commit/ae2280b0b8f317899ea62d500c3f23a40bea0189))

## [1.4.2](https://github.com/UVerify-io/uverify-backend/compare/v1.4.1...v1.4.2) (2025-05-22)


### Bug Fixes

* **tadamon:** apply blake2b hash function before comparing vkey witness ([880682c](https://github.com/UVerify-io/uverify-backend/commit/880682c82bab2f04af2cea92ececd59a136a6642))

## [1.4.1](https://github.com/UVerify-io/uverify-backend/compare/v1.4.0...v1.4.1) (2025-05-17)


### Bug Fixes

* repair release and build pipeline ([9ac9036](https://github.com/UVerify-io/uverify-backend/commit/9ac9036c3bf189145effd6fbeb1d4e3e81265723))

## [1.4.0](https://github.com/UVerify-io/uverify-backend/compare/v1.3.0...v1.4.0) (2025-05-17)


### Features

* **transaction:** make witness set optional if vkey witness is included in the transaction ([3c80e73](https://github.com/UVerify-io/uverify-backend/commit/3c80e73241f0ed74a51fd9a5e24e2d86fc03969d))

## [1.3.0](https://github.com/UVerify-io/uverify-backend/compare/v1.2.0...v1.3.0) (2025-05-10)


### Features

* create schema for storing transaction data for resubmission ([1105f0c](https://github.com/UVerify-io/uverify-backend/commit/1105f0c16c495994379bbfd55f249e37995fd5c9))
* implement google sheets service for writing certificate changes to a google spreadsheet ([f7c5055](https://github.com/UVerify-io/uverify-backend/commit/f7c5055d5f3a9ebcd219ae6820f7d3a0c762bb19))
* update google sheet on rollback ([ea765b9](https://github.com/UVerify-io/uverify-backend/commit/ea765b91b8cae3865449dffab6a28069b1ebc021))


### Bug Fixes

* add new variables to generated env file ([88c4178](https://github.com/UVerify-io/uverify-backend/commit/88c41787399788dfc889ef820e10a5c232b3be33))
* update test pipeline and exclude tadamon extension ([ceff8c9](https://github.com/UVerify-io/uverify-backend/commit/ceff8c9e142d9908a50346e3040e32c51c08fe0a))

## [1.2.0](https://github.com/UVerify-io/uverify-backend/compare/v1.1.0...v1.2.0) (2025-05-04)


### Features

* add config for postgres database ([13450a3](https://github.com/UVerify-io/uverify-backend/commit/13450a3d88de13d620941339e2f11d6aeb778393))
* make facilitator mnemonic optional ([c2d17ee](https://github.com/UVerify-io/uverify-backend/commit/c2d17eecb28fd0c84371f26b4bcf03656e1a5a85))

## [1.1.0](https://github.com/UVerify-io/uverify-backend/compare/v1.0.0...v1.1.0) (2025-05-03)


### Features

* release first public version of UVerify backend under AGPL license ([49ac60a](https://github.com/UVerify-io/uverify-backend/commit/49ac60a46e46273d7802aa5557398c307d6564ff))


### Bug Fixes

* DockerHub should now receive a correct image ([cf02e8f](https://github.com/UVerify-io/uverify-backend/commit/cf02e8fe1c727535f78743f1db858d399a8486e7))
