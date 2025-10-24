package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.User;

public class UserDAO {

	/**
	 * 個人データをDBに送る
	 */
	public boolean create(Connection conn, User user) throws SQLException {

		String sql = "INSERT INTO USERS(" + "NAME, AGE" + ") VALUES (?, ?)";

		PreparedStatement pStmt = conn.prepareStatement(sql);
		pStmt.setString(1, user.getName());
		Integer age = user.getAge();
		if (age != null) {
			pStmt.setInt(2, age);
		} else {
			pStmt.setNull(2, java.sql.Types.INTEGER);
		}

		int result = pStmt.executeUpdate();
		return result == 1;
	}

	/**
	 * 全件取得
	 */
	public List<User> findAll(Connection conn) throws SQLException {
		List<User> list = new ArrayList<>();
		String sql = "SELECT name, age FROM users";
		try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				String name = rs.getString("name");
				int age = rs.getInt("age");
				list.add(new User(name, age));
			}
		}
		return list;
	}

}
