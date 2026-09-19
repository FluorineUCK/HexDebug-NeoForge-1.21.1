# NeoForge / Hex Casting pre53 port

Minecraft **1.21.1**, NeoForge **21.1.234**, Java **21**, Hex Casting **0.12.0-devel-pre-53** exactly.

Upstream: https://github.com/object-Object/HexDebug.git

Accepted upstream commit: `8faa1a43983953867b68fd91eb3775d568e53cad`. Previous published branch is retained as `pre39`; this branch starts at `de806cf369b4dc4322d5123ee46b45d5f956be3a`.

## Release artifacts

| Mod ID | File | SHA-256 |
|---|---|---|
| `hexdebug` | `hexdebug-neoforge-0.9.0+1.21.1-SNAPSHOT.jar` | `2265f12b649288bb6b8cc6512d8c74bf1c1559fd697fb5247ec3171a56b579ba` |

## Building

This source tree mirrors the validated development project. Third-party JARs and local Gradle caches are intentionally not committed. Existing `libs/` references and sibling-workspace build inputs must be supplied as declared by the Gradle scripts; an empty standalone clone is not claimed to be a complete offline build environment. The Release contains the validated ordinary runtime JAR(s), not API/source/test JARs.

Upstream CI workflows targeting other loaders are omitted from this publication branch rather than allowed to publish unrelated artifacts.

## Verification

Per-mod core tests were completed in the development workspace. The frozen cohort additionally passed dedicated-server/real-client loading, registered dynamic-registry spell execution, TCP interaction, and native save/new-JVM restore. This is not an assertion that every possible gameplay permutation was tested.

## Documentation and attribution

Original root licenses and attributed `upstream-docs/` are retained. That directory preserves the historical documentation snapshot from the prior publication; the accepted current source commit is stated above. Inherited upstream build/loader instructions may describe a different platform.


## Runtime dependency declarations

These rows are extracted from the released JAR metadata; the tested cohort uses NeoForge 21.1.234 even when a declaration allows an earlier minimum.

| Mod | Dependency | Type | Version range | Side |
|---|---|---|---|---|
| `hexdebug` | `neoforge` | required | `[21.1.234,)` | BOTH |
| `hexdebug` | `minecraft` | required | `[1.21.1,1.21.2)` | BOTH |
| `hexdebug` | `architectury` | required | `[13.0.8,)` | BOTH |
| `hexdebug` | `kotlinforforge` | required | `[5.12.0,)` | BOTH |
| `hexdebug` | `cloth_config` | required | `[15.0.130,)` | BOTH |
| `hexdebug` | `hexcasting` | required | `[0.12.0-devel-pre-53]` | BOTH |
| `hexdebug` | `emi` | optional | `[1.1.22+1.21.1,)` | CLIENT |
