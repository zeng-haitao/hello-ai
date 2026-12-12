package com.example.hello;

/**
 * Maven 示例应用：一个简单的问候生成器。
 *
 * <p>目录约定：本文件位于 {@code src/main/java/com/example/hello/App.java}，
 * 包名 {@code com.example.hello} 必须与目录层级一一对应。</p>
 */
public class App {

    /**
     * 程序入口。保持原有行为，向标准输出打印 "Hello World!"。
     *
     * @param args 命令行参数（本示例未使用）
     */
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    /**
     * 根据名字生成问候语。
     *
     * <p>示例：{@code greet("Alice")} 返回 {@code "Hello, Alice!"}。</p>
     *
     * @param name 要问候的名字；按约定不应为 {@code null}（传入 null 会得到 "Hello, null!"）
     * @return 形如 {@code "Hello, <name>!"} 的问候语，永不为 {@code null}
     */
    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
