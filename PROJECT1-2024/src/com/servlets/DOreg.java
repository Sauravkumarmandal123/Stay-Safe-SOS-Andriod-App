package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Dao.DBConnection;
import com.beans.OwnerBean;

/**
 * Servlet implementation class DOreg
 */
@WebServlet("/DOreg")
public class DOreg extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DOreg() {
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
		PrintWriter o = response.getWriter();
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String Age = request.getParameter("age");
		String pwd = request.getParameter("password");
		String mob = request.getParameter("mob");
		OwnerBean ub = new OwnerBean();
		ub.setName(name);
		ub.setEmail(email);
		ub.setAge(Age);
		ub.setPwd(pwd);
		ub.setMob(mob);
		String sql = "insert into owner values(?,?,?,?,?)";
		int i = DBConnection.setOwner(sql, ub);
		if(i > 0){
			o.println("<script type=\"text/javascript\">");
			o.println("alert('Owner Data Register Successfully...');");
			o.println("window.location='DataOwner.jsp';</script>");
		}else{
			o.println("<script type=\"text/javascript\">");
			o.println("alert('Please enter valid Details/Already Exist');");
			o.println("window.location='DataOwner.jsp';</script>");
		}
	}
	}

