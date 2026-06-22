package demo.listener;

import org.eclipse.dirigible.sdk.component.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A plain @Component bean injected into the listeners below — shows that a listener can depend on
 * other beans via constructor injection.
 */
@Component
public class Auditor {

    private static final Logger LOGGER = LoggerFactory.getLogger("app.out");

    public void record(String what) {
        LOGGER.info("Auditor: {}", what);
    }
}
