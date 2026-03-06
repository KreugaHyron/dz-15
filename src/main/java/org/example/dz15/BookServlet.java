package org.example.dz15;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.dz15.dao.BookDAO;
import org.example.dz15.model.Book;
import java.io.IOException;
@WebServlet("/")
public class BookServlet extends HttpServlet {
    private BookDAO dao = new BookDAO();
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            Book b = new Book(req.getParameter("title"), req.getParameter("author"),
                    Integer.parseInt(req.getParameter("year")), req.getParameter("genre"),
                    Integer.parseInt(req.getParameter("pages")), req.getParameter("desc"));
            dao.save(b);
        } else if ("delete".equals(action)) {
            dao.delete(Long.parseLong(req.getParameter("id")));
        } else if ("update".equals(action)) {
            Book b = dao.findById(Long.parseLong(req.getParameter("id")));
            b.setTitle(req.getParameter("title"));
            dao.update(b);
        }
        resp.sendRedirect(req.getContextPath() + "/");
    }
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String search = req.getParameter("search");
        if (search != null && !search.isEmpty()) {
            req.setAttribute("books", dao.search(search));
        } else {
            req.setAttribute("books", dao.findAll());
        }
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}