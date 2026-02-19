package com.ozandgtn.exception_management.scheduled;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class ScheduledExample {


	// saniye - dakika - saat - gün - ay - haftanın hangi günü - * * * * * *  - */5 -> DEMEK HER 5 SANİYEDE BİR ÇALIŞ DEMEK 
	@Scheduled(cron = " 0  15  19 * * * ")
	public void write1to10() {
          for(int i = 1 ; i<=10 ; i ++) {
        	  System.out.println(i);
          }
	}
	
	
	
	
	
	
	
	
}
