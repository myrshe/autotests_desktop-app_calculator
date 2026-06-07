package calculator.tests;

import calculator.appmanager.AppManager;
import org.junit.AfterClass;
import org.junit.Before;

public class TestBase {

    protected static AppManager app;

    @Before
    public void setUp() {

        app = AppManager.getInstance();
    }

    @AfterClass
    public static void tearDown() {

        app.stop();
    }
}