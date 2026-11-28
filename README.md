# 真实核电（Real Nuclear）

Create 的核工业附属模组，目标平台 **Minecraft 1.20.1 + Forge**。当前版本 `0.1.0-alpha`，仅为启动骨架。

## 状态

- [x] 1.20.1 Forge 工程骨架、mod ID `real_nuclear`、MIT 许可
- [ ] 构建与依赖验证（尚未在可联网环境中编译）
- [ ] 核燃料、反应堆、换热、锅炉、汽轮机等玩法
- [ ] 事故、辐射、乏燃料

## 参考与借鉴

玩法思路参考了 IKSXH 的 *Create: Nuclear Industry*（1.21.1 NeoForge）。本项目是独立重写，不继承其代码或 Logo。版本、加载器与 API 均已改为 1.20.1 Forge，因此不能直接复用原代码。详见 [NOTICE.md](NOTICE.md)。

## 环境

| 组件 | 版本 |
| :--- | :--- |
| Minecraft | 1.20.1 |
| Forge | 47.4.29 |
| Create | 6.0.8-289 |
| Flywheel | 1.0.5 |
| Ponder | 1.0.91 |
| Registrate | MC1.20-1.3.3 |
| Mappings | Parchment 2023.09.03 |
| Java | 17 |

## 构建

```bash
./gradlew build
```

> 注意：`build.gradle` 中的 ForgeGradle 版本、Forge 版本与 Create 依赖坐标尚未经过构建验证，首次构建时可能需要调整。

## 许可

MIT，见 [LICENSE](LICENSE)。
