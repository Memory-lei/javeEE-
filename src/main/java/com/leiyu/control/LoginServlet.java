package com.leiyu.control;

import com.leiyu.dao.LoginDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        LoginDao loginDao = new LoginDao();
        boolean flag = loginDao.logincheck(username, password);

        if (flag) {

            System.out.println("用户 " + username + " 登录成功！");
            request.getSession().setAttribute("username", username);

            response.sendRedirect(request.getContextPath() + "/UserListServlet");

        } else {
            System.out.println("用户 " + username + " 登录失败！");
            request.setAttribute("loginError", "用户名或密码错误！");

            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        }
    }
}