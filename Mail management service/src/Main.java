import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        MailService mailService = new MailService();
        while(true)
        {
            System.out.println("Mail Management System :");
            System.out.println("1. Store mail");
            System.out.println("2. Delete mail");
            System.out.println("3. Add tags to mail");
            System.out.println("4. Show stats");
            System.out.println("5. Spam");
            System.out.println("6. Search mail");
            System.out.println("7. Wildcard search");
            System.out.println("8. Exit");

            int choice = s.nextInt();
            s.nextLine();
            String mailId;
            switch (choice)
            {
                case 1:
                    System.out.println("Enter sender :");
                    String sender = s.nextLine();
                    System.out.println("Enter receiver :");
                    String receiver = s.nextLine();
                    System.out.println("Enter subject :");
                    String subject = s.nextLine();
                    System.out.println("Enter mail content :");
                    String content = s.nextLine();
                    System.out.println("Need to add tags? [YES/NO] :");
                    String needContent = s.nextLine();
                    List<String> tags = new ArrayList<>();
                    if(needContent.equalsIgnoreCase("yes"))
                    {
                        System.out.println("Enter tags with space :");
                        String t = s.nextLine();
                        tags.addAll(Arrays.asList(t.split(" ")));
                    }
                    mailService.storeMail(sender , receiver , subject , content , tags);
                    break;
                case 2:
                    System.out.println("Enter the mail ID to delete");
                    mailId = s.nextLine();
                    mailService.deleteMail(mailId);
                    break;
                case 3:
                    System.out.println("Enter the mail ID to add tags");
                    mailId = s.nextLine();
                    System.out.println("Enter tags to add to mail with space");
                    String t = s.nextLine();
                    mailService.addtagToMail(mailId , t);
                    break;
                case 4:
                    System.out.println("Total Mails : "+mailService.mailList.size());
                    System.out.println("Enter the number of recent mails to display : ");
                    int k = s.nextInt();
                    mailService.showStats(k);
                    break;
                case 5:
                    mailService.showSpamMails();
                    break;
                case 6:
                    System.out.println("Enter keyword to search :");
                    String search = s.nextLine();
                    mailService.searchMail(search);
                    break;
                case 7:
                    System.out.println("Enter wildcard character to search :");
                    String wildcard = s.nextLine();
                    mailService.wildcardSearch(wildcard);
                    break;
                case 9:
                    mailService.displayMails();
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Illegal entry!");
            }
        }
    }
}