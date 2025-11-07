package com.microservicesB.microservice.B.controller;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service_B")
public class service_A_Controller {

    @RequestMapping(value="/info",method=RequestMethod.GET)
	public ResponseEntity<?> test()
	{
		String Message="Service B is working fine";
		Map<String,String> map=new HashMap<String,String>();
		map.put("Message", Message);
		map.put("Status", "Success");
		return new ResponseEntity<>(map, HttpStatus.OK);
	}
    
}
