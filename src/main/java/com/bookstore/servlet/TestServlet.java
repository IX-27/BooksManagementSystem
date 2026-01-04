package com.bookstore.servlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 测试Servlet - 用于诊断问题
 */
public class TestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>测试Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>测试Servlet工作正常！</h1>");
        out.println("<p>如果您看到这个页面，说明Servlet配置正确。</p>");
        out.println("<p>当前时间：" + new java.util.Date() + "</p>");
        out.println("<p><a href='" + request.getContextPath() + "/'>返回首页</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
}
