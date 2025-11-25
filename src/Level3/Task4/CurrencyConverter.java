package Level3.Task4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Base Currency (e.g. USD, INR, EUR): ");
        String base = sc.nextLine().toUpperCase();

        System.out.print("Enter Target Currency (e.g. USD, INR, EUR): ");
        String target = sc.nextLine().toUpperCase();

        System.out.print("Enter Amount in " + base + ": ");
        double amount = sc.nextDouble();

        try {
            double rate = getExchangeRate(base, target);
            double converted = amount * rate;

            System.out.println("\n====================================");
            System.out.println(" LIVE CURRENCY CONVERTER ");
            System.out.println("====================================");
            System.out.println(base + " → " + target);
            System.out.println("Rate: " + rate);
            System.out.println("Converted Amount: " + converted);
            System.out.println("====================================");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }

    public static double getExchangeRate(String base, String target) throws Exception {

        String apiURL = "https://api.exchangerate-api.com/v4/latest/" + base;

        URL url = new URL(apiURL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        int status = conn.getResponseCode();
        if (status != 200) {
            throw new RuntimeException("Invalid Currency or API Error");
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();

        String line;
        while ((line = br.readLine()) != null) {
            response.append(line);
        }
        br.close();

        JSONObject json = new JSONObject(response.toString());
        JSONObject rates = json.getJSONObject("rates");

        if (!rates.has(target)) {
            throw new RuntimeException("Target currency not available!");
        }

        return rates.getDouble(target);
    }
}
