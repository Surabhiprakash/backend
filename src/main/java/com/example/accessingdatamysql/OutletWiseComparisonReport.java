package com.example.accessingdatamysql;

public interface OutletWiseComparisonReport {
	
	public String getOutlet_name();
	public String getCurr_total_sales();
	public String getCurr_total_sales_qty();
	public String getCurr_total_returns();
	public String getCurr_total_return_qty();
	public String getCurr_total_net_sales();
	public String getCurr_total_net_qty();
	public String getPrev_total_sales();
	public String getPrev_total_sales_qty();
	public String getPrev_total_returns();
	public String getPrev_total_return_qty();
	public String getPrev_total_net_sales();
	public String getPrev_total_net_qty();

}
