public class Attendee extends User{
    public Attendee(String userId , String userName)
    {
        super(userId,userName);
    }

    @Override
    public void showDetails()
    {
        System.out.println("Attendee Name : "+userName);
        System.out.println("Attendee Id : "+userId);
    }
}
