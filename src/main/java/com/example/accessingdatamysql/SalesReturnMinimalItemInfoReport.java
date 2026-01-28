package com.example.accessingdatamysql;

public interface SalesReturnMinimalItemInfoReport {
	
	public String getVanName();
	public String getYr();
	public String getMon();
	public String getTransaction_date();
	public String getCustomer_code();
	public String getOutlet();
	public String getSupervisor();
	public String getAgency();
	public String getCategoryName();
	public String getSub_category();
	public String getSKU();
	public String getUom();
	public String getActual_sales_qty();
	public String getActual_sales_amt();
	public String getActual_returns_qty();
	public String getActual_returns_amt();
	public String getNet_sales_qty();
	public String getNet_sales_amt();
	public String getReturn_pct();
}
