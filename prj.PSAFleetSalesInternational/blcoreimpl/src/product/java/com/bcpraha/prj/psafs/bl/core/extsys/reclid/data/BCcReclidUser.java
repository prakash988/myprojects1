package com.bcpraha.prj.psafs.bl.core.extsys.reclid.data;

/**
 * <p>
 * Title: {@link BCcReclidUser}
 * </p>
 * <p>
 * Description: Reclid user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.10.2020 19:11
 */
public class BCcReclidUser implements BCiReclidUser {

	private String userCode;
	private String mandantCode;
	private String marketCode;
	private String lastName;
	private String firstName;
	private String userIdent;
	private String managerUserId;

	/**
	 * @return the userCode
	 */
	@Override
	public String getUserCode() {
		return userCode;
	}

	/**
	 * @param aUserCode the userCode
	 */
	public void setUserCode(String aUserCode) {
		userCode = aUserCode;
	}

	/**
	 * @return the mandantCode
	 */
	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @param aMandantCode the mandantCode
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

	/**
	 * @return the marketCode
	 */
	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * @param aMarketCode the marketCode
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}

	/**
	 * @return the lastName
	 */
	@Override
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	/**
	 * @return the firstName
	 */
	@Override
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return the userIdent
	 */
	@Override
	public String getUserIdent() {
		return userIdent;
	}

	/**
	 * @param aUserIdent the userIdent
	 */
	public void setUserIdent(String aUserIdent) {
		userIdent = aUserIdent;
	}

	/**
	 * @return the managerUserId
	 */
	@Override
	public String getManagerUserId() {
		return managerUserId;
	}

	/**
	 * @param aManagerUserId the managerUserId
	 */
	public void setManagerUserId(String aManagerUserId) {
		managerUserId = aManagerUserId;
	}
}
