package com.fiancas.familia.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lancamentos")	
public class lancametos {
	
	@GetMapping
	public String lancamento() {
		
		return "Esta funfando";
		
		
		
	}
	

}
