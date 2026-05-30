package com.pw.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.pw.service.IRoomService;

@Component
public class PaymentRunner implements CommandLineRunner{
  @Autowired
	IRoomService service; 
	@Override
	public void run(String... args) throws Exception {
		service.pay();
		
	}

}
