package com.bookstore.servlet;

import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.Reader;
import com.bookstore.service.BorrowService;
import com.bookstore.service.ReaderService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet：BorrowServlet（借还书控制器）
 * 处理图书借阅和归还的HTTP请求
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BorrowServlet extends HttpServlet {

    private BorrowService borrowService;
    private ReaderService readerService;

    @Override
    public void init() throws ServletException {
        borrowService = new BorrowService();
        readerService = new ReaderService();
    }

    /**
     * 处理GET请求：查询借阅记录
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/index.jsp")) {
            // 借还书首页
            request.getRequestDispatcher("/WEB-INF/borrow/index.jsp").forward(request, response);
        } else if (pathInfo.equals("/current")) {
            // 当前借阅记录
            listCurrentBorrows(request, response);
        } else if (pathInfo.equals("/history")) {
            // 历史借阅记录
            listHistory(request, response);
        } else if (pathInfo.equals("/overdue")) {
            // 超期记录
            listOverdue(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    /**
     * 处理POST请求：借书、还书、续借操作
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        String action = request.getParameter("action");

        if ("borrow".equals(action)) {
            borrowBook(request, response);
        } else if ("return".equals(action)) {
            returnBook(request, response);
        } else if ("renew".equals(action)) {
            renewBook(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    /**
     * 借书操作
     */
    private void borrowBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String readerId = request.getParameter("readerId");
        String isbn = request.getParameter("isbn");

        String result = borrowService.borrowBook(readerId, isbn);

        request.setAttribute("message", result);
        request.setAttribute("readerId", readerId);

        // 获取读者信息
        Reader reader = readerService.getReaderById(readerId);
        request.setAttribute("reader", reader);

        request.getRequestDispatcher("/WEB-INF/borrow/result.jsp").forward(request, response);
    }

    /**
     * 还书操作
     */
    private void returnBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String recordIdStr = request.getParameter("recordId");
        String result;

        try {
            int recordId = Integer.parseInt(recordIdStr);
            result = borrowService.returnBook(recordId);
        } catch (NumberFormatException e) {
            result = "还书失败：记录ID格式错误";
        }

        request.setAttribute("message", result);
        request.getRequestDispatcher("/WEB-INF/borrow/result.jsp").forward(request, response);
    }

    /**
     * 续借操作
     */
    private void renewBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String recordIdStr = request.getParameter("recordId");
        String result;

        try {
            int recordId = Integer.parseInt(recordIdStr);
            result = borrowService.renewBook(recordId);
        } catch (NumberFormatException e) {
            result = "续借失败：记录ID格式错误";
        }

        request.setAttribute("message", result);
        request.getRequestDispatcher("/WEB-INF/borrow/result.jsp").forward(request, response);
    }

    /**
     * 查询当前借阅记录
     */
    private void listCurrentBorrows(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String readerId = request.getParameter("readerId");

        if (readerId != null && !readerId.isEmpty()) {
            List<BorrowRecord> records = borrowService.getCurrentBorrows(readerId);
            request.setAttribute("records", records);
            request.setAttribute("readerId", readerId);

            Reader reader = readerService.getReaderById(readerId);
            request.setAttribute("reader", reader);
        }

        request.getRequestDispatcher("/WEB-INF/borrow/current.jsp").forward(request, response);
    }

    /**
     * 查询历史借阅记录
     */
    private void listHistory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String readerId = request.getParameter("readerId");

        if (readerId != null && !readerId.isEmpty()) {
            List<BorrowRecord> records = borrowService.getBorrowHistory(readerId);
            request.setAttribute("records", records);
            request.setAttribute("readerId", readerId);
        }

        request.getRequestDispatcher("/WEB-INF/borrow/history.jsp").forward(request, response);
    }

    /**
     * 查询超期记录
     */
    private void listOverdue(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<BorrowRecord> records = borrowService.getOverdueRecords();
        request.setAttribute("records", records);

        request.getRequestDispatcher("/WEB-INF/borrow/overdue.jsp").forward(request, response);
    }
}
