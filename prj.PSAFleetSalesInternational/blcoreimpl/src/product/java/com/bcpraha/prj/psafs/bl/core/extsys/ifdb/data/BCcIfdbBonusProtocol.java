package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcIfdbBonusProtocol}
 * </p>
 * <p>
 * Description: ifdb bonus protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/11/2021 11:23 AM
 */
public class BCcIfdbBonusProtocol implements BCiIfdbBonusProtocol {

	private String protocolCode;
	private String customerCode;
	private String country;
	private String protocolTypeCode;
	private Date validSince;
	private Date validUntil;
	private String currencyCode;
	private String filler;
	private String salesMonitoringCode;
	private String ownerUserCode;
	private String filler1;
	private String filler2;
	private String filler3;
	private String filler4;
	private String filler5;
	private String filler6;
	private String filler7;
	private Boolean bonusPsa;
	private String mandantCode;
	private String marketCode;

	/**
	 * @return the protocolCode
	 */
	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocolCode
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	/**
	 * @return the customerCode
	 */
	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customerCode
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	@Override
	public String getCountry() {
		return country;
	}

	/**
	 * @param aCountry the country
	 */
	public void setCountry(String aCountry) {
		country = aCountry;
	}

	/**
	 * @return the protocolTypeCode
	 */
	@Override
	public String getProtocolTypeCode() {
		return protocolTypeCode;
	}

	/**
	 * @param aProtocolTypeCode the protocolTypeCode
	 */
	public void setProtocolTypeCode(String aProtocolTypeCode) {
		protocolTypeCode = aProtocolTypeCode;
	}

	/**
	 * @return the validSince
	 */
	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the currencyCode
	 */
	@Override
	public String getCurrencyCode() {
		return currencyCode;
	}

	/**
	 * @param aCurrencyCode the currencyCode
	 */
	public void setCurrencyCode(String aCurrencyCode) {
		currencyCode = aCurrencyCode;
	}

	@Override
	public String getFiller() {
		return filler;
	}

	/**
	 * @param aFiller the filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}

	/**
	 * @return the salesMonitoringEnabled
	 */
	@Override
	public String getSalesMonitoringCode() {
		return salesMonitoringCode;
	}

	/**
	 * @param aSalesMonitoringCode the salesMonitoringEnabled
	 */
	public void setSalesMonitoringCode(String aSalesMonitoringCode) {
		salesMonitoringCode = aSalesMonitoringCode;
	}

	/**
	 * @return the ownerUserCode
	 */
	@Override
	public String getOwnerUserCode() {
		return ownerUserCode;
	}

	/**
	 * @param aOwnerUserCode the ownerUserCode
	 */
	public void setOwnerUserCode(String aOwnerUserCode) {
		ownerUserCode = aOwnerUserCode;
	}

	@Override
	public String getFiller1() {
		return filler1;
	}

	/**
	 * @param aFiller1 the filler1
	 */
	public void setFiller1(String aFiller1) {
		filler1 = aFiller1;
	}

	@Override
	public String getFiller2() {
		return filler2;
	}

	/**
	 * @param aFiller2 the filler2
	 */
	public void setFiller2(String aFiller2) {
		filler2 = aFiller2;
	}

	@Override
	public String getFiller3() {
		return filler3;
	}

	/**
	 * @param aFiller3 the filler3
	 */
	public void setFiller3(String aFiller3) {
		filler3 = aFiller3;
	}

	@Override
	public String getFiller4() {
		return filler4;
	}

	/**
	 * @param aFiller4 the filler4
	 */
	public void setFiller4(String aFiller4) {
		filler4 = aFiller4;
	}

	@Override
	public String getFiller5() {
		return filler5;
	}

	/**
	 * @param aFiller5 the filler5
	 */
	public void setFiller5(String aFiller5) {
		filler5 = aFiller5;
	}

	@Override
	public String getFiller6() {
		return filler6;
	}

	/**
	 * @param aFiller6 the filler6
	 */
	public void setFiller6(String aFiller6) {
		filler6 = aFiller6;
	}

	@Override
	public String getFiller7() {
		return filler7;
	}

	/**
	 * @param aFiller7 the filler7
	 */
	public void setFiller7(String aFiller7) {
		filler7 = aFiller7;
	}

	@Override
	public Boolean getBonusPsa() {
		return bonusPsa;
	}

	/**
	 * @param aBonusPsa bonus PSA
	 */
	public void setBonusPsa(Boolean aBonusPsa) {
		bonusPsa = aBonusPsa;
	}

	/**
	 * @return the mandantCode
	 */
	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @param aMandantCode the mandantCode
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	/**
	 * @return the countryCode
	 */
	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * @param aMarketCode the countryCode
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}
}
