package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

/**
 * <p>
 * Title: {@link BCcIfdbBonusExcludedCustomerLeaser}
 * </p>
 * <p>
 * Description: bonus excluded customer leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 4:04 PM
 */
public class BCcIfdbBonusExcludedCustomerLeaser implements BCiIfdbBonusExcludedCustomerLeaser {

	private String bonusExcludedCustomerLeaserCode;
	private String protocolCode;
	private String customerLeaserCode;
	private String eventType;
	private String mandantCode;
	private String marketCode;

	@Override
	public String getBonusExcludedCustomerLeaserCode() {
		return bonusExcludedCustomerLeaserCode;
	}

	/**
	 * @param aBonusExcludedCustomerLeaserCode the bonus excluded customer leaser code
	 */
	public void setBonusExcludedCustomerLeaserCode(String aBonusExcludedCustomerLeaserCode) {
		bonusExcludedCustomerLeaserCode = aBonusExcludedCustomerLeaserCode;
	}

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocol code
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	@Override
	public String getCustomerLeaserCode() {
		return customerLeaserCode;
	}

	/**
	 * @param aCustomerLeaserCode the customer leaser code
	 */
	public void setCustomerLeaserCode(String aCustomerLeaserCode) {
		customerLeaserCode = aCustomerLeaserCode;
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
