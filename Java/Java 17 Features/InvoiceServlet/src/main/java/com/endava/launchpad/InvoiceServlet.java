package com.endava.launchpad;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class InvoiceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
//        Integer userId = (Integer) session.getAttribute("userId");

//        if (userId == null) {
//            response.sendRedirect("index.html");
//            return;
//        }

        try (Connection connection = DBUtil.getConnection()) {
            switch (action) {
                case "add":
                    addInvoice(request, connection);
                    break;
                case "delete":
                    deleteInvoice(request, connection);
                    break;
                case "pay":
                    markAsPaid(request, connection);
                    break;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("dashboard.html");
    }

    private void addInvoice(HttpServletRequest request, Connection connection) throws SQLException {
        String description = request.getParameter("description");
        float amount = Float.parseFloat(request.getParameter("amount"));
        String status = request.getParameter("status");
        
        System.out.println(description + " - des \n" + amount + " - amount");

        String query = "INSERT INTO Invoices (description, amount, status) VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
//        preparedStatement.setInt(1, userId);
        preparedStatement.setString(1, description);
        preparedStatement.setFloat(2, amount);
        preparedStatement.setString(3, status);
        preparedStatement.executeUpdate();
        
        String result = """
        		select * from Invoices
        		""";
        
        ResultSet result1 = preparedStatement.executeQuery(result);
        request.setAttribute("resultSet", result1);
    }

    private void deleteInvoice(HttpServletRequest request, Connection connection) throws SQLException {
        int invoiceId = Integer.parseInt(request.getParameter("invoiceId"));

        String query = "DELETE FROM Invoices WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, invoiceId);
//        preparedStatement.setInt(2, userId);
        preparedStatement.executeUpdate();
    }

    private void markAsPaid(HttpServletRequest request, Connection connection) throws SQLException {
        int invoiceId = Integer.parseInt(request.getParameter("invoiceId"));

        String query = "UPDATE Invoices SET status = 'Paid' WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, invoiceId);
//        preparedStatement.setInt(2, userId);
        preparedStatement.executeUpdate();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("index.html");
            return;
        }

        try (Connection connection = DBUtil.getConnection()) {
            String pendingQuery = "SELECT * FROM Invoices WHERE user_id = ? AND status = 'Pending'";
            String paidQuery = "SELECT * FROM Invoices WHERE user_id = ? AND status = 'Paid'";

            // Fetch and display invoices (this can be converted into JSON for dynamic rendering)
            PreparedStatement pendingStmt = connection.prepareStatement(pendingQuery);
            pendingStmt.setInt(1, userId);
            ResultSet pendingInvoices = pendingStmt.executeQuery();

            PreparedStatement paidStmt = connection.prepareStatement(paidQuery);
            paidStmt.setInt(1, userId);
            ResultSet paidInvoices = paidStmt.executeQuery();

            request.setAttribute("pendingInvoices", pendingInvoices);
            request.setAttribute("paidInvoices", paidInvoices);
            request.getRequestDispatcher("dashboard.html").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

