package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcGeosCarCustomerSegment}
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
public class BCcGeosCarCustomerSegment extends BCcCommonGeosData implements BCiGeosCarCustomerSegment {

	private String carLineCode;
	private String carCustomerSegmentCode;
	private String carCustomerSegmentName;
	private BCnCarModelAttributeState state;
	private String productBrandCode;
	private String distributionBrandCode;

	/**
	 * Constructs {@link BCcGeosCarCustomerSegment}
	 */
	public BCcGeosCarCustomerSegment() {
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
	public String getIdentifier() {
		return getCarCustomerSegmentCode();
	}

	@Override
	public String getCarCustomerSegmentName() {
		return carCustomerSegmentName;
	}

	/**
	 * Sets the carCustomerSegmentName
	 *
	 * @param aCarCustomerSegmentName the carCustomerSegmentName
	 */
	public void setCarCustomerSegmentName(String aCarCustomerSegmentName) {
		carCustomerSegmentName = aCarCustomerSegmentName;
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
