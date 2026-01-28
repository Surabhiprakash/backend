package com.example.accessingdatamysql;

public interface SalesReturnReport {

	String getDate();

	String getCustomer();

	String getCustomer_code();

	String getBranch();

	String getBranch_code();

	String getEmirates();

	String getStatus();

	String getRoute_code();

	String getSalesman_name();

	String getSalesman_code();

	String getSaleshelpername();

	String getSaleshelpercode();

	String getType();

	String getDocType();

	String getRefno();

	String getDocumentnumber();
	
	String getVehicleNo();

	String getOrderid();

	String getTotal_sales_items();

	String getTotal_sales_qty();

	String getSales_amount();

	String getSales_vat();

	String getTotal_sales_amount();

	String getTotalreturnitems();

	String getTotalreturnqty();

	String getReturnamount();

	String getReturnvat();

	String getTotalreturnamount();

	String getCancelorderitem();

	String getCancelorderqty();

	String getCancelorderamount();

	String getCancelordervat();

	String getCancelordertotalamount();

	String getComments();

	String getDate_time();

	String getTime();

	String getDay();

	String getMonth();

	String getYear();

	String getTime_difference();

}
