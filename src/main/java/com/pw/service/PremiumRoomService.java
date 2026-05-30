package com.pw.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
@Component
@Profile("premium")
public class PremiumRoomService implements IRoomService{
	@Value("${customerName}")
	private String customerName;
	@Value("${roomRent}")
	private double roomRent;
	@Value("${foodCharge}")
	private double foodCharge;
	@Value("${days}")
	private int day;
	@Value("${laundryCharge}")
	private double laundryCharge;
   
	@Override
	public void pay() {
		
		Double Room_Cost=roomRent*day;
		double Subtotal = Room_Cost + foodCharge + laundryCharge;
		Double Gst=18/100*Subtotal;
		System.out.println("Final Bill:=" +Subtotal+Gst);
		
	}
	

}
