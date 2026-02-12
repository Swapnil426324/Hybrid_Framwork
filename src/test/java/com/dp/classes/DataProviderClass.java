package com.dp.classes;

import org.testng.annotations.DataProvider;

import com.jbk.utilities.ReadExcel;

public class DataProviderClass {

	@DataProvider(name = "userData")
	String[][] testData() throws Exception {	
		return ReadExcel.excelRead("loginTestData", "AddUsers");			
	}
}
