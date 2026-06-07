package calculator.appmanager;

import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppManager {
    

    private static ThreadLocal<AppManager> app =
            new ThreadLocal<AppManager>();

    private WindowsDriver driver;

    private CalculatorHelper calculator;

    private AppManager() {

        DesiredCapabilities capabilities =
                new DesiredCapabilities();

        capabilities.setCapability(
                "app",
                "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App"
        );

        try {

            driver = new WindowsDriver(
                    new URL("http://127.0.0.1:4723"),
                    capabilities
            );

        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        calculator = new CalculatorHelper(this);
    }

    public static AppManager getInstance() {

        if (app.get() == null) {

            AppManager newInstance = new AppManager();

            app.set(newInstance);
        }

        return app.get();
    }

    public WindowsDriver getDriver() {
        return driver;
    }

    public CalculatorHelper getCalculator() {
        return calculator;
    }

    public void stop() {

        if (driver != null) {
            driver.quit();
        }
    }
}