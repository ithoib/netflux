/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netflux.model;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;
/**
 *
 * @author ithoib
 */
public class TMDBFetcher {

    private static final String BEARER_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIzNDEzZjJhOGU1NTVkNjA5Y2RjZGQ5MGJmMWZlZmQwNCIsIm5iZiI6MTQwNTc1OTAwNy4wLCJzdWIiOiI1M2NhMmUxZjBlMGEyNjQ3NGIwMDE5ZDQiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.Y3Q8e5t9kDvh0KS3pFqUudmUmwHMx2PWEKlsB5kE5Tk";

    public static JSONArray getUpcomingMovies() {
        try {
            String urlStr = "https://api.themoviedb.org/3/movie/upcoming?language=en-US&page=1";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            
            // Header otentikasi
            conn.setRequestProperty("Authorization", "Bearer " + BEARER_TOKEN);
            conn.setRequestProperty("Accept", "application/json");

            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                System.out.println("HTTP Error: " + responseCode);
                return new JSONArray();
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder content = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            conn.disconnect();

            JSONObject json = new JSONObject(content.toString());
            return json.getJSONArray("results");

        } catch (Exception e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }
}
