package com.sunil.student;

import org.springframework.stereotype.Component;

@Component
public class Home {
		private String HouseName;
		private String Address;
		
		
		
		public String getHouseName() {
			return HouseName;
		}
		public void setHouseName(String houseName) {
			HouseName = houseName;
		}
		public String getAddress() {
			return Address;
		}
		public void setAddress(String address) {
			Address = address;
		}
		
		
		public void connect() {
			System.out.println("Internet Connected.......");
		}
		
}
