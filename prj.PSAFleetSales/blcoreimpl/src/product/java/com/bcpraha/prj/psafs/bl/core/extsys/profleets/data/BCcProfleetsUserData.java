package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsUserData}
 * </p>
 * <p>
 * Description: Profleets user data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 15:07
 */
public class BCcProfleetsUserData implements BCiProfleetsUserData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private BCcDataId userId;
	private String lastName;
	private String firstName;
	private String rpiUserIdentifier;
	private BCcDataId managerUserId;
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
	public String getLastName() {
		return lastName;
	}

	/**
	 * Sets lastName
	 *
	 * @param aLastName lastName
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	@Override
	public String getFirstName() {
		return firstName;
	}

	/**
	 * Sets firstName
	 *
	 * @param aFirstName firstName
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	@Override
	public String getRpiUserIdentifier() {
		return rpiUserIdentifier;
	}

	/**
	 * Sets rpiUserIdentifier
	 *
	 * @param aRpiUserIdentifier rpiUserIdentifier
	 */
	public void setRpiUserIdentifier(String aRpiUserIdentifier) {
		rpiUserIdentifier = aRpiUserIdentifier;
	}

	@Override
	public BCcDataId getManagerUserId() {
		return managerUserId;
	}

	/**
	 * Sets managerUserId
	 *
	 * @param aManagerUserId managerUserId
	 */
	public void setManagerUserId(BCcDataId aManagerUserId) {
		managerUserId = aManagerUserId;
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
