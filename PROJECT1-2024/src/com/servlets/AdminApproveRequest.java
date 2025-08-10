package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Dao.DBConnection;

/**
 * Servlet implementation class AdminApproveRequest
 */
@WebServlet("/AdminApproveRequest")
public class AdminApproveRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminApproveRequest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 PrintWriter out = response.getWriter();
	        String email = request.getParameter("email"); // Get the email from the request
	        // SQL query to update the student's status
	        // Logic to approve the student
	        String sql = "UPDATE student SET Status = 'Approved' WHERE email = ?";
	    	ResultSet rs = DBConnection.getData2(sql);
	        
	        try (Connection conn = DBConnection.getStudent1(sql); // Your method to get a connection
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            
	            pstmt.setString(1, email); // Set the email parameter
	            int rowsAffected = pstmt.executeUpdate(); // Execute the update
	            
	            if (rowsAffected > 0) {
	                // If the update was successful
	                response.sendRedirect("Added.jsp?message=Approved successfully");
	            } else {
	                // If no rows were updated (email not found)
	                response.sendRedirect("Added.jsp?message=No student found with the provided email");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace(); // Print the stack trace for debugging
	            response.sendRedirect("Added.jsp?message=Error occurred while approving");
	        }
	    }
	}