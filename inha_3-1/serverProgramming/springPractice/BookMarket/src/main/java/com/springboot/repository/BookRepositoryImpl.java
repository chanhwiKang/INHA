package com.springboot.repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.exception.BookIdException;
import com.springboot.domain.Book;

@Repository
public class BookRepositoryImpl implements BookRepository {
	
	private List<Book> listOfBooks = new ArrayList<Book>();
	@Autowired
	private JdbcTemplate jdbcTemplate;

	
	public BookRepositoryImpl() {
		
		Book book1 = new Book();
		book1.setBookId("ISBN1234");
		book1.setName("자바스크립트 입문");
		book1.setUnitPrice(new BigDecimal(30000));
		book1.setAuthor("조현영");
		book1.setDescription("js 입문 책에 대한 설명");
		book1.setPublisher("길벗");
		book1.setCategory("IT전문서");
		book1.setUnitsInStock(1000);
		book1.setReleaseDate("2024/02/20");
		book1.setFileName("Practice III.png");
		
		Book book2 = new Book();
		book2.setBookId("ISBN1235");
		book2.setName("파이썬 입문");
		book2.setUnitPrice(new BigDecimal(29000));
		book2.setAuthor("조용주, 임좌상");
		book2.setDescription("파이썬 입문 책에 대한 설명");
		book2.setPublisher("길벗");
		book2.setCategory("IT교육교재");
		book2.setUnitsInStock(1000);
		book2.setReleaseDate("2023/12/11");
		book2.setFileName("Practice II-II.png");
		
		listOfBooks.add(book1);
		listOfBooks.add(book2);
		
	}
	
	public List<Book> getAllBookList() {
		String sql = "SELECT * FROM book";
		List<Book> listOfBooks = new ArrayList<>();
		List<Map<String, Object>> rows = this.jdbcTemplate.queryForList(sql);
		for (Map<String, Object> row : rows) {
			Book book = new Book();
			book.setBookId((String) row.get("b_bookId"));
			book.setName((String) row.get("b_name"));
			book.setUnitPrice(new BigDecimal((Integer) row.get("b_unitPrice")));
			book.setAuthor((String) row.get("b_author"));
			book.setDescription((String) row.get("b_description"));
			book.setPublisher((String) row.get("b_publisher"));
			book.setCategory((String) row.get("b_category"));
			book.setUnitsInStock(new Long((String) row.get("b_unitsInStock")));
			book.setReleaseDate((String) row.get("b_releaseDate"));
			book.setCondition((String) row.get("b_condition"));
			book.setFileName((String) row.get("b_fileName"));
			listOfBooks.add(book);
		}
		return listOfBooks;
	}
	
	public Book getBookById(String bookId) {
		Book bookInfo = null;
		String sql = "SELECT count(*) FROM book where b_bookId=?";
		int rowCount = jdbcTemplate.queryForObject(sql, Integer.class, bookId);
		if (rowCount != 0) {
			sql = "SELECT * FROM book where b_bookId=?";
			bookInfo = jdbcTemplate.queryForObject(sql, new BookRowMapper(), bookId);
		}
		if (bookInfo == null)
			throw new BookIdException(bookId);
		return bookInfo;
	}

	@Override
	public void setNewBook(Book book) {
	    String SQL = "INSERT INTO book (b_bookId, b_name, b_unitPrice, b_author, b_description, "
	               + "b_publisher, b_category, b_unitsInStock, b_releaseDate, b_condition, b_fileName) "
	               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	    jdbcTemplate.update(SQL,
	        book.getBookId(),
	        book.getName(),
	        book.getUnitPrice(),
	        book.getAuthor(),
	        book.getDescription(),
	        book.getPublisher(),
	        book.getCategory(),
	        book.getUnitsInStock(),
	        book.getReleaseDate(),
	        book.getCondition(),
	        book.getFileName()
	    );
	}


	@Override
	public List<Book> getBookListByCategory(String category) {
		List<Book> booksByCategory = new ArrayList<Book>();
		String sql = "SELECT * FROM book where b_category LIKE '%" + category + "%'";
		List<Map<String, Object>> rows = this.jdbcTemplate.queryForList(sql);
		for (Map<String, Object> row : rows) {
			Book book = new Book();
			book.setBookId((String) row.get("b_bookId"));
			book.setName((String) row.get("b_name"));
			book.setUnitPrice(new BigDecimal((Integer) row.get("b_unitPrice")));
			book.setAuthor((String) row.get("b_author"));
			book.setDescription((String) row.get("b_description"));
			book.setPublisher((String) row.get("b_publisher"));
			book.setCategory((String) row.get("b_category"));
			book.setUnitsInStock(new Long((String) row.get("b_unitsInStock")));
			book.setReleaseDate((String) row.get("b_releaseDate"));
			book.setCondition((String) row.get("b_condition"));
			book.setFileName((String) row.get("b_fileName"));
			booksByCategory.add(book);
		}
		return booksByCategory;
	}

	public Set<Book> getBookListByFilter(Map<String, List<String>> filter) {
		Set<Book> booksByPublisher = new HashSet<Book>();
		Set<Book> booksByCategory = new HashSet<Book>();
		Set<String> booksByFilter = filter.keySet();
		if (booksByFilter.contains("publisher")) {
			for (int j = 0; j < filter.get("publisher").size(); j++) {
				String pubisherName = filter.get("publisher").get(j);

				String sql = "SELECT * FROM book where b_publisher LIKE '%" + pubisherName + "%'";
				List<Book> book = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Book.class));
				booksByPublisher.addAll(book);
			}
		}
		if (booksByFilter.contains("category")) {
			for (int i = 0; i < filter.get("category").size(); i++) {
				String category = filter.get("category").get(i);
				String sql = "SELECT * FROM book where b_category LIKE '%" + category + "%'";
				List<Book> list = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Book.class));
				booksByCategory.addAll(list);
			}
		}
		booksByCategory.retainAll(booksByPublisher);
		return booksByCategory;
	}
	
	public void setUpdateBook(Book book) {
	    if (book.getFileName() != null) {
	        String SQL = "UPDATE Book SET b_name = ?, b_unitPrice = ?, b_author = ?, b_description = ?, " +
	                     "b_publisher = ?, b_category = ?, b_unitsInStock = ?, b_releaseDate = ?, " +
	                     "b_condition = ?, b_fileName = ? WHERE b_bookId = ?";
	        jdbcTemplate.update(SQL,
	            book.getName(),
	            book.getUnitPrice(),
	            book.getAuthor(),
	            book.getDescription(),
	            book.getPublisher(),
	            book.getCategory(),
	            book.getUnitsInStock(),
	            book.getReleaseDate(),
	            book.getCondition(),
	            book.getFileName(),
	            book.getBookId()
	        );
	    } else {
	        String SQL = "UPDATE Book SET b_name = ?, b_unitPrice = ?, b_author = ?, b_description = ?, " +
	                     "b_publisher = ?, b_category = ?, b_unitsInStock = ?, b_releaseDate = ?, " +
	                     "b_condition = ? WHERE b_bookId = ?";
	        jdbcTemplate.update(SQL,
	            book.getName(),
	            book.getUnitPrice(),
	            book.getAuthor(),
	            book.getDescription(),
	            book.getPublisher(),
	            book.getCategory(),
	            book.getUnitsInStock(),
	            book.getReleaseDate(),
	            book.getCondition(),
	            book.getBookId()
	        );
	    }
	}

	public void setDeleteBook(String bookID) {
		String SQL = "DELETE from Book where b_bookId = ? ";
		jdbcTemplate.update(SQL, bookID);
	}

}
