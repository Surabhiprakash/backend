package com.example.accessingdatamysql;

public interface CustomerSubcategoryItemWiseHistoricalSalesComparison {
	
	public String getCustomer_name();
	public String getSc_name();
	public String getItemName();
	public String getCurr_yr_curr_mnth_sales();
	public String getCurr_yr_prev_mnth_sales();
	public String getPrev_yr_curr_mnth_sales();
	public String getPrev_yr_prev_mnth_sales();

}
