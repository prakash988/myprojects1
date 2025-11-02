package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcGeosCarModelVersionOption}
 * </p>
 * <p>
 * Description: geos car model version option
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
public class BCcGeosCarModelVersionOption extends BCcCommonGeosData implements BCiGeosCarModelVersionOption {

	private String lcdvCode;
	private String carModelOptionCode;
	private BCiDataFiller filler;
	private BCnCarModelOptionType carModelOptionType;
	private String carLineCode;
	private String typeInfo;
	private Boolean rule;
	private String carModelOptionName;
	private Boolean significant;
	private Boolean cartOptionOblig;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;
	private Boolean grandeVente;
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
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets car line code
	 *
	 * @param aCarLineCode value of car line code
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	@Override
	public String getTypeInfo() {
		return typeInfo;
	}

	/**
	 * Sets type info
	 *
	 * @param aTypeInfo value of type info
	 */
	public void setTypeInfo(String aTypeInfo) {
		typeInfo = aTypeInfo;
	}

	@Override
	public Boolean getRule() {
		return rule;
	}

	/**
	 * Sets rule flag
	 *
	 * @param aRule value of rule flag
	 */
	public void setRule(Boolean aRule) {
		rule = aRule;
	}

	@Override
	public String getCarModelOptionName() {
		return carModelOptionName;
	}

	/**
	 * Sets car option name
	 *
	 * @param aCarModelOptionName value of car option name
	 */
	public void setCarModelOptionName(String aCarModelOptionName) {
		carModelOptionName = aCarModelOptionName;
	}

	@Override
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * Sets significant flag
	 *
	 * @param aSignificant value of significant flag
	 */
	public void setSignificant(Boolean aSignificant) {
		significant = aSignificant;
	}

	@Override
	public Boolean getCartOptionOblig() {
		return cartOptionOblig;
	}

	/**
	 * Sets car option oblig flag
	 *
	 * @param aCartOptionOblig value of car option oblig flag
	 */
	public void setCartOptionOblig(Boolean aCartOptionOblig) {
		cartOptionOblig = aCartOptionOblig;
	}

	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state flag
	 *
	 * @param aState value of state flag
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order
	 *
	 * @param aSortOrder value of sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	@Override
	public Boolean getGrandeVente() {
		return grandeVente;
	}

	/**
	 * Sets grande vente flag
	 *
	 * @param aGrandeVente value of grande vente flag
	 */
	public void setGrandeVente(Boolean aGrandeVente) {
		grandeVente = aGrandeVente;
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
