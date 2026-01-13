package beans;

import java.io.Serializable;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailProcess extends Object implements Serializable {

    private static final long serialVersionUID = 1L;

    public boolean sendSubscriptionEmail(String username, String cellphone, String email) {
        boolean success = false;

        try {
            
            Properties props = System.getProperties();
            props.put("mail.smtp.host", "gozutokesat2002@gmail.com");         
            Session session = Session.getDefaultInstance(props);          
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("gozutokesat2002@gmail.com"));             
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));           
            message.setSubject("Membership Subscription");           
            String content = username + ", " + email + ", " + cellphone;
            message.setText(content);           
            Transport.send(message);
            success = true;

        } catch (Exception e) {
            e.printStackTrace();
            success = false;
        }

        return success;
    }
}

