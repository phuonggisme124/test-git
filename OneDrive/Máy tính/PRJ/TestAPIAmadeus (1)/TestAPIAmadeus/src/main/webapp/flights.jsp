<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.FlightInfo" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Flight Prices</title>
</head>
<body>
    <h2>Danh sách chuyến bay tháng</h2>
    <table border="1">
        <tr>
            <th>Ngày đi</th>
            <th>Nơi đi</th>
            <th>Nơi đến</th>
            <th>Giá (VND)</th>
        </tr>
        <%
            List<FlightInfo> flights = (List<FlightInfo>) request.getAttribute("flights");
            for (FlightInfo flight : flights) {
        %>
            <tr>
                <td><%= flight.getDepartDate() %></td>
                <td><%= flight.getOrigin() %></td>
                <td><%= flight.getDestination() %></td>
                <td><%= flight.getValue() %></td>
            </tr>
        <%
            }
        %>
    </table>
</body>
</html>
