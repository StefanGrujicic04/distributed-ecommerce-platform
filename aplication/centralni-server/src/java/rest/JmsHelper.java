package rest;

import javax.jms.*;
import javax.naming.InitialContext;

public class JmsHelper {

    public static String posalji(String queueName, String poruka) {
        Connection conn = null;
        try {
            InitialContext ctx = new InitialContext();
            
            ConnectionFactory cf = (ConnectionFactory)
                ctx.lookup("MyConnFact");
            Queue queue = (Queue)
                ctx.lookup(queueName);

            conn = cf.createConnection();
            Session session = conn.createSession(
                false, Session.AUTO_ACKNOWLEDGE);

            TemporaryQueue replyQueue =
                session.createTemporaryQueue();

            TextMessage msg = 
                session.createTextMessage(poruka);
            msg.setJMSReplyTo(replyQueue);

            MessageProducer producer =
                session.createProducer(queue);
            producer.send(msg);

            MessageConsumer consumer =
                session.createConsumer(replyQueue);
            conn.start();
            
            // cekamo odgovor max 5 sekundi
            Message reply = consumer.receive(5000);

            session.close();
            conn.close();

            if (reply instanceof TextMessage) {
                return ((TextMessage) reply).getText();
            }
            return "ERR|Nema odgovora od podsistema";

        } catch (Exception e) {
            e.printStackTrace();
            return "ERR|" + e.getMessage();
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {}
        }
    }

    public static String posaljiNa1(String poruka) {
        return posalji("PS1Queue", poruka);
    }

    public static String posaljiNa2(String poruka) {
        return posalji("PS2Queue", poruka);
    }

    public static String posaljiNa3(String poruka) {
        return posalji("PS3Queue", poruka);
    }
}