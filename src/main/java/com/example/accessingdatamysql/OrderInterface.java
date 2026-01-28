package com.example.accessingdatamysql;

interface OrderOutletInterface {
	String getId();

	String getOrderid();

	String getOutlet_id();

	String getOutletName();

	String getAgency_id();

	String getAgencyName();

	String getItem_id();

	String getItemName();

	String getUom();

	String getQuantities();
}

interface OrderInterface {
	String getUser_id();

	String getVan_id();

	String getOrdered_datetime();

	String getOrderStatus();

	String getApprovedBy();

	String getApproved_datetime();

	String getDelivered_datetime();

	String getItem_code();

	String getOrdered_qty();

	String getApproved_qty();

	String getDelivered_qty();

	String getRebate();

	String getUom_id();
}

interface allOrderInterface {

	String getId();

	String getOrderid();

	String getUser_id();

	String getVan_id();

	String getOutlet_id();

	String getOrdered_datetime();

	String getOrderStatus();

	String getRouteName();

	String getVanName();

	String getRoute_id();

	String getOutlet_name();

	String getItemCount();

	String getInvoiceno();

	String getOutletCode();

	String getDelivered_datetime();

	String getInvoicetotal();

	String getCustomerName();

	String getExpectedDelivery();

}

interface OrderBasedOnIdInterface {

	String getId();

	String getOrderid();

	String getItemName();

	String getItem_id();

	String getItem_code();

	String getVan_id();

	String getUser_id();

	String getOutlet_id();

	String getOrdered_datetime();

	String getOrderStatus();

	String getApproved_datetime();

	String getUomId();

	String getUom();

	String getRoute_id();

	String getOrdered_qty();

	String getOutletName();

	String getAgency_id();

	String getAgencyName();

	String getQuantities();
	
	String getChanged_qty();

	String getApproved_qty();

	String getApprovedBy();
	
	String getSellingPrice();

}

interface ApprovedOrderInterface {

	String getId();

	String getOrderid();

	String getUser_id();

	String getRoute_id();

	String getRouteName();

	String getVan_id();

	String getOutlet_id();

	String getOutletName();

	String getOrdered_datetime();

	String getOrderStatus();

	String getVanName();

	String getOutletCode();

}

interface ApprovedOrderBsdOnOrderInterface {

	String getId();

	String getOrderid();

	String getVan_id();

	String getUser_id();

	String getOutlet_id();

	String getOrdered_datetime();

	String getOrderStatus();

	String getApproved_datetime();

	String getItemName();

	String getItem_id();

	String getUomId();

	String getUom();

	String getRoute_id();

	String getOrdered_qty();

	String getOutletName();

	String getPo_reference();

	String getAgencyName();

	String getApproved_qty();

}

interface ApprovedOrderBsdOnVanInterface {

	String getId();

	String getOrderid();

	String getVan_id();

	String getUser_id();

	String getOutlet_id();

	String getOrdered_datetime();

	String getOrderStatus();

	String getApproved_datetime();

	String getItemName();

	String getItem_id();

	String getUom();

	String getUomId();

	String getOrdered_qty();

	String getOutletName();

	String getVanName();

	String getApproved_qty();

	String getApprovedBy();

	String getPo_reference();

	String getPoRefName();

	String getPocreated_datetime();

	String getCategoryName();

	String getSubCategory_name();
}

interface ItemwiseOrderPerVanInterface {

	String getVan_id();

	String getVanName();

	String getItemCode();

	String getItem_id();

	String getItemName();

	String getTotal_orderedqty();

	String getTotal_approvedqty();
	
	String getTotal_ucs_approved_qty();
	
	String getTotal_auhcoop_approved_qty();

	String getAgency_code();

	String getCategoryName();

	String getSubCategory_name();

	String getPo_reference();

}

interface PoDetailsInterface {

	String getVan_id();

	String getVanName();

	String getItem_id();

	String getItemName();

	String getPurchasePrice();

	String getTotal_orderedqty();

	String getTotal_approvedqty();

	String getBarcode();

	String getRouteCode();

}

interface OrderItemComboInterface {

	String getOrderid();

	String getItem_id();
}

interface ItemIdCodeInterface {

	String getItemCode();

	String getItemid();
}

interface historyPoInterface {

	String getPo_reference();

	String getPoRefName();

	String getPocreated_datetime();

	String getOutlet_id();

	String getOutletName();

	String getAgencyCode();

	String getAgencyName();

	String getCustomerName();

	String getDiscreapancy_status();

}

interface historyPoInterfaceForGFC {

	String getPo_reference();

	String getPoRefName();

	String getPocreated_date();

	String getAgencyName();

	String getApproved_qty();

	String getApproved_value();

}

interface eachPoInterface {

	String getPo_reference();

	String getPoRefName();

	String getPocreated_datetime();

	String getOutletName();

	String getAgencyName();

	String getCustomerName();

	String getItem_code();

	String getQuantity();

	String getVanName();

	String getVan_id();

	String getItemName();

	String getPurchasePrice();

	String getItem_id();

	String getTotalorderedqty();

	String getTotalapproved();

	String getTotalloaded();

	String getDiscrepancy_Status();

	String getDiscrepancy_Description();

	String getDiscrepancy();

	String getBarcode();

	String getSupplier_itemcode();

	String getRouteCode();

}

interface invoiceInfoInterface {

	String getInvoiceno();

	String getOrderid();

	String getItemtotal();

	String getRebate();

	String getVat();

	String getItemName();

	String getAgencyName();

	String getInvoicetotal();

	String getDelivered_qty();

	String getDelivered_datetime();

	String getVatamount();

	String getRebateamount();

	String getOutletName();

	String getCustomerName();

	String getNetamount();

	String getSellingPrice();

	String getCustomerCode();

	String getOutletCode();

	String getItemCode();

	String getBarcode();
	
	String getPluCode();
}

interface TotalQtyAndPriceInterface {

	String getTotalQty();

	String getTotalPurchasePrice();

	String getItemName();

	String getItem_id();

	String getBarcode();

	String getPo_reference();

}

interface CreditNoteInterface {

	String getCredit_note();

	String getReturnitemtotalprice();

	String getReturnnetamount();

	String getReturnvatamount();

	String getItemName();

	String getAgencyName();

	String getReturned_datetime();

	String getOutletName();

	String getCustomerName();

	String getReturned_qty();

	String getReason();

	String getVat();

	String getRebate();

	String getSellingPrice();

}

interface CreditNoteWithoutInvoiceInterface {

	String getItem_code();

	String getReturned_qty();

	String getReturned_datetime();

	String getCredit_noteid();

	String getCreditnotetotalamt();

	String getReturnitemtotalprice();

	String getReturnnetamount();

	String getReturntotalnetamount();

	String getReturnvatamount();

	String getReturntotalvatamount();

	String getReason();

	String getRefno();

	String getComments();

	String getCreditwithoutrebate();

	String getVan_id();

	String getOutletCode();

	String getOutletName();

	String getVanName();

	String getCustomerCode();

	String getCustomerName();

	String getItemCount();

	String getSalesmanName();

	String getCategoryName();
}

interface CreditNoteInterfaceWIthindividualItem {

	String getItem_code();

	String getReturned_qty();

	String getReturned_datetime();

	String getReturnitemtotalprice();

	String getReturnnetamount();

	String getReturnvatamount();

	String getReason();

	String getOutletName();

	String getVanName();

	String getItemName();

	String getCustomerName();

	String getVat();

	String getRebate();

	String getSellingPrice();

}
