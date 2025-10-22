package suite;

import org.junit.jupiter.api.Test;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.*;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;

import java.util.List;

public class TestRunner {

    @Test
    void runSuite() {
        String suiteName = System.getProperty("suite", "all").toLowerCase();
        List<Class<?>> testClasses = getTestClasses(suiteName);
        executeSuite(testClasses, suiteName);
    }

    private List<Class<?>> getTestClasses(String suiteName) {
        return switch (suiteName) {
            case "regression" -> TestRegistry.getRegressionTests();
            case "smoke"       -> TestRegistry.getSmokeTests();
            default          -> TestRegistry.getAllTests();
        };
    }

    private void executeSuite(List<Class<?>> testClasses, String suiteName) {
        LauncherDiscoveryRequestBuilder requestBuilder = LauncherDiscoveryRequestBuilder.request();
        testClasses.forEach(testClass ->
                requestBuilder.selectors(DiscoverySelectors.selectClass(testClass))
        );

        Launcher launcher = LauncherFactory.create();
        launcher.execute(requestBuilder.build());
    }
}
