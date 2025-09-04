public class Vendor extends User{
    public Vendor(String userId , String userName)
    {
        super(userId , userName);
    }

    @Override
    public void showDetails()
    {
        System.out.println("Vendor Name : "+userName);
        System.out.println("Vendor Id : "+userId);
    }
}
