package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcGeosCarBody}
 * </p>
 * <p>
 * Description: Geos car body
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
public class BCcGeosCarBody extends BCcCommonGeosData implements BCiGeosCarBody {

	private String carLineCode;
	private String carBodyCode;
	private String carBodyName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;
	private String productBrandCode;
	private String distributionBrandCode;

	/**
	 * Constructs {@link BCcGeosCarBody}
	 */
	public BCcGeosCarBody() {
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
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * Sets carBodyCode
	 *
	 * @param aCarBodyCode carBodyCode
	 */
	public void setCarBodyCode(String aCarBodyCode) {
		carBodyCode = aCarBodyCode;
	}

	@Override
	public String getIdentifier() {
		return getCarBodyCode();
	}

	@Override
	public String getCarBodyName() {
		return carBodyName;
	}

	/**
	 * Sets carBodyName
	 *
	 * @param aCarBodyName the carBodyName
	 */
	public void setCarBodyName(String aCarBodyName) {
		carBodyName = aCarBodyName;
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
