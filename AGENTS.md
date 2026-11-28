# 真实核电：给本地 Agent 的工作说明

这是一个 Minecraft 1.20.1 Forge 模组，Create 为依赖。开始工作前先读本文件，再读 README.md。

## 项目基线（锁定，不要擅自升级）

- Minecraft 1.20.1，Forge 47.4.29
- Create 6.0.8-289（1.20.1 最终版本，6.0.9 不发布到 1.20.1）
- Flywheel 1.0.5，Ponder 1.0.91，Registrate MC1.20-1.3.3
- 映射：Parchment 2023.09.03
- Java 17（不是 21）
- mod ID：`real_nuclear`；包名：`io.github.realnuclear`
- 构建工具：ForgeGradle（插件版本见 build.gradle，首次构建可能需要核对）
- 版本以 gradle.properties 为准，不要擅自改动

不要把工程迁移到 NeoForge、1.21.x 或 Java 21。API 只使用 Forge 1.20.1 的写法：`DeferredRegister`、`RegistryObject`、`SimpleChannel`、`MinecraftForge.EVENT_BUS`。不要使用 `DataComponents`、`StreamCodec`、`CustomPacketPayload`、`DeferredHolder`、`RegisterPayloadHandler`，它们在 1.20.1 不存在。

## 来源与许可

- 本项目是独立重写。玩法思路参考过 IKSXH 的 *Create: Nuclear Industry*（MIT），但**不得复制其源代码、资源或 Logo**。
- 对方 Logo 为 All Rights Reserved，禁止使用。
- Create 的资源受其原许可约束，不要把 Create 的模型或贴图放进本仓库，除非确认许可允许。
- 新增文件默认采用 MIT。

## 编码约定

- 手写注释和 Javadoc 使用中文。
- 类名、方法名、注册 ID 保持英文。
- 每次改动后尽量运行 `./gradlew build`，并如实报告结果。
- 构建失败时，先报告错误，不要静默改依赖版本来"让它过"。

## 工作流程

- 当前处于 Alpha 骨架阶段。先让构建通过，再迁移玩法。
- 一次只做一个范围清晰的改动，并在提交信息中说明。
- 不要 push 到远程，除非用户明确要求。
