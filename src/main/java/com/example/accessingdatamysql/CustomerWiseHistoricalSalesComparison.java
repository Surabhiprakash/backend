package com.example.accessingdatamysql;

public interface CustomerWiseHistoricalSalesComparison {
	
	public String getRetail_customerName();
	public String getCurr_yr_curr_mnth_sales();
	public String getCurr_yr_prev_mnth_sales();
	public String getPrev_yr_curr_mnth_sales();
	public String getPrev_yr_prev_mnth_sales();

}
