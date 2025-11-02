package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

/**
 * <p>
 * Title: {@link BCcIfdbFleetCode}
 * </p>
 * <p>
 * Description: Fleet code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 15:58
 */
public class BCcIfdbFleetCode implements BCiIfdbFleetCode {

	private String customerCode;
	private String fleetCodeTypeCode;
	private String fleetCode;
	private String activeCode;

	/**
	 * @return the customerCode
	 */
	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customerCode
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	/**
	 * @return the fleetCodeTypeCode
	 */
	@Override
	public String getFleetCodeTypeCode() {
		return fleetCodeTypeCode;
	}

	/**
	 * @param aFleetCodeTypeCode the fleetCodeTypeCode
	 */
	public void setFleetCodeTypeCode(String aFleetCodeTypeCode) {
		fleetCodeTypeCode = aFleetCodeTypeCode;
	}

	/**
	 * @return the fleetCode
	 */
	@Override
	public String getFleetCode() {
		return fleetCode;
	}

	/**
	 * @param aFleetCode the fleetCode
	 */
	public void setFleetCode(String aFleetCode) {
		fleetCode = aFleetCode;
	}

	/**
	 * @return the activeCode
	 */
	@Override
	public String getActiveCode() {
		return activeCode;
	}

	/**
	 * @param aActiveCode the activeCode
	 */
	public void setActiveCode(String aActiveCode) {
		activeCode = aActiveCode;
	}
}
