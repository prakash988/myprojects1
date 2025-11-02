package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

/**
 * <p>
 * Title: {@link BCcAOCarUtilization}
 * </p>
 * <p>
 * Description: AO car utilization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:41
 */
public class BCcAOCarUtilization implements BCiAOCarUtilization {

	private String carUtilizationCode;
	private String carUtilizationName;
	private Integer sortOrder;

	@Override
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * Sets carUtilizationCode
	 *
	 * @param aCarUtilizationCode carUtilizationCode
	 */
	public void setCarUtilizationCode(String aCarUtilizationCode) {
		carUtilizationCode = aCarUtilizationCode;
	}

	@Override
	public String getIdentifier() {
		return getCarUtilizationCode();
	}

	@Override
	public String getCarUtilizationName() {
		return carUtilizationName;
	}

	/**
	 * Sets carUtilizationName
	 *
	 * @param aCarUtilizationName carUtilizationName
	 */
	public void setCarUtilizationName(String aCarUtilizationName) {
		carUtilizationName = aCarUtilizationName;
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
