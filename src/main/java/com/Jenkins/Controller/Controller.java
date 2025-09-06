package com.Jenkins.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller {
	
	@GetMapping ( value = "/jenkins" )
	public void jen() {
		System.out.println( "Welcome to Jenkins" );
	}
}
