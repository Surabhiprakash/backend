package com.example.accessingdatamysql;

public interface CustomerWiseComparisonReport {

	public String getCustomerName();
	public String getCurr_totalsales();
	public String getCurr_totalreturns();
	public String getCurr_totalnetsales();
	public String getCurr_sales_qty();
	public String getCurr_return_qty();
	public String getCurr_net_qty();
	public String getPrev_totalsales();
	public String getPrev_totalreturns();
	public String getPrev_totalnetsales();
	public String getPrev_sales_qty();
	public String getPrev_return_qty();
	public String getPrev_net_qty();
	
}
