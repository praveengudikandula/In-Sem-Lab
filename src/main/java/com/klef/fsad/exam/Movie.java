package com.klef.fsad.exam;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date releaseDate;

    private String status;

    private String director;

    private double rating;

    public Movie() {}

    public Movie(String name, Date releaseDate, String status, String director, double rating) {
        this.name = name;
        this.releaseDate = releaseDate;
        this.status = status;
        this.director = director;
        this.rating = rating;
    }

    // Getters and Setters

    public int getId() { return id; }

    public String getName()
    {
    	return name;
    }
    public void setName(String name)
    {
    	this.name = name; 
    }

    public Date getReleaseDate() 
    { 
    	return releaseDate; 
    }
    public void setReleaseDate(Date releaseDate) 
    {
    	this.releaseDate = releaseDate; 
    }

    public String getStatus() 
    { 
    	return status; 
    }
    public void setStatus(String status) 
    { 
    	this.status = status; 
    }

    public String getDirector() 
    { 
    	return director; 
    }
    public void setDirector(String director) 
    { 
    	this.director = director; 
    }

    public double getRating() 
    { 
    	return rating; 
    }
    public void setRating(double rating) 
    { 
    	this.rating = rating; 
    }
}