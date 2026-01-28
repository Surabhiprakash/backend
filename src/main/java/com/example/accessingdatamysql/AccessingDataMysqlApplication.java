   package com.example.accessingdatamysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
@EnableCaching
//public class AccessingDataMysqlApplication {
public class AccessingDataMysqlApplication {

	public static void main(String[] args) {
		System.setProperty("user.timezone", "Asia/Dubai");
		SpringApplication.run(AccessingDataMysqlApplication.class, args);
		
		//System.out.println("Hello");
	}
	
	
}

