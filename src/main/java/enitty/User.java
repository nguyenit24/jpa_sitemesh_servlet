package enitty;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false)
	private int phone;
	
	@Column(nullable = false,columnDefinition = "nvarchar(200)")
	private String fullname;
	
	@Column(nullable = false,columnDefinition = "varchar(100)")
	private String email;
	
	@Column(nullable = false,columnDefinition = "varchar(100)")
	private String passwd;
	
	@Column(nullable = false,columnDefinition = "datetime" )
	private Date signupdate;
	
	@Column(nullable = false,columnDefinition = "datetime" )
	private Date last_login;
	
	@Column(nullable = false, columnDefinition = "bit")
	private boolean is_admin;
	
	@OneToMany(mappedBy = "user",fetch = FetchType.EAGER)
	private List<Rating> ratings;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getPhone() {
		return phone;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswd() {
		return passwd;
	}

	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}

	public Date getSignupdate() {
		return signupdate;
	}

	public void setSignupdate(Date signupdate) {
		this.signupdate = signupdate;
	}

	public Date getLast_login() {
		return last_login;
	}

	public void setLast_login(Date last_login) {
		this.last_login = last_login;
	}

	public boolean isIs_admin() {
		return is_admin;
	}

	public void setIs_admin(boolean is_admin) {
		this.is_admin = is_admin;
	}

	public List<Rating> getRatings() {
		return ratings;
	}

	public void setRatings(List<Rating> ratings) {
		this.ratings = ratings;
	}
	
	
}
