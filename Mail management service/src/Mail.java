import java.util.ArrayList;
import java.util.List;

public class Mail {
    String mailId;
    String sender;
    String receiver;
    String subject;
    String content;
    List<String> tags = new ArrayList<>();

    public Mail(String mailId , String sender, String receiver, String subject, String content , List<String> tags) {
        this.mailId = mailId;
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.content = content;
        this.tags = tags;
    }

    @Override
    public String toString()
    {
        return String.format("Sender : %s\nReceiver : %s\nSubject : %s\nContent : %s\nTags : %s",sender,receiver,subject,content,tags);
    }
}
