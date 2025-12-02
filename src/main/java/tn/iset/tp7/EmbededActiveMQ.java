package tn.iset.tp7;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {
    public static void main(String[] args) {
        try {
            // 3.a Create BrokerService
            BrokerService broker = new BrokerService();

            // 3.b Add TCP connector on port 61616
            broker.addConnector("tcp://localhost:61616");

            // Disable persistence for this lab to avoid creating lock files
            broker.setPersistent(false);

            // 3.c Start the broker
            broker.start();

            System.out.println("ActiveMQ Embedded Broker started on tcp://localhost:61616");

            // Keep the application running
            Object lock = new Object();
            synchronized (lock) {
                lock.wait();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}