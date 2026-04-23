
package com.Rachitbadola.URL_Shortener;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // basically tells java that this url class is a table to store the data without this no table will be created java will not know to create a atable named url 
public class Url {

    @Id // tells java that give entry a id  
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment he  id number 1 then  2  then 3 .....
    private Long id;
    private String shortCode;
    private String longUrl;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public String getLongUrl() { return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }
}