package com.leiyu.control;

import com.leiyu.dao.LoginDao;
import com.leiyu.po.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/UserListServlet")
public class UserListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 获取分页和搜索参数
        String keyword = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");
        String pageNumStr = request.getParameter("pageNum") == null ? "1" : request.getParameter("pageNum");
        int pageNum = Integer.parseInt(pageNumStr);
        int pageSize = 10; // 每页10条
        int start = (pageNum - 1) * pageSize;

        // 2. 调用LoginDao查询列表和总数
        LoginDao loginDao = new LoginDao();
        List<User> userList = loginDao.selectUserList(keyword, start, pageSize);
        int totalCount = loginDao.selectUserCount(keyword);
        int totalPage = (totalCount + pageSize - 1) / pageSize; // 计算总页数

        // 3. 存入请求域，跳转到原有user-list.jsp
        request.setAttribute("userList", userList);
        request.setAttribute("totalPage", totalPage);
        request.setAttribute("currentPage", pageNum);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("/jsp/user-list.jsp").forward(request, response);
    }
}