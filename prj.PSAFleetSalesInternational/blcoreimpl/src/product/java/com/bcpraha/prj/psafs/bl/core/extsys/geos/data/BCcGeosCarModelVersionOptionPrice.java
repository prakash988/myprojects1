package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcGeosCarModelVersionOptionPrice}
 * </p>
 * <p>
 * Description: geos car model version option price
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 9:59 AM
 */
public class BCcGeosCarModelVersionOptionPrice extends BCcCommonGeosData implements BCiGeosCarModelVersionOptionPrice {

	private String lcdvCode;
	private String carModelOptionCode;
	private BCiDataFiller filler;
	private BCnCarModelOptionType carModelOptionType;
	private String clientTarifAttr;
	private BCiDataFiller filler2;
	private String categoryTarAttr;
	private Date validSince;
	private Date validUntil;
	private BigDecimal price1;
	private BigDecimal price2;
	private BigDecimal price3;
	private BigDecimal price4;
	private String attrTva;
	private String tarifCode;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getIdentifier() {
		return getLcdvCode();
	}

	@Override
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * Sets car lcdv code
	 *
	 * @param aLcdvCode value of lcdv code
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	@Override
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * Sets car option code
	 *
	 * @param aCarModelOptionCode value of car option code
	 */
	public void setCarModelOptionCode(String aCarModelOptionCode) {
		carModelOptionCode = aCarModelOptionCode;
	}

	@Override
	public BCiDataFiller getFiller() {
		return filler;
	}

	/**
	 * Sets filler
	 *
	 * @param aFiller value of filler
	 */
	public void setFiller(BCiDataFiller aFiller) {
		filler = aFiller;
	}

	@Override
	public BCnCarModelOptionType getCarModelOptionType() {
		return carModelOptionType;
	}

	/**
	 * Sets car option type code
	 *
	 * @param aCarModelOptionType value of car option type
	 */
	public void setCarModelOptionType(BCnCarModelOptionType aCarModelOptionType) {
		carModelOptionType = aCarModelOptionType;
	}

	@Override
	public String getClientTarifAttr() {
		return clientTarifAttr;
	}

	/**
	 * Sets client tarif attr
	 *
	 * @param aClientTarifAttr value of client tarif attr
	 */
	public void setClientTarifAttr(String aClientTarifAttr) {
		clientTarifAttr = aClientTarifAttr;
	}

	@Override
	public BCiDataFiller getFiller2() {
		return filler2;
	}

	/**
	 * Sets filler 2
	 *
	 * @param aFiller2 value of filler 2
	 */
	public void setFiller2(BCiDataFiller aFiller2) {
		filler2 = aFiller2;
	}

	@Override
	public String getCategoryTarAttr() {
		return categoryTarAttr;
	}

	/**
	 * Sets category tar attr
	 *
	 * @param aCategoryTarAttr value of category tar attr
	 */
	public void setCategoryTarAttr(String aCategoryTarAttr) {
		categoryTarAttr = aCategoryTarAttr;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since
	 *
	 * @param aValidSince value of valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until
	 *
	 * @param aValidUntil value of valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	@Override
	public BigDecimal getPrice1() {
		return price1;
	}

	/**
	 * Sets price
	 *
	 * @param aPrice1 value of price
	 */
	public void setPrice1(BigDecimal aPrice1) {
		price1 = aPrice1;
	}

	/**
	 * Sets price
	 *
	 * @return value of price
	 */
	@Override
	public BigDecimal getPrice2() {
		return price2;
	}

	/**
	 * Sets price
	 *
	 * @param aPrice2 value of price
	 */
	public void setPrice2(BigDecimal aPrice2) {
		price2 = aPrice2;
	}

	@Override
	public BigDecimal getPrice3() {
		return price3;
	}

	/**
	 * Sets price
	 *
	 * @param aPrice3 value of price
	 */
	public void setPrice3(BigDecimal aPrice3) {
		price3 = aPrice3;
	}

	@Override
	public BigDecimal getPrice4() {
		return price4;
	}

	/**
	 * Sets price
	 *
	 * @param aPrice4 value of price
	 */
	public void setPrice4(BigDecimal aPrice4) {
		price4 = aPrice4;
	}

	@Override
	public String getAttrTva() {
		return attrTva;
	}

	/**
	 * Sets attr tva
	 *
	 * @param aAttrTva value of attr tva
	 */
	public void setAttrTva(String aAttrTva) {
		attrTva = aAttrTva;
	}

	@Override
	public String getTarifCode() {
		return tarifCode;
	}

	/**
	 * Sets tarif code
	 *
	 * @param aTarifCode value of tarif code
	 */
	public void setTarifCode(String aTarifCode) {
		tarifCode = aTarifCode;
	}

	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * Sets product brand code
	 *
	 * @param aProductBrandCode value of product brand code
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	@Override
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}
}
