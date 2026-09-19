# HexDebug — Hex Casting pre53

Minecraft 1.21.1 · NeoForge 21.1.234 · Java 21 · **Hex Casting `0.12.0-devel-pre-53` exactly**.

Unofficial source port; upstream `8faa1a43983953867b68fd91eb3775d568e53cad` from https://github.com/object-Object/HexDebug.git. Original authorship/licenses retained. Source branch: `pre53`; `pre39` remains unchanged.

## 本批核心结果与覆盖边界

### hexdebug
**已通过（有界）**：拼接台持久化、Duplicate/Undo/Redo、缺失 OUT models 修复及真实 DAP initialize/step/restart/stepOut。
**补充覆盖，非当前阻断**：多人 DAP 会话隔离与各自调用栈；未发现具体失败。

## Artifacts

| File | SHA-256 |
|---|---|
| `hexdebug-neoforge-0.9.0+1.21.1-SNAPSHOT.jar` | `2265f12b649288bb6b8cc6512d8c74bf1c1559fd697fb5247ec3171a56b579ba` |

Install the dependencies declared in [PORTING.md](https://github.com/FluorineUCK/HexDebug-NeoForge-1.21.1/blob/pre53/PORTING.md). Independent test probes, API/source JARs and third-party dependency JARs are not release assets. Source builds require the declared local/sibling inputs; no standalone offline-build claim is made.
