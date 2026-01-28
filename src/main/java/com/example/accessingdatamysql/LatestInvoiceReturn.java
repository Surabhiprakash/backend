package com.example.accessingdatamysql;

public interface LatestInvoiceReturn {

	String getInvoice_Pattern();
	
	String getLatest_Invoice_Number();
	
	String getLatest_Invoice_Date();
	
	String getNext_Invoice_Number();
	
	String getCredit_Note_Pattern();
	
	String getLatest_Credit_Note();
	
	String getLatest_Credit_Note_Date();
	
	String getNext_Credit_Note_Number();
	
}
