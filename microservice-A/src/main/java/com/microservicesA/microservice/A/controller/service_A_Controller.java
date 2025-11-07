package com.microservicesA.microservice.A.controller;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service_A")
public class service_A_Controller {

    @RequestMapping(value="/info",method=RequestMethod.GET)
	public ResponseEntity<?> test()
	{
		String Message="Service A is working fine";
		Map<String,String> map=new HashMap<String,String>();
		map.put("Message", Message);
		map.put("Status", "Success");
		System.out.println("called.......................................");
		return new ResponseEntity<>(map, HttpStatus.OK);
	}
    
}
