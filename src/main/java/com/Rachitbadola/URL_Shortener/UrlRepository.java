package com.Rachitbadola.URL_Shortener;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


	public interface UrlRepository extends JpaRepository<Url, Long> {
	   Optional<Url>  findByShortCode(String shortCode);
	}
//so basically it helps us to use datatbase without the need of the sql 
	// without sql we can select delete and upld  url ids because of this url repositry it is who talks to database 

