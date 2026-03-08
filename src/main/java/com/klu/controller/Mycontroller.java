package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Vechicle;

@RestController
@RequestMapping("/di")
public class Mycontroller 
{
	@Autowired
	

	@Qualifier("bike")
	Vechicle v1;
	@Autowired
	@Qualifier("car")
	Vechicle c1;
	
	
	@GetMapping("/bike")
	public String bike()
	{
		return v1.start();
	}
	@GetMapping("/car")
	public String mycar() {
		return c1.start();
		
	}
  
}
