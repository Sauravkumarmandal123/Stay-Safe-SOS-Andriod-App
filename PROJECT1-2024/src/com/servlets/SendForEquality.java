package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.DBConnection;

/**
 * Servlet implementation class SendForEquality
 */
@WebServlet("/SendForEquality")
public class SendForEquality extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SendForEquality() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter pw=response.getWriter();
		HttpSession session =request.getSession();
		String fid=request.getParameter("fid");
		String rid=request.getParameter("rid");
		String uid=(String)session.getAttribute("email");
		System.out.println(uid);
		System.out.println("kkkkkkkkk"+fid);
		System.out.println("kkkkkkkkk"+rid);
		String Dkey=DBConnection.getkey(fid);
		Connection con=DBConnection.connect();
		
		try {
			Statement st=con.createStatement();
			int i=st.executeUpdate("insert into equality values('"+rid+"','"+uid+"','"+fid+"','"+Dkey+"','Not Verified') ");
			
			 pw.println("<script type=\"text/javascript\">");
			 pw.println("alert('Key Are Verifying checking ...');");
			 pw.println("location='CheckEquality.jsp';");
			 pw.println("</script>");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
