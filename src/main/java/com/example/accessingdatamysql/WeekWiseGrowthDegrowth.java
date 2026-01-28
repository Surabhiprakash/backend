package com.example.accessingdatamysql;

public interface WeekWiseGrowthDegrowth {

	public String getWeek_number();
	public String getWeek_start_date();
	public String getWeek_end_date();
	public String getTotal_sales();
	public String getTotal_returns();
	public String getTotal_net();
	public String getPct_growth_degrowth();
	public String getPct_change_from_first();
	
	public String getTotal_sales_qty();
	public String getTotal_returns_qty();
	public String getTotal_net_qty();
	public String getPct_growth_degrowth_qty();
	public String getPct_change_from_first_qty();
	
}
