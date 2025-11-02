package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarDesign}
 * </p>
 * <p>
 * Description: AO car design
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
public class BCcAOCarDesign implements BCiAOCarDesign {

	private String carLineCode;
	private String carDesignCode;
	private String carDesignName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcAOCarDesign}
	 */
	public BCcAOCarDesign() {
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
	public String getIdentifier() {
		return getCarDesignCode();
	}

	@Override
	public String getCarDesignName() {
		return carDesignName;
	}

	/**
	 * Sets the carDesignName
	 *
	 * @param aCarDesignName the carDesignName
	 */
	public void setCarDesignName(String aCarDesignName) {
		carDesignName = aCarDesignName;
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
