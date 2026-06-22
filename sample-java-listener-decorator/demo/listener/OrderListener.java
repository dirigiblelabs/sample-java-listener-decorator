package demo.listener;

import org.eclipse.dirigible.sdk.component.Component;
import org.eclipse.dirigible.sdk.messaging.MessageHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Strong-interface listener style: a {@code @Component} that implements {@link MessageHandler} and
 * supplies its own destination — no {@code @Listener} annotation. Connects to the ActiveMQ queue
 * {@code "java-order-queue"} and logs every inbound message. The companion {@code trigger.mjs} sends
 * a test message that the integration test asserts on via the log output.
 */
@Component
public class OrderListener implements MessageHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger("app.out");

    @Override
    public String destination() {
        return "java-order-queue";
    }

    @Override
    public void onMessage(String message) {
        LOGGER.info("OrderListener received: {}", message);
    }

    @Override
    public void onError(String error) {
        LOGGER.error("OrderListener error: {}", error);
    }
}
