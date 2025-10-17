<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>用户列表</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; padding: 20px; }
        h1, h2 { color: #343a40; }
        .container { display: flex; }
        .sidebar { width: 200px; background-color: #f8f9fa; padding: 20px; height: 100vh; }
        .sidebar a { display: block; margin-bottom: 15px; text-decoration: none; color: #007bff; }
        .sidebar a:hover { text-decoration: underline; }
        .content { flex-grow: 1; padding: 20px; }
        .search-bar { margin-bottom: 20px; }
        .search-bar input { padding: 8px; width: 300px; }
        .search-bar button { padding: 8px 15px; margin-left: 10px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f2f2f2; }
        .action-btn { margin-right: 10px; text-decoration: none; }
        .add-btn { display: inline-block; margin-bottom: 15px; padding: 8px 15px; background-color: #28a745; color: white; text-decoration: none; border-radius: 4px; }
        .pagination { margin-top: 20px; }
        .pagination a { margin-right: 10px; text-decoration: none; color: #007bff; }
        .error-msg { color: red; }
    </style>
</head>
<body>

<div class="container">
    <!-- 侧边栏 -->
    <div class="sidebar">
        <h2>功能菜单</h2>
        <a href="<c:url value='/UserListServlet'/>">用户管理</a>
        <a href="#">角色管理</a>
        <a href="#">权限管理</a>
        <a href="#">系统设置</a>
    </div>

    <!-- 主内容区 -->
    <div class="content">
        <h1>用户列表</h1>

        <!-- 搜索框 -->
        <div class="search-bar">
            <form action="<c:url value='/UserListServlet'/>" method="get">
                <input type="text" name="keyword" placeholder="请输入用户名搜索" value="${keyword}">
                <button type="submit">搜索</button>
            </form>
        </div>

        <!-- 新增用户按钮 -->
        <a href="<c:url value='/jsp/add-user.jsp'/>" class="add-btn">新增用户</a>

        <!-- 错误提示 -->
        <c:if test="${not empty errorMsg}">
            <div class="error-msg">${errorMsg}</div>
        </c:if>

        <!-- 用户表格 -->
        <table>
            <tr>
                <th>ID</th>
                <th>用户名</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${userList}" var="user">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.username}</td>
                    <td>
                        <!-- 编辑按钮 -->
                        <a href="<c:url value='/UpdateUserServlet?id=${user.id}'/>" class="action-btn">编辑</a>
                        <!-- 删除按钮 -->
                        <a href="<c:url value='/DeleteUserServlet?id=${user.id}'/>" class="action-btn" onclick="return confirm('确定要删除用户 ${user.username} 吗？')">删除</a>
                    </td>
                </tr>
            </c:forEach>
        </table>

        <!-- 分页控件 -->
        <div class="pagination">
            第 ${currentPage} / ${totalPage} 页
            <a href="<c:url value='/UserListServlet?pageNum=1&keyword=${keyword}'/>">首页</a>
            <c:if test="${currentPage > 1}">
                <a href="<c:url value='/UserListServlet?pageNum=${currentPage - 1}&keyword=${keyword}'/>">上一页</a>
            </c:if>
            <c:if test="${currentPage < totalPage}">
                <a href="<c:url value='/UserListServlet?pageNum=${currentPage + 1}&keyword=${keyword}'/>">下一页</a>
            </c:if>
            <a href="<c:url value='/UserListServlet?pageNum=${totalPage}&keyword=${keyword}'/>">尾页</a>
        </div>
    </div>
</div>

</body>
</html>