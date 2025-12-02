package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "MarkAverage")
public class MarkAverage {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true, nullable = true)
	private int id;
	
	@Column
	private String letter;
	
	@Column
	private int number;
	
	@OneToOne(mappedBy = "markAverage")
	private User user;
	
	public MarkAverage(){}
	
	public MarkAverage(int number, String letter) {
		this.letter = letter;
		this.number = number;
	}
	
	@Override
	public String toString() {
		return "MarkAverage [id=" + id + ", letter=" + letter + ", number=" + number + "]";
	}
	
	public User getUser() {
		return user;
	}
	
	public void setUser(User user) {
		this.user = user;
	}
	
}
