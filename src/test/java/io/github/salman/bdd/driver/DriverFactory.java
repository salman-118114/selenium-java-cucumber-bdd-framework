package io.github.salman.bdd.driver;

import io.github.salman.bdd.config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * One WebDriver per thread, so scenarios can run in parallel safely.
 * Selenium Manager (built into Selenium 4) resolves the matching driver binary.
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver get() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not started for this thread. Is the @Before hook running?");
        }
        return driver;
    }

    public static void start() {
        String browser = Config.get("browser").toLowerCase();
        boolean headless = Config.getBool("headless");
        WebDriver driver = switch (browser) {
            case "firefox" -> {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) {
                    o.addArguments("-headless");
                }
                yield new FirefoxDriver(o);
            }
            case "edge" -> {
                EdgeOptions o = new EdgeOptions();
                if (headless) {
                    o.addArguments("--headless=new");
                }
                yield new EdgeDriver(o);
            }
            default -> new ChromeDriver(chromeOptions(headless));
        };
        driver.manage().timeouts().implicitlyWait(Config.seconds("implicit.wait.seconds"));
        driver.manage().timeouts().pageLoadTimeout(Config.seconds("page.load.timeout.seconds"));
        DRIVER.set(driver);
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions o = new ChromeOptions();
        if (headless) {
            o.addArguments("--headless=new");
        }
        o.addArguments("--window-size=1366,900", "--no-sandbox", "--disable-dev-shm-usage",
                "--disable-gpu", "--disable-extensions", "--remote-allow-origins=*");
        return o;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
