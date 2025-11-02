package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcGeosCarEngine}
 * </p>
 * <p>
 * Description: Geos car engine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 15:50
 */
public class BCcGeosCarEngine extends BCcCommonGeosData implements BCiGeosCarEngine {

	private String carLineCode;
	private String carEngineCode;
	private String carEngineName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;
	private String productBrandCode;
	private String distributionBrandCode;

	/**
	 * Constructs {@link BCcGeosCarEngine}
	 */
	public BCcGeosCarEngine() {
		super();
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
	public String getIdentifier() {
		return getCarEngineCode();
	}

	@Override
	public String getCarEngineName() {
		return carEngineName;
	}

	/**
	 * Sets the carEngineName
	 *
	 * @param aCarEngineName the carEngineName
	 */
	public void setCarEngineName(String aCarEngineName) {
		carEngineName = aCarEngineName;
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
