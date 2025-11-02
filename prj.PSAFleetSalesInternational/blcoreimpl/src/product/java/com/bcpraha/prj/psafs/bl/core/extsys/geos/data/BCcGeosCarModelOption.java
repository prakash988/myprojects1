package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcGeosCarModelOption}
 * </p>
 * <p>
 * Description: geos car model option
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
public class BCcGeosCarModelOption extends BCcCommonGeosData implements BCiGeosCarModelOption {

	private String carLineCode;
	private String carModelOptionCode;
	private BCiDataFiller filler;
	private String carModelOptionCategoryCode;
	private Integer sortOrder;
	private String carModelOptionName;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getIdentifier() {
		return getCarLineCode();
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
