# hello-ai

实验1「AI 软件开发环境安装与配置」的最小 Java 项目，用于验证 IDE、运行时、Git 与 AI 开发工具的完整开发环境。

## 技术栈

- Java 1.8（JDK 1.8.0_202）
- Maven 3.9.16
- JUnit 4.13.2

## 项目结构

```
hello-ai
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main/java/com/example/hello/App.java
    └── test/java/com/example/hello/AppTest.java
```

## 构建与运行

```powershell
mvn clean package
java -cp target\classes com.example.hello.App
```

预期输出：`Hello World!`
