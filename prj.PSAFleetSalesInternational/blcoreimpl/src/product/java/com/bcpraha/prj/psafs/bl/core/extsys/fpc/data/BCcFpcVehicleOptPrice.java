package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcFpcVehicleOptPrice}
 * </p>
 * <p>
 * Description: Vehicle opt price
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:32
 */
public class BCcFpcVehicleOptPrice extends BCcCommonFpcData implements BCiFpcVehicleOptPrice {

	private BigDecimal basePrice;
	private BigDecimal dealerContributionMargin;
	private BigDecimal define1;
	private BigDecimal define2;
	private BigDecimal define3;
	private BigDecimal define4;
	private BigDecimal define5;
	private BigDecimal define6;
	private BigDecimal define7;
	private BigDecimal define8;
	private String mandantCode;
	private String modelCode;
	private String optionalCode;
	private String priceListsCategoriesCode;
	private BigDecimal priceTurnkey;
	private String serieCode;
	private String specialSerieCode;
	private String versionCode;

	public BigDecimal getBasePrice() {
		return basePrice;
	}

	/**
	 * Sets base price.
	 *
	 * @param aBasePrice the a base price
	 */
	public void setBasePrice(BigDecimal aBasePrice) {
		basePrice = aBasePrice;
	}

	public BigDecimal getDealerContributionMargin() {
		return dealerContributionMargin;
	}

	/**
	 * Sets dealer contribution margin.
	 *
	 * @param aDealerContributionMargin the a dealer contribution margin
	 */
	public void setDealerContributionMargin(BigDecimal aDealerContributionMargin) {
		dealerContributionMargin = aDealerContributionMargin;
	}

	public BigDecimal getDefine1() {
		return define1;
	}

	/**
	 * Sets define 1.
	 *
	 * @param aDefine1 the a define 1
	 */
	public void setDefine1(BigDecimal aDefine1) {
		define1 = aDefine1;
	}

	public BigDecimal getDefine2() {
		return define2;
	}

	/**
	 * Sets define 2.
	 *
	 * @param aDefine2 the a define 2
	 */
	public void setDefine2(BigDecimal aDefine2) {
		define2 = aDefine2;
	}

	public BigDecimal getDefine3() {
		return define3;
	}

	/**
	 * Sets define 3.
	 *
	 * @param aDefine3 the a define 3
	 */
	public void setDefine3(BigDecimal aDefine3) {
		define3 = aDefine3;
	}

	public BigDecimal getDefine4() {
		return define4;
	}

	/**
	 * Sets define 4.
	 *
	 * @param aDefine4 the a define 4
	 */
	public void setDefine4(BigDecimal aDefine4) {
		define4 = aDefine4;
	}

	public BigDecimal getDefine5() {
		return define5;
	}

	/**
	 * Sets define 5.
	 *
	 * @param aDefine5 the a define 5
	 */
	public void setDefine5(BigDecimal aDefine5) {
		define5 = aDefine5;
	}

	public BigDecimal getDefine6() {
		return define6;
	}

	/**
	 * Sets define 6.
	 *
	 * @param aDefine6 the a define 6
	 */
	public void setDefine6(BigDecimal aDefine6) {
		define6 = aDefine6;
	}

	public BigDecimal getDefine7() {
		return define7;
	}

	/**
	 * Sets define 7.
	 *
	 * @param aDefine7 the a define 7
	 */
	public void setDefine7(BigDecimal aDefine7) {
		define7 = aDefine7;
	}

	public BigDecimal getDefine8() {
		return define8;
	}

	/**
	 * Sets define 8.
	 *
	 * @param aDefine8 the a define 8
	 */
	public void setDefine8(BigDecimal aDefine8) {
		define8 = aDefine8;
	}

	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * Sets mandant code.
	 *
	 * @param aMandantCode the a mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	public String getModelCode() {
		return modelCode;
	}

	/**
	 * Sets model code.
	 *
	 * @param aModelCode the a model code
	 */
	public void setModelCode(String aModelCode) {
		modelCode = aModelCode;
	}

	public String getOptionalCode() {
		return optionalCode;
	}

	/**
	 * Sets optional code.
	 *
	 * @param aOptionalCode the a optional code
	 */
	public void setOptionalCode(String aOptionalCode) {
		optionalCode = aOptionalCode;
	}

	public String getPriceListsCategoriesCode() {
		return priceListsCategoriesCode;
	}

	/**
	 * Sets price lists categories code.
	 *
	 * @param aPriceListsCategoriesCode the a price lists categories code
	 */
	public void setPriceListsCategoriesCode(String aPriceListsCategoriesCode) {
		priceListsCategoriesCode = aPriceListsCategoriesCode;
	}

	public BigDecimal getPriceTurnkey() {
		return priceTurnkey;
	}

	/**
	 * Sets price turnkey.
	 *
	 * @param aPriceTurnkey the a price turnkey
	 */
	public void setPriceTurnkey(BigDecimal aPriceTurnkey) {
		priceTurnkey = aPriceTurnkey;
	}

	public String getSerieCode() {
		return serieCode;
	}

	/**
	 * Sets serie code.
	 *
	 * @param aSerieCode the a serie code
	 */
	public void setSerieCode(String aSerieCode) {
		serieCode = aSerieCode;
	}

	public String getSpecialSerieCode() {
		return specialSerieCode;
	}

	/**
	 * Sets special serie code.
	 *
	 * @param aSpecialSerieCode the a special serie code
	 */
	public void setSpecialSerieCode(String aSpecialSerieCode) {
		specialSerieCode = aSpecialSerieCode;
	}

	public String getVersionCode() {
		return versionCode;
	}

	/**
	 * Sets version code.
	 *
	 * @param aVersionCode the a version code
	 */
	public void setVersionCode(String aVersionCode) {
		versionCode = aVersionCode;
	}
}
