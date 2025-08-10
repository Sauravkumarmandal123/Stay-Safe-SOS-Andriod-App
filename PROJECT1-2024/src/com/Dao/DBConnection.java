package com.Dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.beans.OwnerBean;
import com.beans.UploadBean;
import com.beans.UserBean;
import com.Dao.DBConnection;
public class DBConnection {
public static Connection connect() {
	Connection con = null;
	try {
		Class.forName("com.mysql.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project1", "root", "root");
		return con;
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
		return con;
	} catch (SQLException e) {
		// TODO: handle exception
		e.printStackTrace();
		return con;
	}

}
public static boolean getData(String sql) {
	// TODO Auto-generated method stub
	boolean b = false;
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		b = rs.next();
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return b;
}
public static int getData1(String sql) {
	// TODO Auto-generated method stub
		Connection con = connect();
		int i=0;
		ResultSet rs = null;
		try{
			PreparedStatement ps = con.prepareStatement(sql);
			 i = ps.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
		}
		return i;
	}
public static int getStudent(String sql) {
	// TODO Auto-generated method stub
		Connection con = connect();
		int i=0;
		ResultSet rs = null;
		try{
			PreparedStatement ps = con.prepareStatement(sql);
			 i = ps.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
		}
		return i;
	}
public static String getName(String sql) {
	// TODO Auto-generated method stub
	String name ="";
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		if(rs.next()){
			name = rs.getString(1);
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return name;

}
public static int setOwner(String sql, OwnerBean ub) {
		int i = 0;
		Connection con = connect();
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, ub.getName());
			ps.setString(2, ub.getEmail());
			ps.setString(3, ub.getAge());
			ps.setString(4, ub.getPwd());
			ps.setString(5, ub.getMob());
			i = ps.executeUpdate();
			ps.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}
public static int setUser(String sql, UserBean ub) {
		// TODO Auto-generated method stub
		int i = 0;
		Connection con = connect();
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, ub.getName());
			ps.setString(2, ub.getEmail());
			ps.setString(3, ub.getAge());
			ps.setString(4, ub.getPwd());
			ps.setString(5, ub.getMob());
			ps.setString(6, "pending");
			i = ps.executeUpdate();
			ps.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}
public static int setStudent(String sql, UserBean ub) {
	// TODO Auto-generated method stub
	int i = 0;
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, ub.getName());
		ps.setString(2, ub.getEmail());
		ps.setString(3, ub.getAge());
		ps.setString(4, ub.getPwd());
		ps.setString(5, ub.getMob());
		ps.setString(6, "pending");
		i = ps.executeUpdate();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return i;
}
public static int Upload(String sql, UploadBean u) {
	// TODO Auto-generated method stub
	int i = 0;
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
	//	ps.setString(1, u.getFid());
		ps.setString(1, u.getEmail());
		ps.setString(2, u.getFilename());
		ps.setString(3, u.getFilekeyword());
		InputStream photo = u.getPhoto();
		if (photo != null) {
			ps.setBinaryStream(4, photo);
		}
		ps.setString(5, u.getLabel());
		ps.setString(6, u.getEnc());
		ps.setString(7, u.getContent());
		ps.setString(8, u.getTkey());
		ps.setString(9,u.getHashCode());
		ps.setString(10, u.getMACenc());
	
		i = ps.executeUpdate();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return i;
}
public static ResultSet getUser() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from user ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getOwner() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from owner ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getFiles() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from upload ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getFiles1() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from upload ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getFiles2() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from upload ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getAllFiles() throws SQLException
	{
		Connection con =DBConnection.connect();
		String sql="select * from upload";
		Statement s=con.createStatement();
		ResultSet r=s.executeQuery(sql);
		return r;
	}
public static ResultSet getRequests() throws SQLException
	{
		Connection con =DBConnection.connect();
		String sql="select * from request";
		Statement s=con.createStatement();
		ResultSet r=s.executeQuery(sql);
		return r;
	}
public static ResultSet getRequest(String uid) throws SQLException
	{
		Connection con =DBConnection.connect();
		String sql="select * from request where uid='"+uid+"'";
		Statement s=con.createStatement();
		ResultSet r=s.executeQuery(sql);
		return r;
	}
