package com.example.accessingdatamysql;

public interface CustomerWiseRebate {
	
	public String getCustomercode();
	public String getCustomer_name();
	public String getSales_qty();
	public String getSales_amt();
	public String getReturn_qty();
	public String getReturn_amt();
	public String getNet_qty();
	public String getNet_amt();
	public String getRebate();
	public String getNet_amt_after_discount();
	public String getTotal_purchase_price();
	public String getProfit_amt();
	public String getProfit_percentage();
	public String getRebate_percentage();

}
