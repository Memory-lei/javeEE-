<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>编辑用户</title>
    <!-- 复用原有add-user.jsp的样式，保持风格一致 -->
    <style>
        body { font-family: 'Segoe UI', sans-serif; padding: 20px; }
        h1 { color: #343a40; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input { padding: 8px; width: 300px; box-sizing: border-box; }
        .submit-btn { padding: 10px 15px; background-color: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .back-link { display: inline-block; margin-left: 15px; text-decoration: none; color: #6c757d; }
        .error-msg { color: red; margin: 10px 0; }
    </style>
</head>
<body>
<h1>编辑用户</h1>

<!-- 错误提示 -->
<c:if test="${not empty errorMsg}">
    <div class="error-msg">${errorMsg}</div>
</c:if>

<!-- 编辑表单 -->
<form action="${pageContext.request.contextPath}/UpdateUserServlet" method="post">
    <input type="hidden" name="id" value="${user.id}">
    <div class="form-group">
        <label for="username">用户名：</label>
        <input type="text" id="username" name="username" value="${user.username}" readonly>
    </div>
    <div class="form-group">
        <label for="password">新密码：</label>
        <input type="password" id="password" name="password" placeholder="不填则保留原密码">
    </div>
    <button type="submit" class="submit-btn">提交修改</button>
    <a href="${pageContext.request.contextPath}/UserListServlet" class="back-link">返回列表</a>
</form>
</body>
</html>