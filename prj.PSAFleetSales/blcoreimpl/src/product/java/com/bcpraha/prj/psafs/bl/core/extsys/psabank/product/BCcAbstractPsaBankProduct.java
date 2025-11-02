package com.bcpraha.prj.psafs.bl.core.extsys.psabank.product;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcAbstractPsaBankProduct}
 * </p>
 * <p>
 * Description: PSA bank product data container implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/20/2019 8:54 AM
 */
public abstract class BCcAbstractPsaBankProduct implements BCiPsaBankProduct {

	private String bankProductNumber;
	private String campaignName;
	private String dealerNumber;
	private String vin;
	private Date requestDate;
	private String bankProductCode;
	private String bankProductName;
	private String customerContractUsageTypes;
	private Date invoiceDate;
	private BigDecimal amount;

	@Override
	public String getBankProductNumber() {
		return bankProductNumber;
	}

	@Override
	public String getCampaignName() {
		return campaignName;
	}

	@Override
	public String getDealerNumber() {
		return dealerNumber;
	}

	@Override
	public String getVin() {
		return vin;
	}

	@Override
	public Date getRequestDate() {
		return requestDate;
	}

	@Override
	public String getBankProductCode() {
		return bankProductCode;
	}

	@Override
	public String getBankProductName() {
		return bankProductName;
	}

	@Override
	public String getCustomerContractUsageTypes() {
		return customerContractUsageTypes;
	}

	@Override
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	@Override
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param aBankProductNumber bank product number
	 */
	public void setBankProductNumber(String aBankProductNumber) {
		bankProductNumber = aBankProductNumber;
	}

	/**
	 * @param aCampaignName campaign name
	 */
	public void setCampaignName(String aCampaignName) {
		campaignName = aCampaignName;
	}

	/**
	 * @param aDealerNumber dealer number
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @param aVin vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @param aRequestDate request date
	 */
	public void setRequestDate(Date aRequestDate) {
		requestDate = aRequestDate;
	}

	/**
	 * @param aBankProductCode bank product date
	 */
	public void setBankProductCode(String aBankProductCode) {
		bankProductCode = aBankProductCode;
	}

	/**
	 * @param aBankProductName bank product name
	 */
	public void setBankProductName(String aBankProductName) {
		bankProductName = aBankProductName;
	}

	/**
	 * @param aCustomerContractUsageTypes customer contract usage types
	 */
	public void setCustomerContractUsageTypes(String aCustomerContractUsageTypes) {
		customerContractUsageTypes = aCustomerContractUsageTypes;
	}

	/**
	 * @param aInvoiceDate invoice date
	 */
	public void setInvoiceDate(Date aInvoiceDate) {
		invoiceDate = aInvoiceDate;
	}

	/**
	 * @param aAmount amount
	 */
	public void setAmount(BigDecimal aAmount) {
		amount = aAmount;
	}
}
