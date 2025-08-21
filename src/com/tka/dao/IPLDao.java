package com.tka.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;

public class IPLDao {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	List<Player> playerlist = null;

	String path = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/advjava226db";
	String username = "root";
	String password = "MySql@Root";

	String query = "select * from player";

	public List<Player> getAllPlayers() {
		System.out.println("In IPLDao.getAllPlayers method");

		try {
			// Step 1: Load the JDBC driver
			Class.forName(path);
			System.out.println(1);

			// Step 2: Create a connection
			conn = DriverManager.getConnection(url, username, password);
			System.out.println(2);

			// Step 3: Create a PreparedStatement
			pstmt = conn.prepareStatement(query);
			System.out.println(3);

			// Step 4: Execute the query
			rs = pstmt.executeQuery();
			System.out.println(4);

			// Step 5: Process the ResultSet
			playerlist = new ArrayList<>();
			while (rs.next()) {
	
				int pid = rs.getInt(1);
				int jn = rs.getInt(2);
				String pname = rs.getString(3);
				int runs = rs.getInt(4);
				int wickets = rs.getInt(5);
				String tname = rs.getString(6);

				Player player = new Player(pid, jn, pname, runs, wickets, tname);
				playerlist.add(player);

			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null && pstmt != null && conn != null) {
					rs.close();
					pstmt.close();
					conn.close();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return playerlist;
	}

}
