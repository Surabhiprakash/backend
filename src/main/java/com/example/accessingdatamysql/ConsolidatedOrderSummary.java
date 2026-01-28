package com.example.accessingdatamysql;

public interface ConsolidatedOrderSummary {
	
	public String getApproved_Orders();
	public String getPending_Orders();
	public String getExtra_Orders();
	public String getTotal_Delivered();
	public String getApproved_Delivered();
	public String getDelivered_percentage();

}
