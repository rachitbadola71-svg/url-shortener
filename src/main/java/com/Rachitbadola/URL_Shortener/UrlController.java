package com.Rachitbadola.URL_Shortener;

import java.net.URI;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController //recive and accept the input from outide worrld 
public class UrlController {

	@Autowired
	private UrlService urlService ; //we need the service here  because service is the acutalll work 
	
	@PostMapping("/shorten")  // shporten is just a name  in future if we want  to dlelete an url we will use delete simple 
	public String shortenUrl(@RequestBody String longUrl) { // requestbody grabs whatever the postman sends liek url 
		
		return urlService.shortenUrl(longUrl); 
	}
	@GetMapping ("/{shortCode}") // basically we going to capture  shortcode using getmapping 
	
	public ResponseEntity<Void> redirect(@PathVariable String shortCode){
	String longUrl = urlService.getLongUrl(shortCode) ;
	if (longUrl == null) {
        return ResponseEntity.notFound().build();
    }
	 return ResponseEntity 
			      .status(HttpStatus.FOUND)
			      .location(URI.create(longUrl)) 
			       . build() ; 
	 }
}
