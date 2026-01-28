package com.example.accessingdatamysql;

public interface CustomerSubcategoryWiseHistoricalSalesComparison {
	
	public String getCustomer_name();
	public String getSc_name();
	public String getCurr_yr_curr_mnth_sales();
	public String getCurr_yr_prev_mnth_sales();
	public String getPrev_yr_curr_mnth_sales();
	public String getPrev_yr_prev_mnth_sales();

}
