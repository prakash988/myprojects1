package com.bcpraha.prj.psafs.bl.core.extsys.isis.data;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcIsisEfft}
 * </p>
 * <p>
 * Description: ISIS EFFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:28 PM
 */
public class BCcIsisEfft implements BCiIsisEfft {

	private BCnExternalIsisDataType dataType;
	private String pays;
	private String marque;
	private String indInitDelta;
	private String indAppli;
	private String doType;
	private String doNumber;
	private String vin;
	private String ceElementCode;
	private String ceElementType;
	private String ceElementTypeDet;
	private BigDecimal ceBtCatalogAmount;
	private BigDecimal ceBtAmount;
	private BigDecimal ceDiscountPercentage;
	private BigDecimal ceDiscountAmount;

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
	public String getCeElementCode() {
		return ceElementCode;
	}

	/**
	 * @param aCeElementCode ce element code
	 */
	public void setCeElementCode(String aCeElementCode) {
		ceElementCode = aCeElementCode;
	}

	@Override
	public String getCeElementType() {
		return ceElementType;
	}

	/**
	 * @param aCeElementType ce element type
	 */
	public void setCeElementType(String aCeElementType) {
		ceElementType = aCeElementType;
	}

	@Override
	public String getCeElementTypeDet() {
		return ceElementTypeDet;
	}

	/**
	 * @param aCeElementTypeDet ce element type det
	 */
	public void setCeElementTypeDet(String aCeElementTypeDet) {
		ceElementTypeDet = aCeElementTypeDet;
	}

	@Override
	public BigDecimal getCeBtCatalogAmount() {
		return ceBtCatalogAmount;
	}

	/**
	 * @param aCeBtCatalogAmount ce bt catalog amount
	 */
	public void setCeBtCatalogAmount(BigDecimal aCeBtCatalogAmount) {
		ceBtCatalogAmount = aCeBtCatalogAmount;
	}

	@Override
	public BigDecimal getCeBtAmount() {
		return ceBtAmount;
	}

	/**
	 * @param aCeBtAmount ce bt amount
	 */
	public void setCeBtAmount(BigDecimal aCeBtAmount) {
		ceBtAmount = aCeBtAmount;
	}

	@Override
	public BigDecimal getCeDiscountPercentage() {
		return ceDiscountPercentage;
	}

	/**
	 * @param aCeDiscountPercentage ce discount percentage
	 */
	public void setCeDiscountPercentage(BigDecimal aCeDiscountPercentage) {
		ceDiscountPercentage = aCeDiscountPercentage;
	}

	@Override
	public BigDecimal getCeDiscountAmount() {
		return ceDiscountAmount;
	}

	/**
	 * @param aCeDiscountAmount ce discount amount
	 */
	public void setCeDiscountAmount(BigDecimal aCeDiscountAmount) {
		ceDiscountAmount = aCeDiscountAmount;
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
