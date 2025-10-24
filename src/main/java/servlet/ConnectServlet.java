package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UserDAO;
import model.User;
import util.DBManager;

@WebServlet("/ConnectServlet")
public class ConnectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// アプリケーションのルートパス
	public static String dataFolderPath;

	// 初期化処理
	public void init() throws ServletException {

		// 配布用にDBを配置させるためアプリケーションのルートパス取得
		ServletContext context = getServletContext();
		// dataフォルダをつけてパス作成
		dataFolderPath = context.getRealPath("/data");
		System.out.println(dataFolderPath);

//		if (dataFolderPath != null) {
//			//フォルダーがなければ作成
//      File dataDir = new File(dataFolderPath);
//      if (!dataDir.exists()) {
//          dataDir.mkdirs(); 
//      }
//		}

		try (Connection conn = DBManager.getConnection(); Statement stmt = conn.createStatement()) {

			String sql = "CREATE TABLE IF NOT EXISTS users (" + "id INT PRIMARY KEY AUTO_INCREMENT, " + "name VARCHAR(100), "
					+ "age INT)";
			stmt.executeUpdate(sql);
			System.out.println("初期化成功");

		} catch (SQLException e) {
			throw new ServletException("DB初期化失敗", e);
		}
	}

	/**
	 * データのセット
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// index.jspで取得した個人情報を取得
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		Integer ageInt = null;

		// 年齢が入力されていたらInteger型に変更
		if (age != null && !age.isEmpty()) {
			ageInt = Integer.parseInt(age);
		}

		User user = new User(name, ageInt);

		// ----------------------------------------------------
		// 個人データをDBに入れる
		try (Connection conn = DBManager.getConnection()) {
			conn.setAutoCommit(false); // トランザクション開始

			UserDAO dao = new UserDAO();
			boolean result = dao.create(conn, user);

			System.out.println("ressult:" + result);
			if (result) {
				conn.commit(); // 成功時コミット
				System.out.println("コミット成功");
			} else {
				conn.rollback(); // 失敗時ロールバック
				System.out.println("ロールバック");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		// 登録成功後にリダイレクト
		response.sendRedirect("ConnectServlet?setdata=true");

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		//全件取得してJSPに渡す
		String show = request.getParameter("setdata");
		//登録成功しての遷移か？
		if("true".equals(show)) {
			List<User> userList = new ArrayList<>();
			try (Connection conn = DBManager.getConnection()) {
				UserDAO dao = new UserDAO();
				userList = dao.findAll(conn); // 全件取得メソッド（例）
			} catch (SQLException e) {
				e.printStackTrace();
			}
			System.out.println("登録人数：" + userList.size());

			// JSPに渡して表示
			request.setAttribute("userList", userList);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/result.jsp");
			dispatcher.forward(request, response);
		}
		

	}

}
