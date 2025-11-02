package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcGeosCarModelVersion}
 * </p>
 * <p>
 * Description: Geos Car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:29
 */
public class BCcGeosCarModelVersion extends BCcCommonGeosData implements BCiGeosCarModelVersion {

	private String lcdvCode;
	private String carLineCode;
	private String carBodyCode;
	private String carDesignCode;
	private String carEngineCode;
	private String carGearBoxCode;
	private String carCountryCode;
	private String carCustomerSegmentCode;
	private String carModelYearCode;
	private String carModelYearVersionCode;
	private String carModelYearName;
	private String carUtilizationCode;
	private String carFuelCode;
	private String carTaxCode;
	private String carModelVersionName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;
	private String mineType;
	private Boolean significant;
	private String productBrandCode;
	private String distributionBrandCode;
	private BCiDataFiller filler;

	@Override
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * Sets lcdvCode
	 *
	 * @param aLcdvCode lcdvCode
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	@Override
	public String getIdentifier() {
		return getLcdvCode();
	}

	@Override
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets carLineCode
	 *
	 * @param aCarLineCode carLineCode
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	@Override
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * @param aCarBodyCode car body code
	 */
	public void setCarBodyCode(String aCarBodyCode) {
		carBodyCode = aCarBodyCode;
	}

	@Override
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * Sets carDesignCode
	 *
	 * @param aCarDesignCode carDesignCode
	 */
	public void setCarDesignCode(String aCarDesignCode) {
		carDesignCode = aCarDesignCode;
	}

	@Override
	public String getCarEngineCode() {
		return carEngineCode;
	}

	/**
	 * Sets carEngineCode
	 *
	 * @param aCarEngineCode carEngineCode
	 */
	public void setCarEngineCode(String aCarEngineCode) {
		carEngineCode = aCarEngineCode;
	}

	@Override
	public String getCarGearBoxCode() {
		return carGearBoxCode;
	}

	/**
	 * Sets carGearBoxCode
	 *
	 * @param aCarGearBoxCode carGearBoxCode
	 */
	public void setCarGearBoxCode(String aCarGearBoxCode) {
		carGearBoxCode = aCarGearBoxCode;
	}

	@Override
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * Sets carCountryCode
	 *
	 * @param aCarCountryCode carCountryCode
	 */
	public void setCarCountryCode(String aCarCountryCode) {
		carCountryCode = aCarCountryCode;
	}

	@Override
	public String getCarCustomerSegmentCode() {
		return carCustomerSegmentCode;
	}

	/**
	 * Sets carCustomerSegmentCode
	 *
	 * @param aCarCustomerSegmentCode carCustomerSegmentCode
	 */
	public void setCarCustomerSegmentCode(String aCarCustomerSegmentCode) {
		carCustomerSegmentCode = aCarCustomerSegmentCode;
	}

	@Override
	public String getCarModelYearCode() {
		return carModelYearCode;
	}

	/**
	 * Sets carModelYearCode
	 *
	 * @param aCarModelYearCode carModelYearCode
	 */
	public void setCarModelYearCode(String aCarModelYearCode) {
		carModelYearCode = aCarModelYearCode;
	}

	@Override
	public String getCarModelYearVersionCode() {
		return carModelYearVersionCode;
	}

	/**
	 * Sets carModelYearVersionCode
	 *
	 * @param aCarModelYearVersionCode carModelYearVersionCode
	 */
	public void setCarModelYearVersionCode(String aCarModelYearVersionCode) {
		carModelYearVersionCode = aCarModelYearVersionCode;
	}

	@Override
	public String getCarModelYearName() {
		return carModelYearName;
	}

	/**
	 * Sets carModelYearName
	 *
	 * @param aCarModelYearName carModelYearName
	 */
	public void setCarModelYearName(String aCarModelYearName) {
		carModelYearName = aCarModelYearName;
	}

	@Override
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * Sets carUtilizationCode
	 *
	 * @param aCarUtilizationCode carUtilizationCode
	 */
	public void setCarUtilizationCode(String aCarUtilizationCode) {
		carUtilizationCode = aCarUtilizationCode;
	}

	@Override
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Sets carFuelCode
	 *
	 * @param aCarFuelCode carFuelCode
	 */
	public void setCarFuelCode(String aCarFuelCode) {
		carFuelCode = aCarFuelCode;
	}

	@Override
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * Sets carTaxCode
	 *
	 * @param aCarTaxCode carTaxCode
	 */
	public void setCarTaxCode(String aCarTaxCode) {
		carTaxCode = aCarTaxCode;
	}

	@Override
	public String getCarModelVersionName() {
		return carModelVersionName;
	}

	/**
	 * Sets carModelVersionName
	 *
	 * @param aCarModelVersionName carModelVersionName
	 */
	public void setCarModelVersionName(String aCarModelVersionName) {
		carModelVersionName = aCarModelVersionName;
	}

	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sortOrder
	 *
	 * @param aSortOrder sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	@Override
	public String getMineType() {
		return mineType;
	}

	/**
	 * @param aMineType the "mine" type
	 */
	public void setMineType(String aMineType) {
		mineType = aMineType;
	}

	/**
	 * Gets significant flag
	 *
	 * @return value of significant flag
	 */
	@Override
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * @param aSignificant the significant flag
	 */
	public void setSignificant(Boolean aSignificant) {
		significant = aSignificant;
	}

	/**
	 * @return the productBrandCode
	 */
	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * @param aProductBrandCode the productBrandCode
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	/**
	 * @return the distributionBrandCode
	 */
	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	/**
	 * @param aDistributionBrandCode the distributionBrandCode
	 */
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}

	/**
	 * @return the filler
	 */
	@Override
	public BCiDataFiller getFiller() {
		return filler;
	}

	/**
	 * @param aFiller the filler
	 */
	public void setFiller(BCiDataFiller aFiller) {
		filler = aFiller;
	}
}
