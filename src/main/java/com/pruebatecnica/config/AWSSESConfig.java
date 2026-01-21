package com.pruebatecnica.config;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import com.amazonaws.services.simpleemail.model.RawMessage;
import com.amazonaws.services.simpleemail.model.SendRawEmailRequest;
import com.pruebatecnica.DTO.EmailRequestDTO;
import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.activation.FileDataSource;
import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.Properties;

@Configuration
public class AWSSESConfig {


    @Value("${aws.secret.key}")
    private String awsSecretKey;

    @Value("${aws.access.key}")
    private String awsAccessKey;

    private AWSCredentials awsCredentials() {
        String AWS_ACCESS_KEY = awsAccessKey;
        String AWS_SECRET_KEY = awsSecretKey;
        return new BasicAWSCredentials(AWS_ACCESS_KEY, AWS_SECRET_KEY);
    }

    private AmazonSimpleEmailService amazonClientBuilder() {
        return AmazonSimpleEmailServiceClientBuilder.standard().withCredentials(new AWSStaticCredentialsProvider(awsCredentials())).withRegion(Regions.SA_EAST_1).build();
    }

    public String sendSESEmail(EmailRequestDTO emailRequest, String filePath) {

        try {
            AmazonSimpleEmailService amazonSimpleEmailService = amazonClientBuilder();

            Objects.requireNonNull(emailRequest, "emailRequest");
            String from = Objects.requireNonNull(emailRequest.getFrom(), "from");
            String to = Objects.requireNonNull(emailRequest.getTo(), "to");
            String subject = Objects.requireNonNull(emailRequest.getSubject(), "subject");
            String body = Objects.requireNonNull(emailRequest.getEmailBody(), "body");

            MimeMessage mimeMessage = new MimeMessage(Session.getInstance(new Properties()));

            mimeMessage.setFrom(new InternetAddress(from));
            mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, true));
            mimeMessage.setSubject(subject, "UTF-8");

            MimeBodyPart htmlPart = new MimeBodyPart();
            htmlPart.setContent(body, "text/html; charset=UTF-8");

            MimeMultipart mixedMultipart = new MimeMultipart("mixed");
            mixedMultipart.addBodyPart(htmlPart);

            if (filePath != null && !filePath.isBlank()) {
                File f = new File(filePath);
                if (!f.exists() || !f.isFile()) {
                    throw new IllegalArgumentException("Attachment file not found: " + filePath);
                }

                MimeBodyPart attachmentPart = new MimeBodyPart();
                DataSource source = new FileDataSource(f);
                attachmentPart.setDataHandler(new DataHandler(source));
                attachmentPart.setFileName(f.getName());
                mixedMultipart.addBodyPart(attachmentPart);
            }

            mimeMessage.setContent(mixedMultipart);
            mimeMessage.saveChanges();

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            mimeMessage.writeTo(outputStream);
            RawMessage rawMessage = new RawMessage(ByteBuffer.wrap(outputStream.toByteArray()));


            amazonSimpleEmailService.sendRawEmail(new SendRawEmailRequest(rawMessage));
            return "Email sent successfully";
        } catch (Exception e) {
            e.printStackTrace();
            return "Email not sent: " + e.getMessage();
        } finally {
            new File(filePath).delete();
        }

    }


}
