package tn.iset.tp7;

import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*;

public class JMSConsumer {
    public static void main(String[] args) {
        try {
            // 5. Initialize ConnectionFactory
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("tcp://localhost:61616");

            // 6. Create Connection
            Connection connection = connectionFactory.createConnection();

            // 10. Start the connection (Crucial for receiving messages)
            connection.start();

            // 7. Create Session (Non-transacted, Auto Ack)
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // 8. Create Destination (Topic)
            // Note: Topics require the consumer to be online when the message is sent unless durable.
            Topic destination = session.createTopic("TP7.Topic");

            // 9. Create Consumer
            MessageConsumer consumer = session.createConsumer(destination);

            // 11. JMS Listener (Asynchronous reception)
            System.out.println("Consumer started. Waiting for messages...");

            consumer.setMessageListener(new MessageListener() {
                @Override
                public void onMessage(Message message) {
                    try {
                        if (message instanceof TextMessage) {
                            TextMessage textMessage = (TextMessage) message;
                            System.out.println("Received: " + textMessage.getText());
                        } else {
                            System.out.println("Received non-text message");
                        }
                    } catch (JMSException e) {
                        e.printStackTrace();
                    }
                }
            });

            // Keep main thread alive to listen
            // In a real app, the main thread might do other work.
            // Here we just sleep strictly to keep the program running for the demo.
            Thread.sleep(100000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}