
  package EmailUtil;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

    public class EmailUtil {
        private static final String FROM_EMAIL = "dilrukshan87@gmail.com";
        private static final String PASSWORD = "pylybrezwoczwoxg";

        public static boolean sendEmail(String toEmail, String subject, String body) {
            if (toEmail == null || toEmail.trim().isEmpty()) {
                System.err.println("Cannot send email: recipient address is null or empty");
                return false;
            }

            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
                }
            });

            try {
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(FROM_EMAIL));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
                message.setSubject(subject);
                message.setText(body);

                Transport.send(message);
                System.out.println("Email sent successfully to " + toEmail);
                return true;
            } catch (MessagingException e) {
                System.err.println("Failed to send email to " + toEmail + ": " + e.getMessage());
                return false;
            }
        }
    }