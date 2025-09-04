import java.util.*;

public class MailService {
    public static HashMap<String , Mail> mailList = new HashMap<>();
    public static List<String> mails = new ArrayList<>();
    public static int mailCount = 0;
    public static HashSet<String> spamDictionary = new HashSet<>(Arrays.asList("spam" , "offer" , "exclusive" , "be the first"));
    public static HashSet<String> spamMailId = new HashSet<>();

    public static void storeMail(String sender , String receiver , String subject , String content , List<String> tags)
    {
        String newMailId = "T"+(++mailCount);
        Mail newMail = new Mail(newMailId ,sender , receiver , subject , content , tags);
        mailList.put(newMailId , newMail);
        mails.add(newMailId);

        for(String spamWord : spamDictionary)
        {
            if(content.contains(spamWord)){
                spamMailId.add(newMailId);
                break;
            }
        }
        System.out.println("Mail ID :"+newMailId+" saved successfully !!");
    }
    public static void deleteMail(String mailId)
    {
        if(!mailList.containsKey(mailId))
        {
            System.out.println("Mail with mailId : "+mailId+ " doesn't exists");
            return;
        }
        mailList.remove(mailId);
        mails.remove(mailId);
        System.out.println("Mail ID : "+mailId+" deleted successfully !!");
    }
    public static void addtagToMail(String mailId , String tags)
    {
        if(!mailList.containsKey(mailId))
        {
            System.out.println("Mail with mailId : "+mailId+ " doesn't exists");
            return;
        }
        Mail mail = mailList.get(mailId);
        mail.tags.addAll(Arrays.asList(tags.split(" ")));
        System.out.println("Tags added successfully for mail Id : "+mailId);
    }
    public static void displayMails()
    {
        if(mailList.isEmpty())
        {
            System.out.println("Empty inbox!!");
            return;
        }
        for(Mail mail : mailList.values())
        {
            System.out.println(mail+"\n");
        }
    }
    public static void showStats(int k)
    {
        int st = Math.max(0 , mails.size()-k);
        for(int i=mails.size()-1 ; i>=st ; i--)
        {
            System.out.println(mailList.get(mails.get(i))+"\n");
        }
    }
    public static void showSpamMails()
    {
        if(spamMailId.isEmpty())
        {
            System.out.println("There are no spam mails !!");
            return;
        }
        System.out.println("Spam Mails :");
        for(String spamIndex : spamMailId)
        {
            System.out.println(mailList.get(spamIndex));
        }
    }
    public static void searchMail(String search)
    {
        List<Mail> filteredMails = mailList.values().stream().filter(mail->mail.toString().contains(search)).toList();
        if(filteredMails.isEmpty())
        {
            System.out.println("There is no mail with the given keyword");
            return;
        }
        for(Mail mail : filteredMails)
        {
            System.out.println(mail+"\n");
        }
    }
    public static void wildcardSearch(String search)
    {
        String wildcard = search.replace("*",".*");
        List<Mail> filteredMails = mailList.values().stream().filter(mail-> mail.mailId.matches(wildcard) || mail.sender.matches(wildcard) || mail.subject.matches(wildcard) || mail.content.matches(wildcard)).toList();

        if(filteredMails.isEmpty())
        {
            System.out.println("No mail exists with this wildcard !!");
            return;
        }
        System.out.println("Filtered Mails :");
        for(Mail mail : filteredMails)
        {
            System.out.println(mail+"\n");
        }
    }
}
