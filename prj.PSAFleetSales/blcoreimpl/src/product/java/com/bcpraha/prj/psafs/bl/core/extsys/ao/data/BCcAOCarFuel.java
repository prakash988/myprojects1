package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarFuel}
 * </p>
 * <p>
 * Description: AO car fuel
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
public class BCcAOCarFuel implements BCiAOCarFuel {

	private String carFuelCode;
	private String carFuelName;
	private BCnCarModelAttributeState state;
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcAOCarFuel}
	 */
	public BCcAOCarFuel() {
		super();
	}

	@Override
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Sets carFuelCode
	 *
	 * @param aCarFuelCode carFuelCode
	 */
	public void setCarFuelCode(String aCarFuelCode) {
		carFuelCode = aCarFuelCode;
	}

	@Override
	public String getIdentifier() {
		return getCarFuelCode();
	}

	@Override
	public String getCarFuelName() {
		return carFuelName;
	}

	/**
	 * Sets the carFuelName
	 *
	 * @param aCarFuelName the carFuelName
	 */
	public void setCarFuelName(String aCarFuelName) {
		carFuelName = aCarFuelName;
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
