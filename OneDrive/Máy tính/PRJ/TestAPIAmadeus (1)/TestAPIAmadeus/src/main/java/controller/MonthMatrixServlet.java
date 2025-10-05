package controller;

import com.google.gson.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import dao.FlightInfo;

@WebServlet("/month-matrix")
public class MonthMatrixServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String apiUrl = "https://api.travelpayouts.com/v2/prices/month-matrix";
        String origin = request.getParameter("origin");
        String destination = request.getParameter("destination");
        String params = "?currency=vnd&origin=" + origin + "&destination=" + destination + "&token=c805042a4eed620a827b5598a71384ef";
URL url = new URL(apiUrl + params);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder jsonBuilder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
        reader.close();

        String jsonString = jsonBuilder.toString();
        JsonObject root = JsonParser.parseString(jsonString).getAsJsonObject();
        JsonArray dataArray = root.getAsJsonArray("data");

        List<FlightInfo> flightList = new ArrayList<>();

        for (JsonElement item : dataArray) {
            JsonObject obj = item.getAsJsonObject();
            FlightInfo flight = new FlightInfo();

            flight.setDepartDate(obj.get("depart_date").getAsString());
            flight.setOrigin(obj.get("origin").getAsString());
            flight.setDestination(obj.get("destination").getAsString());
            flight.setValue(obj.get("value").getAsInt());

            flightList.add(flight);
        }

        request.setAttribute("flights", flightList);
        request.getRequestDispatcher("flights.jsp").forward(request, response);
    }
}
