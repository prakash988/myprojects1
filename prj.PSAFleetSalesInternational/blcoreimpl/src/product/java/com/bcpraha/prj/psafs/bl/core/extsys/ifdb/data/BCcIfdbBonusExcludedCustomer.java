package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

/**
 * <p>
 * Title: {@link BCcIfdbBonusExcludedCustomer}
 * </p>
 * <p>
 * Description: Ifdb bonus excluded customer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/9/2021 2:36 PM
 */
public class BCcIfdbBonusExcludedCustomer implements BCiIfdbBonusExcludedCustomer {

	private String bonusExcludedCustomerCode;
	private String bonusCode;
	private String customerCode;
	private String eventType;
	private String mandantCode;
	private String marketCode;

	@Override
	public String getBonusExcludedCustomerCode() {
		return bonusExcludedCustomerCode;
	}

	/**
	 * @param aBonusExcludedCustomerCode the bonus excluded customer code
	 */
	public void setBonusExcludedCustomerCode(String aBonusExcludedCustomerCode) {
		bonusExcludedCustomerCode = aBonusExcludedCustomerCode;
	}

	@Override
	public String getBonusCode() {
		return bonusCode;
	}

	/**
	 * @param aBonusCode the bonus code
	 */
	public void setBonusCode(String aBonusCode) {
		bonusCode = aBonusCode;
	}

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customer code
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	@Override
	public String getEventType() {
		return eventType;
	}

	/**
	 * @param aEventType the event type
	 */
	public void setEventType(String aEventType) {
		eventType = aEventType;
	}

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @param aMandantCode the mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * @param aMarketCode the country code
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}
}
