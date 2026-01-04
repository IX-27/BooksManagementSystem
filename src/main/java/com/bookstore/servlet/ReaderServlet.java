package com.bookstore.servlet;

import com.bookstore.entity.Reader;
import com.bookstore.service.ReaderService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet：ReaderServlet（读者管理控制器）
 * 处理读者相关的HTTP请求
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class ReaderServlet extends HttpServlet {

    private ReaderService readerService;

    @Override
    public void init() throws ServletException {
        readerService = new ReaderService();
    }

    /**
     * 处理GET请求：查询读者列表或详情
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String pathInfo = request.getPathInfo();
            System.out.println("ReaderServlet doGet called, pathInfo: " + pathInfo);

            if (pathInfo == null || pathInfo.equals("/")) {
                // 查询读者列表
                listReaders(request, response);
            } else if (pathInfo.startsWith("/detail/")) {
                // 查看读者详情
                String readerId = pathInfo.substring("/detail/".length());
                viewReaderDetail(request, response, readerId);
            } else {
                System.out.println("Unknown path: " + pathInfo);
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            System.err.println("Error in ReaderServlet.doGet: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    /**
     * 查询读者列表
     */
    private void listReaders(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            System.out.println("listReaders method called");
            List<Reader> readers = readerService.getAllReaders();
            System.out.println("Found " + (readers != null ? readers.size() : 0) + " readers");
            request.setAttribute("readers", readers);
            request.getRequestDispatcher("/WEB-INF/reader/list.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error in listReaders: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * 查看读者详情
     */
    private void viewReaderDetail(HttpServletRequest request, HttpServletResponse response, String readerId)
            throws ServletException, IOException {

        try {
            System.out.println("viewReaderDetail called with readerId: " + readerId);
            Reader reader = readerService.getReaderById(readerId);
            System.out.println("Found reader: " + (reader != null ? reader.getName() : "null"));

            if (reader == null) {
                System.out.println("Reader not found, sending 404");
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            request.setAttribute("reader", reader);
            System.out.println("Forwarding to /WEB-INF/reader/detail.jsp");
            request.getRequestDispatcher("/WEB-INF/reader/detail.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error in viewReaderDetail: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