public static String getkey (String fid)
	{
	String key="";
		Connection con =DBConnection.connect();
		String sql="select Tkey from upload where fid='"+fid+"'";
		Statement s;
	try {
		s = con.createStatement();
		ResultSet r=s.executeQuery(sql);
		r.next();
		key=r.getString(1);
		r.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}finally{
		try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
		return key;
	}
public static ResultSet getResponces(String fid,String uid) throws SQLException
	{
		Connection con =DBConnection.connect();
		String sql="select * from response where fid='"+fid+"' and uid='"+uid+"'";
		Statement s=con.createStatement();
		ResultSet r=s.executeQuery(sql);
		return r;
	}
public static ResultSet getResponce(String uid) throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from response where uid='"+uid+"'";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getEquality () throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from response";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static List<String> getVerify(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			lt.add(rs.getString(2));
			lt.add(rs.getString(3));
			lt.add(rs.getString(4));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static int update(String sql) {
		// TODO Auto-generated method stub
		int i = 0;
		Connection con = connect();
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			i = ps.executeUpdate();
			ps.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}
public static List<String> getFid(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			lt.add(rs.getString(3));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static List<String> getUFile(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			lt.add(rs.getString(1));
			/*lt.add(rs.getString(2));*/
			lt.add(rs.getString(3));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static List<String> getEqual(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			lt.add(rs.getString(2));
			//lt.add(rs.getString(3));
			lt.add(rs.getString(4));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static List<String> getDown(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			lt.add(rs.getString(1));
			lt.add(rs.getString(4));
			lt.add(rs.getString(3));
			//lt.add(rs.getString(4));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static List<String> getFile(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
		//	lt.add(rs.getString(1));
			lt.add(rs.getString(4));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static List<String> getEncryptFile(String sql) {
	// TODO Auto-generated method stub
	List<String> lt = new ArrayList<String>();
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			//lt.add(rs.getString(1));
			lt.add(rs.getString(6));
		}
		rs.close();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return lt;
}
public static ResultSet getSetup() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from owner ";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getSetup1(String uid) throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from user where email='"+uid+"'";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getEquality(String uid) throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from equality where uid='"+uid+"'";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getEquality2(String uid) throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from equality where uid='"+uid+"' and status='verified'";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}

public static ResultSet getUserTkey() throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from upload";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static int updateKey(String key,int fid) throws SQLException {

	Connection con=DBConnection.connect();
	String sql="update upload set Tkey=? where Fid=?";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setString(1, key);
	ps.setInt(2,fid);
	int i=ps.executeUpdate();
return i;
}
public static ResultSet getMyFiles(String email) throws SQLException
{
	Connection con =DBConnection.connect();
	String sql="select * from upload where email='"+email+"'";
	Statement s=con.createStatement();
	ResultSet r=s.executeQuery(sql);
	return r;
}
public static ResultSet getData2(String sql) {
	// TODO Auto-generated method stub
		Connection con = connect();
		ResultSet rs = null;
		try{
			PreparedStatement ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
		}catch(SQLException e){
			e.printStackTrace();
		}
		return rs;
	}
public static ResultSet getDatastu(String sql) {
    Connection conn = null;
    Statement stmt = null;
    ResultSet rs = null;

    try {
       
        stmt = conn.createStatement();
        rs = stmt.executeQuery(sql);
    } catch (SQLException e) {
        e.printStackTrace(); // Log the exception
    } finally {
        // Close resources if necessary, but do not close ResultSet here
        // as it will be returned to the caller
        // Close connection and statement if they are not needed anymore
    }

    return rs; // Ensure this is not null
}

public static int update2(String sql) {
	// TODO Auto-generated method stub
	int i = 0;
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		i = ps.executeUpdate();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return i;
}
public static Connection getStudent1(String sql) {
	int i = 0;
	Connection con = connect();
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		i = ps.executeUpdate();
		ps.close();
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return con;
}
public static Connection getConnection() {
	// TODO Auto-generated method stub
	return null;
}
}
