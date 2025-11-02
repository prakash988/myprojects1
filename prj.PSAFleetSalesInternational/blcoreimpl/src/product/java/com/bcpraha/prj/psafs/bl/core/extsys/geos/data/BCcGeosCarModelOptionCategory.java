package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

/**
 * <p>
 * Title: {@link BCcGeosCarModelOptionCategory}
 * </p>
 * <p>
 * Description: geos car model option category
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
public class BCcGeosCarModelOptionCategory extends BCcCommonGeosData implements BCiGeosCarModelOptionCategory {

	private String carModelOptionCategoryCode;
	private Integer sortOrder;
	private String carModelOptionCategoryName;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getIdentifier() {
		return getCarModelOptionCategoryCode();
	}

	@Override
	public String getCarModelOptionCategoryCode() {
		return carModelOptionCategoryCode;
	}

	/**
	 * Sets car option category code
	 *
	 * @param aCarModelOptionCategoryCode value of car option category code
	 */
	public void setCarModelOptionCategoryCode(String aCarModelOptionCategoryCode) {
		carModelOptionCategoryCode = aCarModelOptionCategoryCode;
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
	public String getCarModelOptionCategoryName() {
		return carModelOptionCategoryName;
	}

	/**
	 * Sets car option category name
	 *
	 * @param aCarModelOptionCategoryName value of car option category name
	 */
	public void setCarModelOptionCategoryName(String aCarModelOptionCategoryName) {
		carModelOptionCategoryName = aCarModelOptionCategoryName;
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
