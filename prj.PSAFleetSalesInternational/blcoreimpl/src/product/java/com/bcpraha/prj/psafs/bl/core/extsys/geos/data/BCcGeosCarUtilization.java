package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;


/**
 * <p>
 * Title: {@link BCcGeosCarUtilization}
 * </p>
 * <p>
 * Description: Geos car utilization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:41
 */
public class BCcGeosCarUtilization extends BCcCommonGeosData implements BCiGeosCarUtilization {

	private String carUtilizationCode;
	private String carUtilizationName;
	private Integer sortOrder;
	private String productBrandCode;
	private String distributionBrandCode;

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
	public String getIdentifier() {
		return getCarUtilizationCode();
	}

	@Override
	public String getCarUtilizationName() {
		return carUtilizationName;
	}

	/**
	 * Sets carUtilizationName
	 *
	 * @param aCarUtilizationName carUtilizationName
	 */
	public void setCarUtilizationName(String aCarUtilizationName) {
		carUtilizationName = aCarUtilizationName;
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
}
