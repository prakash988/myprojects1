package com.bcpraha.prj.psafs.bl.core.extsys.isis.data;

/**
 * <p>
 * Title: {@link BCcIsisCoft}
 * </p>
 * <p>
 * Description: ISIS COFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:29 PM
 */
public class BCcIsisCoft implements BCiIsisCoft {

	private BCnExternalIsisDataType dataType;
	private String pays;
	private String marque;
	private String indInitDelta;
	private String indAppli;
	private String doType;
	private String doNumber;
	private String vin;
	private String orNumber;
	private String orCustomerCode;

	@Override
	public BCnExternalIsisDataType getDataType() {
		return dataType;
	}

	/**
	 * Sets data type.
	 *
	 * @param aDataType the a data type
	 */
	public void setDataType(BCnExternalIsisDataType aDataType) {
		dataType = aDataType;
	}

	@Override
	public String getPays() {
		return pays;
	}

	/**
	 * Sets code pays.
	 *
	 * @param aPays the a code pays
	 */
	public void setPays(String aPays) {
		pays = aPays;
	}

	@Override
	public String getMarque() {
		return marque;
	}

	/**
	 * Sets marque.
	 *
	 * @param aMarque the a marque
	 */
	public void setMarque(String aMarque) {
		marque = aMarque;
	}

	@Override
	public String getIndInitDelta() {
		return indInitDelta;
	}

	/**
	 * @param aIndInitDelta ind init delta
	 */
	public void setIndInitDelta(String aIndInitDelta) {
		indInitDelta = aIndInitDelta;
	}

	@Override
	public String getIndAppli() {
		return indAppli;
	}

	/**
	 * Sets ind appli.
	 *
	 * @param aIndAppli the a ind appli
	 */
	public void setIndAppli(String aIndAppli) {
		indAppli = aIndAppli;
	}

	@Override
	public String getDoType() {
		return doType;
	}

	/**
	 * @param aDoType do type
	 */
	public void setDoType(String aDoType) {
		doType = aDoType;
	}

	@Override
	public String getDoNumber() {
		return doNumber;
	}

	/**
	 * @param aDoNumber do number
	 */
	public void setDoNumber(String aDoNumber) {
		doNumber = aDoNumber;
	}

	@Override
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	@Override
	public String getOrNumber() {
		return orNumber;
	}

	/**
	 * @param aOrNumber or number
	 */
	public void setOrNumber(String aOrNumber) {
		orNumber = aOrNumber;
	}

	@Override
	public String getOrCustomerCode() {
		return orCustomerCode;
	}

	/**
	 * @param aOrCustomerCode or customer number
	 */
	public void setOrCustomerCode(String aOrCustomerCode) {
		orCustomerCode = aOrCustomerCode;
	}

	@Override
	public String getMandantCode() {
		return getMarque();
	}

	@Override
	public String getMarketCode() {
		return getPays();
	}
}
