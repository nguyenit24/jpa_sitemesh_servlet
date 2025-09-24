package enitty;

import jakarta.persistence.*;

@Entity
@Table(name = "rating")
public class Rating {
	@Id
	@ManyToOne
	@JoinColumn(name = "userid")
	private User user;
	
	@Id
	@ManyToOne
	@JoinColumn(name = "bookid")
	private Book book;
	
	@Column(columnDefinition = "TEXT")
    private String review_text;
	
	@Column(nullable = false)
	private int rating;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public String getReview_text() {
		return review_text;
	}

	public void setReview_text(String review_text) {
		this.review_text = review_text;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}
	
	
}
