package com.Entities;



import jakarta.persistence.*;
@Entity
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
	private String contenu; 
	private Message(){
	}
	public Message(long id, String contenu) {
		this.id = id;
		this.contenu = contenu;
	}

	   
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getContenu() {
		return contenu;
	}
	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
}


