import { producer } from "@aerokit/sdk/messaging";

// Interface style — OrderListener implements MessageHandler (destination "java-order-queue").
producer.queue("java-order-queue").send("Hello from the self-describing MessageHandler trigger!");

// Method-level style — InvoiceListener's @Listener("java-invoice-queue") method (records via Auditor).
producer.queue("java-invoice-queue").send("INV-001");
