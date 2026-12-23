
package hooks;

import context.TestContext;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    private TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        context.initializeDriver();
        System.out.println("Browser launched successfully!");
    }

    @After
    public void tearDown() {
        context.quitDriver();
        System.out.println("Browser closed successfully!");
    }
}
