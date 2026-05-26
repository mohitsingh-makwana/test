package com.Test.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResponseDto {
	
	private boolean status;
	
	private String userId;
	
	private String emailId;
	
	private String rollNo;
	
	private List<String> oddNumbers=new ArrayList<>();
	
	private List<String> evenNumbers=new ArrayList<>();
	
	private List<String> alphabets=new ArrayList<>();
	private List<String> specialCharacters=new ArrayList<>();
	
	private int sum;
	private String concateString;
	

}
