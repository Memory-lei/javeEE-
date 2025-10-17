<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加用户</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; padding: 20px; }
        h1 { color: #343a40; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input { padding: 8px; width: 300px; box-sizing: border-box; }
        .submit-btn { padding: 10px 15px; background-color: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .back-link { display: inline-block; margin-left: 15px; text-decoration: none; color: #6c757d; }
    </style>
</head>
<body>

<h1>添加新用户</h1>
<form action="${pageContext.request.contextPath}/AddUserServlet" method="post">
    <div class="form-group">
        <label for="username">用户名：</label>
        <input type="text" id="username" name="username" required>
    </div>
    <div class="form-group">
        <label for="password">密码：</label>
        <input type="password" id="password" name="password" required>
    </div>
    <button type="submit" class="submit-btn">添加</button>
    <a href="${pageContext.request.contextPath}/UserListServlet" class="back-link">返回列表</a>
</form>

</body>
</html>