package org.example.dz15.dao;
import org.example.dz15.model.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;
public class BookDAO {
    private static final SessionFactory factory = new Configuration().configure().buildSessionFactory();
    public List<Book> findAll() {
        try (Session session = factory.openSession()) {
            return session.createQuery("from Book", Book.class).getResultList();
        }
    }
    public void save(Book book) {
        processInTransaction(session -> session.persist(book));
    }
    public void update(Book book) {
        processInTransaction(session -> session.merge(book));
    }
    public void delete(Long id) {
        processInTransaction(session -> {
            Book b = session.find(Book.class, id);
            if (b != null) session.remove(b);
        });
    }
    public Book findById(Long id) {
        try (Session session = factory.openSession()) {
            return session.find(Book.class, id);
        }
    }
    public List<Book> search(String text) {
        try (Session session = factory.openSession()) {
            String hql = "from Book b where b.title ilike :q or b.author ilike :q or b.description ilike :q";
            return session.createQuery(hql, Book.class)
                    .setParameter("q", "%" + text + "%")
                    .getResultList();
        }
    }
    private void processInTransaction(java.util.function.Consumer<Session> action) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            action.accept(session);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}