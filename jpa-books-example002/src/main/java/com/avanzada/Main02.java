package com.avanzada;

import com.avanzada.db.Author;
import com.avanzada.db.Book;
import com.avanzada.db.LineItem;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.util.List;

public class Main02 {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("avanzada")) {

          //  System.out.println(em.find(Book.class, "1"));

            /*
            PurchaseOrder po = em.find(PurchaseOrder.class, 1);
            Book book = em.find(Book.class, "1");
            LineItem lineItem = new LineItem();
            lineItem.setIdx(1);
            lineItem.setQuantity(10);
            lineItem.setPurchaseOrder(po);
            lineItem.setBook(book);

            em.getTransaction().begin();
            {
                em.persist(lineItem);
            }
            em.getTransaction().commit();

            em.createQuery("SELECT b FROM Book b ORDER BY b.isbn", Book.class)
                    .getResultList()
                    .forEach(System.out::println);

            TypedQuery<Object[]> query3 = em.createQuery("Select b.title, b.price from Book b Where price>:price", Object[].class);

            query3.setParameter("price", 40)
                    .getResultStream().map(Arrays::toString)
                    .forEach(System.out::println);

            TypedQuery<BookTDO> query4 = em.createQuery("Select b.title, b.price from Book b Where price>:price", BookTDO.class);

            query4.setParameter("price", 40).getResultList()
                    .forEach(System.out::println);

            TypedQuery<BookWithParameter> query5 = em.createQuery("Select new com.avanzada.BookWithParameter(b.title, b.price) from Book b Where price>:price", BookWithParameter.class);

            query5.setParameter("price", 40).getResultList()
                    .forEach(System.out::println);

            TypedQuery<Object[]> quer6 = em.createQuery("SELECT o.title, o.price From Book o order by o.title", Object[].class);
            quer6.getResultStream().map(Arrays::toString).forEach(System.out::println);

            */

            emf.runInTransaction(em -> {

                // -------- Author --------
                Author author = new Author();
                author.setName("Isaac Asimov");

                // -------- Book --------
                Book book = new Book();
                book.setIsbn("ISBN-001");
                book.setTitle("Fundación");
                book.setPrice(BigDecimal.valueOf(19.9));

                // relaciones
                book.setAuthors(List.of(author));
                author.setBooks(List.of(book));

                // -------- LineItem --------
                LineItem item = new LineItem();
                item.setId(1);
                item.setQuantity(2);
                item.setBook(book);

                book.setLineItem(List.of(item));

                // 🔥 SOLO persistimos el padre
                em.persist(book);

            });

        }


    }
}
