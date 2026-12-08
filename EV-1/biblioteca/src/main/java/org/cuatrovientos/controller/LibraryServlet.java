package org.cuatrovientos.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.cuatrovientos.model.Book;
import org.cuatrovientos.persistence.ConnectionFactory;
import org.cuatrovientos.persistence.DatabaseInitializer;
import org.cuatrovientos.persistence.BookRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/*")
public class LibraryServlet extends HttpServlet {

    private BookRepository bookRepository;

    @Override
    public void init() {
        this.bookRepository = new BookRepository();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        if ("/new".equals(path)) {
            req.getRequestDispatcher("/WEB-INF/views/book/new.jsp").forward(req, resp);

        } else if ("/edit".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Book book = bookRepository.findById(id);
            req.setAttribute("book", book);
            req.getRequestDispatcher("/WEB-INF/views/book/edit.jsp").forward(req, resp);

        } else {
            List<Book> books = bookRepository.findAll();
            req.setAttribute("books", books);
            req.getRequestDispatcher("/WEB-INF/views/book/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        if ("/create".equals(path)) {
            String title = req.getParameter("title");
            String author = req.getParameter("author");

            // Cálculo automático de las fechas
            String startDate = LocalDate.now().toString();
            String endDate = LocalDate.now().plusDays(14).toString();

            Book book = new Book();
            book.setTitle(title);
            book.setAuthor(author);
            book.setStartDate(startDate);
            book.setEndDate(endDate);
            book.setRating(null); // Inicialmente sin valoración

            bookRepository.reservar(book);
            resp.sendRedirect(req.getContextPath() + "/books");

        } else if ("/update".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String rating = req.getParameter("rating");

            bookRepository.valorar(id, rating);
            resp.sendRedirect(req.getContextPath() + "/books");

        } else if ("/delete".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));

            bookRepository.devolver(id);
            resp.sendRedirect(req.getContextPath() + "/books");
        }
    }
}