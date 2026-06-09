package demo.listener;

import org.eclipse.dirigible.engine.java.annotations.Listener;
import org.eclipse.dirigible.engine.java.annotations.ListenerKind;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Demonstrates {@code @Listener}: connects to the ActiveMQ queue {@code "java-order-queue"} and
 * logs every inbound text message. The companion {@code trigger.mjs} sends a test message that the
 * integration test asserts on via the log output.
 */
@Listener(name = "java-order-queue", kind = ListenerKind.QUEUE)
public class OrderListener {

    private static final Logger LOGGER = LoggerFactory.getLogger("app.out");

    public void onMessage(String message) {
        LOGGER.info("OrderListener received: {}", message);
    }

    public void onError(String error) {
        LOGGER.error("OrderListener error: {}", error);
    }

}
