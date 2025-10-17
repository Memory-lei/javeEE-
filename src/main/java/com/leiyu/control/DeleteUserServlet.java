package com.leiyu.control;

import com.leiyu.dao.LoginDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 获取用户ID（从user-list.jsp传递）
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            request.setAttribute("errorMsg", "请选择要删除的用户！");
            request.getRequestDispatcher("/UserListServlet").forward(request, response);
            return;
        }
        Integer id = Integer.parseInt(idStr);


        LoginDao loginDao = new LoginDao();

        if (loginDao.selectUserById(id) == null) {
            request.setAttribute("errorMsg", "用户不存在！");
            request.getRequestDispatcher("/UserListServlet").forward(request, response);
            return;
        }

        boolean success = loginDao.deleteUserById(id);


        if (success) {
            response.sendRedirect(request.getContextPath() + "/UserListServlet");
        } else {
            request.setAttribute("errorMsg", "删除失败！");
            request.getRequestDispatcher("/UserListServlet").forward(request, response);
        }
    }
}