package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionTestParameter}
 * </p>
 * <p>
 * Description: Protocol accounting definition test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 11:25
 */
public class BCcProtocolAccountingDefinitionTestParameter implements BCiProtocolAccountingDefinitionTestParameter {

	private final BCcDataId protocolAccountingDefinitionId;
	private final BCcDataId promoCodeId;
	private final BCcDataId subSubChannelId;
	private final Integer expectedProtocolAccountingDefinitionCount;
	private final String importProtocolAccountingDefinitionDataFileName;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final Date modifiedValidSince;
	private final Date modifiedValidUntil;
	private final BCiProtocolAccountingDefinitionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolAccountingDefinitionTestParameter}
	 *
	 * @param aProtocolAccountingDefinitionId identifier of the protocol accounting definition
	 * @param aPromoCodeId identifier of the promo code
	 * @param aSubSubChannelId identifier of the sub sub channel
	 * @param aExpectedProtocolAccountingDefinitionCount expected protocol accounting definition count
	 * @param aImportProtocolAccountingDefinitionDataFileName import protocol accounting definition data file name
	 * @param aNewValidSince new valid since
	 * @param aNewValidUntil new valid until
	 * @param aModifiedValidSince modified valid since
	 * @param aModifiedValidUntil modified valid until
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolAccountingDefinitionTestParameter(
			BCcDataId aProtocolAccountingDefinitionId,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			Integer aExpectedProtocolAccountingDefinitionCount,
			String aImportProtocolAccountingDefinitionDataFileName,
			Date aNewValidSince,
			Date aNewValidUntil,
			Date aModifiedValidSince,
			Date aModifiedValidUntil,
			BCiProtocolAccountingDefinitionExpectedExceptions aExpectedExceptions) {
		protocolAccountingDefinitionId = aProtocolAccountingDefinitionId;
		promoCodeId = aPromoCodeId;
		subSubChannelId = aSubSubChannelId;
		expectedProtocolAccountingDefinitionCount = aExpectedProtocolAccountingDefinitionCount;
		importProtocolAccountingDefinitionDataFileName = aImportProtocolAccountingDefinitionDataFileName;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		modifiedValidSince = aModifiedValidSince;
		modifiedValidUntil = aModifiedValidUntil;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolAccountingDefinitionId() {
		return protocolAccountingDefinitionId;
	}

	@Override
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	@Override
	public BCcDataId getSubSubChannelId() {
		return subSubChannelId;
	}

	@Override
	public Date getNewValidSince() {
		return newValidSince;
	}

	@Override
	public Date getNewValidUntil() {
		return newValidUntil;
	}

	@Override
	public Date getModifiedValidSince() {
		return modifiedValidSince;
	}

	@Override
	public Date getModifiedValidUntil() {
		return modifiedValidUntil;
	}

	/**
	 * @return the expectedProtocolAccountingDefinitionCount
	 */
	@Override
	public Integer getExpectedProtocolAccountingDefinitionCount() {
		return expectedProtocolAccountingDefinitionCount;
	}

	/**
	 * @return the importProtocolAccountingDefinitionDataFileName
	 */
	@Override
	public String getImportProtocolAccountingDefinitionDataFileName() {
		return importProtocolAccountingDefinitionDataFileName;
	}

	@Override
	public BCiProtocolAccountingDefinitionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
