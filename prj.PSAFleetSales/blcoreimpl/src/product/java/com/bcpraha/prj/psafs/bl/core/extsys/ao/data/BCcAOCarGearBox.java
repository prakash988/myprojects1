package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarGearBox}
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
public class BCcAOCarGearBox implements BCiAOCarGearBox {

	private String carLineCode;
	private String carGearBoxCode;
	private String carGearBoxName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcAOCarGearBox}
	 */
	public BCcAOCarGearBox() {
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
	public String getIdentifier() {
		return getCarGearBoxCode();
	}

	@Override
	public String getCarGearBoxName() {
		return carGearBoxName;
	}

	/**
	 * Sets the carGearBoxName
	 *
	 * @param aCarGearBoxName the carGearBoxName
	 */
	public void setCarGearBoxName(String aCarGearBoxName) {
		carGearBoxName = aCarGearBoxName;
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

}
