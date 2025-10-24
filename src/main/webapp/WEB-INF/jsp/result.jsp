<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ page import="java.util.*, model.User"%>
<html>
<head>
<title>ユーザー一覧</title>
<style>	

body {
	font-family: 'Segoe UI', sans-serif;
	background-color: #f0f0f0;
	margin: 0;
	padding: 40px;
}

.container {
	display: block;
	max-width: 600px;
	margin: 0 auto;
}

.card {
	background-color: #fff;
	border-radius: 10px;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	padding: 20px;
	margin-bottom: 20px;
	text-align: center;
	transition: transform 0.2s;
}

.card:hover {
	transform: scale(1.02);
}

.name {
	font-size: 18px;
	font-weight: bold;
	color: #333;
}

.age {
	font-size: 16px;
	color: #777;
}
</style>
</head>
<body>
			<div class="container">
						<%
						List<User> userList = (List<User>) request.getAttribute("userList");
						for (User user : userList) {
						%>
						<div class="card">
									<div class="name"><%=user.getName()%></div>
									<div class="age">
												年齢:
												<%=user.getAge()%></div>
						</div>
						<%
						}
						%>
			</div>
</body>
</html>