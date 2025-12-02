package tn.iset.tp7;

import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*;

public class JMSProducer {
    public static void main(String[] args) {
        Connection connection = null;
        try {
            // 2-4. Configure ConnectionFactory
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("tcp://localhost:61616");

            // 5. Create and Start Connection
            connection = connectionFactory.createConnection();
            connection.start();

            // 6. Create Session (Transactional = true, Auto Ack)
            // Note: Because it is transactional, we MUST commit at the end.
            Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

            // 7. Create Topic
            Topic destination = session.createTopic("TP7.Topic");

            // 8. Create Producer
            MessageProducer producer = session.createProducer(destination);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            // 9. Create Message
            String text = "Hello World! From: Imen";
            TextMessage message = session.createTextMessage(text);

            // Send
            System.out.println("Sending message: " + text);
            producer.send(message);

            // REQUIRED because session is transactional
            session.commit();
            System.out.println("Message sent and committed.");

            // 10-11. Close resources
            session.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}