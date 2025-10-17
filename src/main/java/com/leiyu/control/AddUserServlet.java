package com.leiyu.control;

import com.leiyu.dao.LoginDao;
import com.leiyu.po.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddUserServlet")
public class AddUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");


        LoginDao loginDao = new LoginDao();

        if (loginDao.selectUserByUsername(username) != null) {
            request.setAttribute("errorMsg", "用户名已存在！");
            request.getRequestDispatcher("/jsp/add-user.jsp").forward(request, response);
            return;
        }

        User user = new User(username, password);


        boolean success = loginDao.insertUser(user);


        if (success) {
            request.getRequestDispatcher("/jsp/success.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMsg", "新增用户失败！");
            request.getRequestDispatcher("/jsp/add-user.jsp").forward(request, response);
        }
    }
}