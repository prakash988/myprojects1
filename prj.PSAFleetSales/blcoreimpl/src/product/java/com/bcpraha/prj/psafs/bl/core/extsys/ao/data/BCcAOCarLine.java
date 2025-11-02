package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarLine}
 * </p>
 * <p>
 * Description: AO car line
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:27
 */
public class BCcAOCarLine implements BCiAOCarLine {

	private String carLineCode;
	private String carLineName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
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
	public String getIdentifier() {
		return getCarLineCode();
	}

	/**
	 * Gets carLineName
	 *
	 * @return value of carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * Sets carLineName
	 *
	 * @param aCarLineName carLineName
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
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
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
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

}
