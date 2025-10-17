package com.leiyu.control;

import com.leiyu.dao.LoginDao;
import com.leiyu.po.User;
import org.mindrot.jbcrypt.BCrypt;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/UpdateUserServlet")
public class UpdateUserServlet extends HttpServlet {
    // 跳转到编辑页面（回显数据）
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        Integer id = Integer.parseInt(idStr);

        // 调用LoginDao查询用户信息
        LoginDao loginDao = new LoginDao();
        User user = loginDao.selectUserById(id);
        request.setAttribute("user", user);

        // 跳转到编辑页面（新增edit-user.jsp，放在jsp目录下）
        request.getRequestDispatcher("/jsp/edit-user.jsp").forward(request, response);
    }

    // 处理编辑提交
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        // 1. 获取表单参数
        String idStr = request.getParameter("id");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 2. 调用LoginDao更新
        LoginDao loginDao = new LoginDao();
        User user = new User(username, password);
        user.setId(Integer.parseInt(idStr));
        user.setUsername(username);
        // 密码为空则保留原密码，不为空则加密
        if (password != null && !password.isEmpty()) {
            user.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
        } else {
            User oldUser = loginDao.selectUserById(Integer.parseInt(idStr));
            user.setPassword(oldUser.getPassword());
        }
        boolean success = loginDao.updateUser(user);

        // 3. 跳转用户列表
        if (success) {
            response.sendRedirect(request.getContextPath() + "/UserListServlet");
        } else {
            request.setAttribute("errorMsg", "更新失败！");
            request.getRequestDispatcher("/UpdateUserServlet?id=" + idStr).forward(request, response);
        }
    }
}