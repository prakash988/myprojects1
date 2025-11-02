package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsContractTypeData}
 * </p>
 * <p>
 * Description: Profleets contract type data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 11:48
 */
public class BCcProfleetsContractTypeData implements BCiProfleetsContractTypeData {

	private String countryCode;
	private String brandCode;
	private String movementCode;
	private BCcDataId contractTypeId;
	private String codeContractTypeId;
	private String contractTypeName;
	private Boolean contractTypeStatus;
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
	public BCcDataId getContractTypeId() {
		return contractTypeId;
	}

	/**
	 * Sets ContractTypeId
	 *
	 * @param aContractTypeId ContractTypeId
	 */
	public void setContractTypeId(BCcDataId aContractTypeId) {
		contractTypeId = aContractTypeId;
	}

	@Override
	public String getCodeContractTypeId() {
		return codeContractTypeId;
	}

	/**
	 * Sets codeContractTypeId
	 *
	 * @param aCodeContractTypeId codeContractTypeId
	 */
	public void setCodeContractTypeId(String aCodeContractTypeId) {
		codeContractTypeId = aCodeContractTypeId;
	}

	@Override
	public String getContractTypeName() {
		return contractTypeName;
	}

	/**
	 * Sets contractTypeName
	 *
	 * @param aContractTypeName contractTypeName
	 */
	public void setContractTypeName(String aContractTypeName) {
		contractTypeName = aContractTypeName;
	}

	@Override
	public Boolean getContractTypeStatus() {
		return contractTypeStatus;
	}

	/**
	 * Sets contractTypeStatus
	 *
	 * @param aContractTypeStatus contractTypeStatus
	 */
	public void setContractTypeStatus(Boolean aContractTypeStatus) {
		contractTypeStatus = aContractTypeStatus;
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
