<%--
  Created by IntelliJ IDEA.
  User: LY
  Date: 2025/9/28
  Time: 15:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>操作成功</title>
    <style>
        /* 全局样式重置和基础设置 */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background-color: #f0f2f5;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        /* 成功提示卡片容器 */
        .success-card {
            background-color: white;
            width: 100%;
            max-width: 400px;
            padding: 40px 30px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            text-align: center;
            transform: translateY(-20px);
            opacity: 0;
            animation: fadeInUp 0.5s ease forwards;
        }

        @keyframes fadeInUp {
            to {
                transform: translateY(0);
                opacity: 1;
            }
        }

        /* 成功图标样式 */
        .success-icon {
            width: 80px;
            height: 80px;
            background-color: #4ade80;
            border-radius: 50%;
            margin: 0 auto 25px;
            display: flex;
            justify-content: center;
            align-items: center;
            position: relative;
        }

        .success-icon::after {
            content: '';
            position: absolute;
            width: 30px;
            height: 50px;
            border: 4px solid white;
            border-top: none;
            border-left: none;
            transform: rotate(45deg);
            animation: drawCheck 0.5s ease 0.3s forwards;
            opacity: 0;
        }

        @keyframes drawCheck {
            from {
                width: 0;
                height: 0;
                opacity: 0;
            }
            to {
                opacity: 1;
            }
        }

        /* 文本内容样式 */
        .success-card h1 {
            color: #1e293b;
            margin-bottom: 15px;
            font-size: 24px;
            font-weight: 600;
        }

        .success-card p {
            color: #64748b;
            margin-bottom: 30px;
            font-size: 16px;
        }

        /* 返回按钮样式 */
        .back-button {
            display: inline-block;
            padding: 12px 24px;
            background-color: #3b82f6;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        .back-button:hover {
            background-color: #2563eb;
            transform: translateY(-2px);
        }

        .back-button:active {
            transform: translateY(0);
        }
    </style>
</head>
<body><%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加成功</title>
</head>
<body>
<h1>用户添加成功！</h1>
<a href="${pageContext.request.contextPath}/UserListServlet">返回用户列表</a>
</body>
</html>

</body>
</html>