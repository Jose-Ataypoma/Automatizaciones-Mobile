package com.bdd.runner;

import com.mobile.Util;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

/**
 * @author Karla Ccallo
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.bdd.glue",
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber-reports/cucumber.json"
        },
        tags = "@login_sauce_exitoso"
)
public class RunnerTest {
    @BeforeClass
    public static void beforeExecution() {
        Util.logger(RunnerTest.class).info("BEFORE >>>");
    }

    @AfterClass
    public static void afterExecution() {
        Util.logger(RunnerTest.class).info("AFTER >>>");
    }
}
