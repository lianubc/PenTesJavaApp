import java.util.Scanner;
import java.io.*;
import java.net.URL;
import java.net.HttpURLConnection;
public class Main {
    static void penTest(String target, String[] fakeHeader) throws Exception {
    }
    public static void main (String[] args) throws Exception
    {
        Scanner kb = new Scanner(System.in);
        System.out.print("Enter target server IP address: ");
        String ip = kb.nextLine();
        String target = "http://" + ip;
        String[] headers = {
                "X-Forwarded-For: " + ip,
                "X-Remote-IP: " + ip,
                "Client-IP: " + ip,
                "Proxy-Client-IP: " + ip,
                "X-Real-IP" + ip,
                "True-Client-IP" + ip,
                "X-Cluster-Client-IP" + ip,
                "X-Originating-IP" + ip
        };

        System.out.println("Pen Test started!");
        System.out.println("Target: " + target);

        System.out.println("Step 1: Normal request");
        penTest(target, null);

        System.out.println("Step 2: Fake Headers");
        penTest(target, headers);
    }
}
