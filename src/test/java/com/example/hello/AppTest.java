package com.example.hello;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * {@link App} 的 JUnit 4 单元测试。
 *
 * <p>命名约定：测试类放在 {@code src/test/java}，类名以 {@code Test} 结尾，
 * Surefire 插件（mvn test）会自动发现并执行。</p>
 */
public class AppTest {

    /** 每个测试方法执行前都会重新创建，避免测试之间互相污染。 */
    private App app;

    private PrintStream originalOut;

    @Before
    public void setUp() {
        app = new App();
    }

    @After
    public void tearDown() {
        if (originalOut != null) {
            System.setOut(originalOut);
            originalOut = null;
        }
    }

    // ------------------------------------------------------------------
    // greet(String) 的正常路径
    // ------------------------------------------------------------------

    @Test
    public void greetShouldReturnFormattedGreetingForAsciiName() {
        assertEquals("Hello, Alice!", app.greet("Alice"));
    }

    @Test
    public void greetShouldKeepUnicodeNameIntact() {
        // 验证中文名不会被破坏（文件编码为 UTF-8）
        assertEquals("Hello, 张三!", app.greet("张三"));
    }

    @Test
    public void greetShouldHandleEmptyName() {
        assertEquals("Hello, !", app.greet(""));
    }

    @Test
    public void greetShouldPreserveSpacesInsideName() {
        assertEquals("Hello, John Doe!", app.greet("John Doe"));
    }

    // ------------------------------------------------------------------
    // greet(String) 的边界 / 契约
    // ------------------------------------------------------------------

    @Test
    public void greetShouldNeverReturnNull() {
        assertNotNull(app.greet("Alice"));
    }

    @Test
    public void greetShouldAlwaysStartWithHelloAndEndWithExclamation() {
        String greeting = app.greet("Bob");
        assertTrue(greeting.startsWith("Hello, "));
        assertTrue(greeting.endsWith("!"));
    }

    @Test
    public void greetShouldProduceDistinctResultsForDifferentNames() {
        assertFalse(app.greet("Alice").equals(app.greet("Bob")));
    }

    // ------------------------------------------------------------------
    // main(String[]) 的回归测试：捕获标准输出进行断言
    // ------------------------------------------------------------------

    @Test
    public void mainShouldPrintHelloWorld() {
        originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            App.main(new String[0]);
        } finally {
            System.setOut(originalOut);
            originalOut = null;
        }
        String output = buffer.toString().trim();
        assertEquals("Hello World!", output);
    }
}
