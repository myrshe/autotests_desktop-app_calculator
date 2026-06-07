package calculator.helpers;

import calculator.appmanager.AppManager;
import io.appium.java_client.windows.WindowsDriver;

public class HelperBase {

    protected WindowsDriver driver;
    protected AppManager manager;

    public HelperBase(AppManager manager) {

        this.manager = manager;
        this.driver = manager.getDriver();
    }
}