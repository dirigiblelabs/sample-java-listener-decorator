package demo.listener;

import org.eclipse.dirigible.sdk.messaging.Listener;
import org.eclipse.dirigible.sdk.messaging.ListenerKind;
import org.eclipse.dirigible.sdk.messaging.MessageHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Strong-interface listener style: implement MessageHandler for compile-time-checked callbacks.
 */
@Listener(name = "java-shipment-queue", kind = ListenerKind.QUEUE)
public class ShipmentListener implements MessageHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger("app.out");

    @Override
    public void onMessage(String message) {
        LOGGER.info("ShipmentListener received: {}", message);
    }
}
