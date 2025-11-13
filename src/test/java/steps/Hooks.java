
package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.CommonMethod;

public class Hooks extends CommonMethod {
    @Before
    public void start(){
        startBrowswer();

    }
    @After
    public void end(){
        byte[] pic;

        closeBrowser();
    }
}
