# AI 协作记录

## 一、统一验证任务

向两个工具发送完全相同的提示词，保证输入一致、结果可对比：

```text
我有一个 Maven 管理的 Java 8 项目，结构如下：
- pom.xml（groupId=com.example.hello，依赖 JUnit 4.13.2）
- src/main/java/com/example/hello/App.java，当前只有 main 方法输出 "Hello World!"
- src/test/java/com/example/hello/AppTest.java

请完成两个任务：
1. 解释这个 Maven 项目的结构，说明每个目录和文件的作用，以及 Maven 的标准目录约定。
2. 在 App 类中新增方法 public String greet(String name)，返回 "Hello, " + name + "!"；并编写对应的 JUnit 4 单元测试，给出完整的 App.java 和 AppTest.java 代码。
```

## 二、DeepSeek Harness（0.2.2-rc.5）输出与处置

- **输出内容**：完整的 Maven 目录约定解释；保留原 main 方法并新增 greet 方法；给出 8 个 JUnit 4 测试，覆盖正常输入、中文、空串、空格、非空断言、前后缀、结果差异性及 main 输出回归。
- **采纳的建议**：greet 方法实现、全部 8 个测试用例、类与方法 Javadoc、测试分区注释。
- **未采纳/人工修改**：差异断言原写法为 `assertEquals(false, 条件)`，语义不规范，人工改为 `assertFalse(条件)` 并补充对应 import。
- **验证结果**：`mvn clean test` 执行后 Tests run: 8, Failures: 0, Errors: 0，BUILD SUCCESS。

## 三、豆包（2.39.20）输出与处置

- **输出内容**：简洁的项目结构说明；greet 方法实现正确；给出 3 个 JUnit 4 测试，覆盖正常输入、中文、空串。
- **采纳的建议**：greet 核心实现与 setUp 独立实例的写法（与 DeepSeek 方案一致，互相印证正确性）。
- **未采纳部分**：测试仅 3 个，缺少边界场景与 main 回归测试，覆盖度低于 DeepSeek 方案，故未作为最终代码。
- **人工处理**：回复文本经聊天窗口转义、排版压缩，人工还原为规范格式后再编译。
- **验证结果**：`mvn clean test` 执行后 Tests run: 3, Failures: 0, Errors: 0，BUILD SUCCESS。

## 四、对比表

| 对比维度 | DeepSeek Harness 0.2.2-rc.5 | 豆包 2.39.20 |
|---|---|---|
| 完成度 | 高，8 个测试用例，含边界场景与 main 回归测试 | 中，3 个测试用例，满足题目基本要求 |
| 正确性 | 代码正确，8 个测试全部通过 | 代码正确，3 个测试全部通过 |
| 可解释性 | Javadoc 完整，分区注释与目录约定说明详尽 | 有基础注释和方法说明，解释较简略 |
| 使用成本 | 客户端免费，账号登录；生成内容多、响应稍慢 | 客户端免费，账号登录；响应较快 |

## 五、工具选型结论

- **主力工具：DeepSeek Harness**——测试设计与文档能力强，适合复杂功能开发与质量验证。
- **备用工具：豆包**——轻量快速，适合简单问答、快速生成和结果交叉验证。
