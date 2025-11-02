package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsRequestPremiumData}
 * </p>
 * <p>
 * Description: Profleets request premium
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 15:20
 */
public class BCcProfleetsRequestPremiumData implements BCiProfleetsRequestPremiumData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private String commandNumber;
	private String nationalIdentifier;
	private String code;
	private BigDecimal declaredDiscount;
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
	public String getCommandNumber() {
		return commandNumber;
	}

	/**
	 * Sets commandNumber
	 *
	 * @param aCommandNumber commandNumber
	 */
	public void setCommandNumber(String aCommandNumber) {
		commandNumber = aCommandNumber;
	}

	@Override
	public String getNationalIdentifier() {
		return nationalIdentifier;
	}

	/**
	 * Sets nationalId
	 *
	 * @param aNationalIdentifier nationalId
	 */
	public void setNationalIdentifier(String aNationalIdentifier) {
		nationalIdentifier = aNationalIdentifier;
	}

	@Override
	public String getCode() {
		return code;
	}

	/**
	 * Sets code
	 *
	 * @param aCode code
	 */
	public void setCode(String aCode) {
		code = aCode;
	}

	@Override
	public BigDecimal getDeclaredDiscount() {
		return declaredDiscount;
	}

	/**
	 * Sets declaredDiscount
	 *
	 * @param aDeclaredDiscount declaredDiscount
	 */
	public void setDeclaredDiscount(BigDecimal aDeclaredDiscount) {
		declaredDiscount = aDeclaredDiscount;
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
