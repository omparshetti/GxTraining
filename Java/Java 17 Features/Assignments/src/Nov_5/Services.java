package Nov_5;
//
//
//import java.io.BufferedReader;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//
//public class Services {
//
//    private static final String WEATHER_API = "https://run.mocky.io/v3/57940035-4a51-45f6-8e6b-9fbc1313e46a";
//    private static final String TRAFFIC_API = "https://run.mocky.io/v3/cfab1720-b175-4c96-8b45-d94f5b7e5ee7";
//    private static final String SENSOR_API = "https://run.mocky.io/v3/283cb68f-b152-454e-a89a-5daa3c55330a";
//
//    public static void main(String[] args) {
//        try {
//            String weatherData = fetchApiData(WEATHER_API);
//            String trafficData = fetchApiData(TRAFFIC_API);
//            String sensorData = fetchApiData(SENSOR_API);
//
//            StringBuilder allData = new StringBuilder();
//            
//            allData.append("{\n");
//            allData.append("   \"weather\": ").append(weatherData).append(",\n");
//            allData.append("   \"Traffic : ").append(trafficData).append(",\n");
//            allData.append("   \"Air Quality : ").append(sensorData).append("\n");
//            allData.append("}");
//            
//            writeToFile(allData.toString());
//
//           
//            System.out.println(allData.toString());
//
//        } catch (Exception e) {
//            System.out.println("Error fetching data: " + e.getMessage());
//        }
//    }
//
//    private static String fetchApiData(String apiUrl) {
//        try {
//            URL url = new URL(apiUrl);
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//            connection.setRequestMethod("GET");
//            connection.setRequestProperty("Accept", "application/json");
//
//            if (connection.getResponseCode() != 200) {
//                throw new RuntimeException("Failed : HTTP error code : " + connection.getResponseCode());
//            }
//
//            BufferedReader br = new BufferedReader(new InputStreamReader((connection.getInputStream())));
//            StringBuilder sb = new StringBuilder();
//            String output;
//            while ((output = br.readLine()) != null) {
//                sb.append(output);
//            }
//            connection.disconnect();
//            return sb.toString();
//
//        } catch (Exception e) {
//            System.out.println("Failed to fetch data from " + apiUrl + ": " + e.getMessage());
//            return "{}";
//        }
//    }
//
//    private static void writeToFile(String data) {
//        try (FileWriter file = new FileWriter("dashboard_data.json")) {
//            file.write(data);
//            System.out.println("File saved at: " + new java.io.File("dashboard_data.json").getAbsolutePath());
//        } catch (IOException e) {
//            System.out.println("Error writing to file: " + e.getMessage());
//        }
//    }
//
//  
//}
//


import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Optional;

public class Services {

    private static final String WEATHER_API = "https://run.mocky.io/v3/57940035-4a51-45f6-8e6b-9fbc1313e46a";
    private static final String TRAFFIC_API = "https://run.mocky.io/v3/cfab1720-b175-4c96-8b45-d94f5b7e5ee7";
    private static final String AIR_QUALITY_API = "https://run.mocky.io/v3/283cb68f-b152-454e-a89a-5daa3c55330a";
    private static final String MISSING_API = "https://run.mocky.io/v3/78f531bf-369f-43eb-b645-c1ba8fed9448";

    public static void main(String[] args) {
        try {
            String trafficData = fetchApiData(TRAFFIC_API);
            String airQualityData = fetchApiData(AIR_QUALITY_API);

            StringBuilder allData = new StringBuilder();
            allData.append("{\n");

            // Handle traffic data
            Optional<String> roadName = extractField(trafficData, "road_name");
            Optional<String> congestionLevel = extractField(trafficData, "congestion_level");
            if (roadName.isPresent() && congestionLevel.isPresent()) {
                allData.append("\"traffic\" : { \"road_name\": \"").append(roadName.get())
                        .append("\", \"congestion_level\": \"").append(congestionLevel.get()).append("\" },\n");
            } else {
                allData.append("\"traffic\" : \"No traffic data available for Electronic City Phase 2.\",\n");
            }

            // Handle air quality data
            Optional<String> airQualityStatus = extractField(airQualityData, "status");
            if (airQualityStatus.isPresent()) {
                allData.append("\"airQuality\": { \"status\": \"").append(airQualityStatus.get()).append("\" }\n");
            } else {
                allData.append("\"airQuality\": \"No air quality data available for Electronic City Phase 2.\"\n");
            }

            allData.append("}");

            writeToFile(allData.toString());

            // Print the results
            System.out.println(allData.toString());

            // Attempt to fetch data from a non-functional API to demonstrate error handling
            fetchApiData(MISSING_API);

        } catch (Exception e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
    }

    private static String fetchApiData(String apiUrl) {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() != 200) {
                System.out.println("Failed to fetch data from: " + apiUrl + " (status: " + conn.getResponseCode() + ")");
                return "{}";
            }

            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
            StringBuilder sb = new StringBuilder();
            String output;
            while ((output = br.readLine()) != null) {
                sb.append(output);
            }
            conn.disconnect();
            return sb.toString();

        } catch (Exception e) {
            System.out.println("Failed to fetch data from " + apiUrl + ": " + e.getMessage());
            return "{}";
        }
    }

    private static void writeToFile(String data) {
        try (FileWriter file = new FileWriter("dashboard_data.json")) {
            file.write(data);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static Optional<String> extractField(String data, String fieldName) {
        var fieldStart = data.indexOf("\"" + fieldName + "\":");
        if (fieldStart == -1) return Optional.empty();

        var valueStart = data.indexOf("\"", fieldStart + fieldName.length() + 3);
        if (valueStart == -1) return Optional.empty();

        var valueEnd = data.indexOf("\"", valueStart + 1);
        return (valueEnd != -1)
                ? Optional.of(data.substring(valueStart + 1, valueEnd))
                : Optional.empty();
    }
}

