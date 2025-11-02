package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsContractData}
 * </p>
 * <p>
 * Description: Profleets contract data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 11:53
 */
public class BCcProfleetsContractData implements BCiProfleetsContractData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private BCcDataId contractId;
	private BCcDataId customerId;
	private BCcDataId contractTypeId;
	private Date validStartDate;
	private Date validEndDate;
	private BCcDataId userId;
	private String filler;

	/**
	 * Gets countryCode
	 *
	 * @return value of countryCode
	 */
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

	/**
	 * Gets brandCode
	 *
	 * @return value of brandCode
	 */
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

	/**
	 * Gets movementCode
	 *
	 * @return value of movementCode
	 */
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

	/**
	 * Gets contractId
	 *
	 * @return value of contractId
	 */
	@Override
	public BCcDataId getContractId() {
		return contractId;
	}

	/**
	 * Sets contractId
	 *
	 * @param aContractId contractId
	 */
	public void setContractId(BCcDataId aContractId) {
		contractId = aContractId;
	}

	/**
	 * Gets customerId
	 *
	 * @return value of customerId
	 */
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

	/**
	 * Gets contractTypeId
	 *
	 * @return value of contractTypeId
	 */
	@Override
	public BCcDataId getContractTypeId() {
		return contractTypeId;
	}

	/**
	 * Sets contractTypeId
	 *
	 * @param aContractTypeId contractTypeId
	 */
	public void setContractTypeId(BCcDataId aContractTypeId) {
		contractTypeId = aContractTypeId;
	}

	/**
	 * Gets validStartDate
	 *
	 * @return value of validStartDate
	 */
	@Override
	public Date getValidStartDate() {
		return validStartDate;
	}

	/**
	 * Sets validStartDate
	 *
	 * @param aValidStartDate validStartDate
	 */
	public void setValidStartDate(Date aValidStartDate) {
		validStartDate = aValidStartDate;
	}

	/**
	 * Gets validEndDate
	 *
	 * @return value of validEndDate
	 */
	@Override
	public Date getValidEndDate() {
		return validEndDate;
	}

	/**
	 * Sets validEndDate
	 *
	 * @param aValidEndDate validEndDate
	 */
	public void setValidEndDate(Date aValidEndDate) {
		validEndDate = aValidEndDate;
	}

	/**
	 * Gets userId
	 *
	 * @return value of userId
	 */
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

	/**
	 * Gets filler
	 *
	 * @return value of filler
	 */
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
