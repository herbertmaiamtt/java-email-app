/*
    - Set up properties to acces Gmail's IMAP server, including the host, port, and SSL encryption
    - Created a Session object using the defined properties to form the foundation for our IMAP
      server connection.
    - Utilized the Session object to obtain a Store object configured for "imaps" (IMAP over SSL),
      then connected to the store using the Gmail account's username and the app password.
    - Opened the "INBOX" folder from the store in read-only mode, giving us access to the inbox's
      contents without the ability to modify them.
    - Fetched an array of Message objects from the inbox, representing each email, and iterated
      through these messages, printing out the subject of each to demonstrate how to access and display
      email information.
    - Closed the email folder and the store connection to release resources and maintain security. It's
      important to close these to avoid leaks and issues with connection limits.
    - Included catch blocks for NoSuchProviderException and MessagingException to handle possivle errors
      during email retrieval.
    - Provided a temporary main method that calls the receiveEmail function with a sample Gmail username
      and an app password.
*/

package com.hertmtt.emailapp;

import javax.mail.*;
import java.util.Properties;

public class EmailReceiver {

    public static void receiveEmail(String username, String password){
        Properties properties = new Properties();
        properties.put("mail.store.protocol", "imaps");
        properties.put("mail.imaps.host", "imap.gmail.com");
        properties.put("mail.imaps.port", "993");
        properties.put("mail.imaps.ssl.enable", "true");

        try{
            Session emailSession = Session.getDefaultInstance(properties);
            Store store = emailSession.getStore("imaps");
            store.connect("imap.gmail.com", username, password);

            Folder emailFolder = store.getFolder("INBOX");
            emailFolder.open(Folder.READ_ONLY);

            Message[] messages = emailFolder.getMessages();
            System.out.println("Number of emails: " + messages.length);

            // Example: print out subject of each email
            for(Message message : messages){
                System.out.println("Email Subject: " + message.getSubject());
            }

            emailFolder.close(false);
            store.close();
        } catch (NoSuchProviderException e){
            e.printStackTrace();
        } catch (MessagingException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Example Gmail credentials - replace with actual credentials
        String username = "youremail@gmail.com";
        String password = "password"; // Use app password for Gmail

        receiveEmail(username, password);
    }

}









