package com.servlets;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.DBConnection;

/**
 * Servlet implementation class DEncrypt
 */
@WebServlet("/DEncrypt")
public class DEncrypt extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DEncrypt() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			HttpSession session=request.getSession();
			String uid = (String)session.getAttribute("email");
			/*String fname = request.getParameter("filename");*/
			System.out.println(uid);
			Connection con = DBConnection.connect();
			Statement st = con.createStatement();
			ResultSet r = st.executeQuery("select * from upload where email='"
					+ uid + "'");
			OutputStream o = response.getOutputStream();
			if (r.next()) {
				response.setContentType(r.getString(7));
				o.write(r.getBytes(6));
				/*o.write(r.getBytes(5));
				o.write(r.getBytes(6));
				o.write(r.getBytes(7));*/
			}
			o.flush();
			o.close();
		} catch (Exception exception) {
			exception.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
