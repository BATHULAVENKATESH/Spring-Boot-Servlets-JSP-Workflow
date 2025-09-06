package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.DBConnect;
import com.entity.User;

public class UserDao {

	private Connection conn;

	public UserDao(Connection conn) {

		super();
		this.conn = conn;
	}

	public boolean register(User u) {

		boolean f = false;
		try {

			Connection conn = DBConnect.getConn();

			String sqls = "insert into user_details(full_name, email, password) values(?,?,?)";

			PreparedStatement ps = conn.prepareStatement(sqls);

			ps.setString(1, u.getFull_name());

			ps.setString(2, u.getEmail());

			ps.setString(3, u.getPassword());

			int i = ps.executeUpdate();

			if (i > 0) {

				f = true;
			} else {

				f = false;
			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return f;

	}

	public User login(String em, String pwd) {

		User u = null;

		try {

			String sql = "select*from user_details where email=? and password=?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, em);
			ps.setString(2, pwd);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				u = new User();
				u.setId(rs.getInt(1));
				u.setFull_name(rs.getString(2));
				u.setEmail(rs.getString(3));
				u.setPassword(rs.getString(4));

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		return u;
	}

}
