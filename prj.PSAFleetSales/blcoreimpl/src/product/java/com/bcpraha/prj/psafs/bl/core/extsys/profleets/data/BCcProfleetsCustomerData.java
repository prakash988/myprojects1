package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsCustomerData}
 * </p>
 * <p>
 * Description: Profleets customer data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 16.05.2018 11:53
 */
public class BCcProfleetsCustomerData implements BCiProfleetsCustomerData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private BCcDataId customerId;
	private String customerName;
	private String nationalId;
	private BCnCustomerAccountType accountType;
	private BCcDataId parentAccountId;
	private BCcDataId userId;
	private String filler;

	@Override
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * Sets countryCode
	 *
	 * @param aCountryCode countryCode
	 */
	public void setCountryCode(String aCountryCode) {
		countryCode = aCountryCode;
	}

	@Override
	public String getBrandCode() {
		return brandCode;
	}

	/**
	 * Sets brandCode
	 *
	 * @param aBrandCode brandCode
	 */
	public void setBrandCode(String aBrandCode) {
		brandCode = aBrandCode;
	}

	@Override
	public String getMovementCode() {
		return movementCode;
	}

	/**
	 * Sets movementCode
	 *
	 * @param aMovementCode movementCode
	 */
	public void setMovementCode(String aMovementCode) {
		movementCode = aMovementCode;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Sets customerId
	 *
	 * @param aCustomerId customerId
	 */
	public void setCustomerId(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * Sets customerName
	 *
	 * @param aCustomerName customerName
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	@Override
	public String getNationalId() {
		return nationalId;
	}

	/**
	 * Sets nationalId
	 *
	 * @param aNationalId nationalId
	 */
	public void setNationalId(String aNationalId) {
		nationalId = aNationalId;
	}

	@Override
	public BCnCustomerAccountType getAccountType() {
		return accountType;
	}

	/**
	 * Sets accountType
	 *
	 * @param aAccountType accountType
	 */
	public void setAccountType(BCnCustomerAccountType aAccountType) {
		accountType = aAccountType;
	}

	@Override
	public BCcDataId getParentAccountId() {
		return parentAccountId;
	}

	/**
	 * Sets parentAccountId
	 *
	 * @param aParentAccountId parentAccountId
	 */
	public void setParentAccountId(BCcDataId aParentAccountId) {
		parentAccountId = aParentAccountId;
	}

	@Override
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * Sets userId
	 *
	 * @param aUserId userId
	 */
	public void setUserId(BCcDataId aUserId) {
		userId = aUserId;
	}

	@Override
	public String getFiller() {
		return filler;
	}

	/**
	 * Sets filler
	 *
	 * @param aFiller filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}
}
