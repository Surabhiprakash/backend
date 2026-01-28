package com.example.accessingdatamysql;

public interface OrderConsolidationInterface {
	
	public String getExpectedDelivery();
	
	public String getRoute_id();
	
	public String getRoute_name();
	
	public String getCustomerCode();
	
	public String getCustomerName();
	
	public String getOutletCode();
	
	public String getOutlet_name();
	
	public String getTotalOrders();
	
	public String getApprovedOrders();
	
	public String getDeliveredOrders();
	
	public String getRejectedOrders();
	
	public String getCancelledOrders();
	
	public String getExtraOrders();
	
	public String getPendingdeliveryOrders();

}


