package com.abhinav.cc_backend_layer;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.abhinav.cc_backend_layer.model.CCMaster;
import com.abhinav.cc_backend_layer.model.CCMasterKey;
import com.abhinav.cc_backend_layer.model.EmployeeService;
import com.abhinav.cc_backend_layer.service.CCMasterService;
import com.abhinav.cc_backend_layer.service.CSVService;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ScheduledTasks {
	
	@Value("${authUserBP}")
	private String authUserBP;

	@Autowired
	CCMasterService ccMasterService;
	
	@Autowired
	CSVService csvService;
	
	@Autowired
	EmployeeService employeeService;

	@Scheduled(cron = "0 30 23 * * *", zone = "Asia/Kolkata")
	public void execute() {
		ccMasterService.sendNotifications();
	}
	
//	@Scheduled(cron = "0 10 0 * * *", zone = "Asia/Kolkata")
//	public void insertDailyRecord() {
//		employeeService.insertDailyRecord();
//	}
	
	@Scheduled(cron = "0 35 23 * * 0", zone = "Asia/Kolkata")
	public void backup() {
		ccMasterService.dataBackup();
	}

	@Scheduled(cron = "0 0 11 1 * *", zone = "Asia/Kolkata")
	public void insertOnFirstEveryMonth() {
		CCMaster ccMaster = new CCMaster();
		CCMasterKey key = new CCMasterKey();
		key.setCode("PNB02");
		key.setStmtMonthYear(getStmtMonthYear());
		key.setUsername(authUserBP);

		ccMaster.setMinAmt(13000);
		ccMaster.setTotalAmt(13000);
		ccMaster.setStmtDate(new java.sql.Date(System.currentTimeMillis()));
		ccMaster.setDueDate(getDueDate(20));
		ccMaster.setCurrentStatus("Bill Generated");

		ccMaster.setKey(key);
		log.info("PNB02 Record inserted:" + ccMasterService.create(ccMaster));
		
		key.setCode("SIP01");
		key.setStmtMonthYear(getStmtMonthYear());
		key.setUsername(authUserBP);

		ccMaster.setMinAmt(10000);
		ccMaster.setTotalAmt(10000);
		ccMaster.setStmtDate(new java.sql.Date(System.currentTimeMillis()));
		ccMaster.setDueDate(getDueDate(5));
		ccMaster.setCurrentStatus("Bill Generated");

		ccMaster.setKey(key);
		log.info("SIP01 Record inserted:" + ccMasterService.create(ccMaster));
		
		key.setCode("SIP02");
		key.setStmtMonthYear(getStmtMonthYear());
		key.setUsername(authUserBP);

		ccMaster.setMinAmt(5000);
		ccMaster.setTotalAmt(5000);
		ccMaster.setStmtDate(new java.sql.Date(System.currentTimeMillis()));
		ccMaster.setDueDate(getDueDate(5));
		ccMaster.setCurrentStatus("Bill Generated");

		ccMaster.setKey(key);
		log.info("SIP02 Record inserted:" + ccMasterService.create(ccMaster));
	}

	private String getStmtMonthYear() {
		Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"));
		cal.setTime(new Date());

		int month = cal.get(Calendar.MONTH) + 1;
		String monthStr = String.valueOf(month);

		if (monthStr.length() == 1) {
			monthStr = "0" + monthStr;
		}

		return monthStr + cal.get(Calendar.YEAR);
	}

	private java.sql.Date getDueDate(int date) {
		Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"));
		calendar.setTime(new Date(System.currentTimeMillis()));
		calendar.add(Calendar.DAY_OF_MONTH, date);
		return new java.sql.Date(calendar.getTimeInMillis());
	}
}
