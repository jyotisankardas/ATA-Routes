package com.example.demo.dto;

import java.sql.Time;

import lombok.Data;

@Data
public class Routedto {
	
	private String source;
	private String destination;
	private Float distance;
	private Time duration ;
	private Long userID;

}
