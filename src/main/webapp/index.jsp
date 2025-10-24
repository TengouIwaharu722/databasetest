<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>ユーザー情報入力</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>ユーザー情報を入力してください</h2>
        <form action="ConnectServlet" method="post">
            <label for="name">名前:</label>
            <input type="text" id="name" name="name" required>
            <label for="age">年齢:</label>
            <input type="number" id="age" name="age" required min="0">

            <button type="submit">送信</button>
        </form>
    </div>
</body>
</html>

