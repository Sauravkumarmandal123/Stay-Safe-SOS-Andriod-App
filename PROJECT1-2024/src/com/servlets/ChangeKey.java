package com.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ChangeKey
 */
@WebServlet("/changeKey")
public class ChangeKey extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChangeKey() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
	String fid=request.getParameter("fileid");
	
	System.out.println(fid);
	
	String key = com.Dao.PortNumber.getKeys();
try{
	
	int i = com.Dao.DBConnection.updateKey(key,Integer.parseInt(fid));
	
	if(i!=-1){
		
	request.setAttribute("update", "updated key");
	RequestDispatcher rd=request.getRequestDispatcher("AllFiles.jsp");  
	rd.forward(request, response);
		
	}else{
		
		request.setAttribute("update", "Failed to update key");
		RequestDispatcher rd=request.getRequestDispatcher("AllFiles.jsp");  
		rd.forward(request, response);
			
		
	}
	
}catch(Exception e){
	e.printStackTrace();
}
	
	
	
	
	}

}
