package com.example.accessingdatamysql;

public interface BrandWiseComparisonReport {
	
	public String getBrand_name();
	public String getCurr_total_sales();
	public String getCurr_total_sale_qty();
	public String getCurr_total_returns();
	public String getCurr_total_return_qty();
	public String getCurr_total_net();
	public String getcurr_total_net_sale_qty();
	public String getPrev_total_sales();
	public String getPrev_total_sale_qty();
	public String getPrev_total_returns();
	public String getPrev_total_return_qty();
	public String getPrev_total_net();
	public String getPrev_total_net_sale_qty();

}
