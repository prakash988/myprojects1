package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarCustomerSegment}
 * </p>
 * <p>
 * Description: AO car body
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
public class BCcAOCarCustomerSegment implements BCiAOCarCustomerSegment {

	private String carLineCode;
	private String carCustomerSegmentCode;
	private String carCustomerSegmentName;
	private BCnCarModelAttributeState state;

	/**
	 * Constructs {@link BCcAOCarCustomerSegment}
	 */
	public BCcAOCarCustomerSegment() {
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

}
