import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public class Sample {
    public static void main(String[] args)
    {
        Random random = new Random();
        String otp = String.valueOf(random.nextInt(0,9));
        System.out.println(otp);
    }
}
