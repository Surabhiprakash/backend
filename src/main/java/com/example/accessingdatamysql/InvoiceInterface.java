package com.example.accessingdatamysql;

public interface InvoiceInterface {

	String getOrderid();

	String getUser_id();

	String getOrderStatus();

	String getRouteName();

	String getVanName();

	String getOutlet_name();

	String getItemCount();

	String getInvoiceno();

	String getDelivered_datetime();

	String getInvoicetotal();

	String getTotalvatamount();

	String getTotalnetamount();

	String getCredit_amt();

	String getCredit_note();

	String getNetpayable();

	String getOrdered_datetime();

	String getReturnCount();

	String getReturned_datetime();

	String getCustomerName();
	
	String getInvoicewithoutrebate();

	String getOutletCode();

	String getCustomerCode();

	String getDelivered_qty();

}

