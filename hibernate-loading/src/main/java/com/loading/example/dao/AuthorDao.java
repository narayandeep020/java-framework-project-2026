package com.loading.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.loading.example.modal.Author;
import com.loading.example.modal.Book;

public class AuthorDao {

	public static void main(String[] args) {
		Configuration configuration = new Configuration().configure();
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Author author = new Author();
		author.setName("Jems-Allen");

		Book b1 = new Book();
		b1.setTitle("Men-and-system");
		Book b2 = new Book();
		b2.setTitle("Poems-and-peace");

		b1.setAuthor(author);
		b2.setAuthor(author);

		// Data Save
//		session.save(b1);
//		session.save(b2);

		// Data Fetch
		Author a = session.get(Author.class, 1L);
		System.out.println(a.getId() + " " + a.getName());
		System.out.println(a.getBooks().size());

		tx.commit();
		session.close();
		sessionFactory.close();

	}
}
