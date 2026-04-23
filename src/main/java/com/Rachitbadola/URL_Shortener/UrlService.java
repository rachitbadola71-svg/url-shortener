package com.Rachitbadola.URL_Shortener;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service                             //basically it like a chef who actually does the work take url from repository and cook it to short code  
public class UrlService {
@Autowired                           // Spring, please automatically give me an instance of this, I don't want to create it manually with new

private UrlRepository urlRepository ; 
	
public 	String shortenUrl(String longUrl) {
	String shortCode = UUID.randomUUID().toString().substring(0,6); 
	Url url = new Url() ; 
	url.setLongUrl(longUrl); //takes the long long url form main url.java class 
	url.setShortCode(shortCode);
	urlRepository.save(url) ; // saves the url method 
	
	return shortCode ;  // that what we want  
}
public String getLongUrl(String shortCode) {
    Optional<Url> url = urlRepository.findByShortCode(shortCode);
    if (url.isPresent()) {
        return url.get().getLongUrl();
    }
    return null;

}

}
