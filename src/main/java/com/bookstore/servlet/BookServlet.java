package com.bookstore.servlet;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet：BookServlet（图书管理控制器）
 * 处理图书相关的HTTP请求
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BookServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() throws ServletException {
        bookService = new BookService();
    }

    /**
     * 处理GET请求：查询图书列表或详情
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String pathInfo = request.getPathInfo();
            System.out.println("BookServlet doGet called, pathInfo: " + pathInfo);

            if (pathInfo == null || pathInfo.equals("/")) {
                // 查询图书列表
                System.out.println("Calling listBooks...");
                listBooks(request, response);
            } else if (pathInfo.equals("/search")) {
                // 搜索图书
                searchBooks(request, response);
            } else if (pathInfo.startsWith("/detail/")) {
                // 查看图书详情
                String isbn = pathInfo.substring("/detail/".length());
                viewBookDetail(request, response, isbn);
            } else {
                System.out.println("Unknown path: " + pathInfo);
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            System.err.println("Error in BookServlet.doGet: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    /**
     * 处理POST请求：添加、更新、删除图书
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String pathInfo = request.getPathInfo();
            String action = request.getParameter("action");

            if ("add".equals(action)) {
                addBook(request, response);
            } else if ("update".equals(action)) {
                updateBook(request, response);
            } else if ("delete".equals(action)) {
                deleteBook(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
        } catch (Exception e) {
            System.err.println("Error in BookServlet.doPost: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    /**
     * 查询图书列表
     */
    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            System.out.println("listBooks method called");
            List<Book> books = bookService.getAllBooks();
            System.out.println("Found " + (books != null ? books.size() : 0) + " books");
            request.setAttribute("books", books);
            request.getRequestDispatcher("/WEB-INF/book/list.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("Error in listBooks: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * 搜索图书
     */
    private void searchBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");

        List<Book> books = bookService.searchBooks(title, author, category);
        request.setAttribute("books", books);
        request.setAttribute("title", title);
        request.setAttribute("author", author);
        request.setAttribute("category", category);
        request.getRequestDispatcher("/WEB-INF/book/list.jsp").forward(request, response);
    }

    /**
     * 查看图书详情
     */
    private void viewBookDetail(HttpServletRequest request, HttpServletResponse response, String isbn)
            throws ServletException, IOException {

        Book book = bookService.getBookByIsbn(isbn);
        if (book == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("book", book);
        request.getRequestDispatcher("/WEB-INF/book/detail.jsp").forward(request, response);
    }

    /**
     * 添加图书
     */
    private void addBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String priceStr = request.getParameter("price");
        String quantityStr = request.getParameter("quantity");
        String category = request.getParameter("category");

        try {
            java.math.BigDecimal price = new java.math.BigDecimal(priceStr);
            int quantity = Integer.parseInt(quantityStr);

            Book book = new Book();
            book.setIsbn(isbn);
            book.setTitle(title);
            book.setAuthor(author);
            book.setPublisher(publisher);
            book.setPrice(price);
            book.setTotalQuantity(quantity);
            book.setAvailableQuantity(quantity);
            book.setCategory(category);

            boolean success = bookService.addBook(book);

            if (success) {
                request.setAttribute("message", "图书添加成功！");
            } else {
                request.setAttribute("error", "图书添加失败！");
            }

        } catch (NumberFormatException e) {
            request.setAttribute("error", "参数格式错误！");
        }

        response.sendRedirect(request.getContextPath() + "/book/");
    }

    /**
     * 更新图书
     */
    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String isbn = request.getParameter("isbn");
        Book book = bookService.getBookByIsbn(isbn);

        if (book != null) {
            book.setTitle(request.getParameter("title"));
            book.setAuthor(request.getParameter("author"));
            book.setPublisher(request.getParameter("publisher"));
            book.setPrice(new java.math.BigDecimal(request.getParameter("price")));
            book.setCategory(request.getParameter("category"));

            bookService.updateBook(book);
            request.setAttribute("message", "图书更新成功！");
        }

        response.sendRedirect(request.getContextPath() + "/book/detail/" + isbn);
    }

    /**
     * 删除图书
     */
    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String isbn = request.getParameter("isbn");
        boolean success = bookService.deleteBook(isbn);

        if (success) {
            request.setAttribute("message", "图书删除成功！");
        } else {
            request.setAttribute("error", "图书删除失败！");
        }

        response.sendRedirect(request.getContextPath() + "/book/");
    }
}
