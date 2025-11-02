package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCcProtocolTestParameter}
 * </p>
 * <p>
 * Description: protocol test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:29 AM
 */
public class BCcProtocolTestParameter implements BCiProtocolTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final String bulkScheduleExternalSystemProtocolDataExportFileName;
	private final BCcDataId newCustomerId;
	private final BCcDataId newProtocolOwnerAreaId;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final BCcDataId newProtocolTypeId;
	private final List<BCcDataId> newPromoCodeList;
	private final BCnProtocolState newProtocolState;
	private final BCnProtocolResponsibleUserGroup newResponsibleUserGroup;
	private final List<BCcDataId> protocolDealerIdList;
	private final List<BCcDataId> protocolLeaserIdList;
	private final BCcFilterBinaryCondition<?> protocolFilterCondition;
	private final Integer expectedProtocolCount;
	private final BCiProtocolExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolTestParameter}
	 *
	 * @param aMarketId Identifier of market
	 * @param aMandantId Identifier of mandant
	 * @param aCustomerId Identifier of customer
	 * @param aProtocolId Identifier of protocol
	 * @param aBulkScheduleExternalSystemProtocolDataExportFileName file name
	 * @param aNewCustomerId Identifier of customer for new protocol
	 * @param aNewProtocolOwnerAreaId "protocol owner area" for new protocol
	 * @param aNewValidSince "valid since" for new protocol
	 * @param aNewValidUntil "valid until" for new protocol
	 * @param aNewProtocolTypeId "protocol type" for new protocol
	 * @param aNewPromoCodeList "promo code list" for new protocol
	 * @param aNewProtocolState "protocol state" for new protocol
	 * @param aNewResponsibleUserGroup "responsible user group" for new protocol
	 * @param aProtocolDealerIdList the list of the protocol dealers
	 * @param aProtocolLeaserIdList the list of the protocol leasers
	 * @param aProtocolFilterCondition protocol filter condition
	 * @param aExpectedProtocolCount expected number of protocols
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			String aBulkScheduleExternalSystemProtocolDataExportFileName,
			BCcDataId aNewCustomerId,
			BCcDataId aNewProtocolOwnerAreaId,
			Date aNewValidSince,
			Date aNewValidUntil,
			BCcDataId aNewProtocolTypeId,
			List<BCcDataId> aNewPromoCodeList,
			BCnProtocolState aNewProtocolState,
			BCnProtocolResponsibleUserGroup aNewResponsibleUserGroup,
			List<BCcDataId> aProtocolDealerIdList,
			List<BCcDataId> aProtocolLeaserIdList,
			BCcFilterBinaryCondition<?> aProtocolFilterCondition,
			Integer aExpectedProtocolCount,
			BCiProtocolExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		mandantId = aMandantId;
		customerId = aCustomerId;
		protocolId = aProtocolId;
		bulkScheduleExternalSystemProtocolDataExportFileName = aBulkScheduleExternalSystemProtocolDataExportFileName;
		newCustomerId = aNewCustomerId;
		newProtocolOwnerAreaId = aNewProtocolOwnerAreaId;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		newProtocolTypeId = aNewProtocolTypeId;
		newPromoCodeList = aNewPromoCodeList;
		newProtocolState = aNewProtocolState;
		newResponsibleUserGroup = aNewResponsibleUserGroup;
		protocolDealerIdList = aProtocolDealerIdList;
		protocolLeaserIdList = aProtocolLeaserIdList;
		protocolFilterCondition = aProtocolFilterCondition;
		expectedProtocolCount = aExpectedProtocolCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public String getBulkScheduleExternalSystemProtocolDataExportFileName() {
		return bulkScheduleExternalSystemProtocolDataExportFileName;
	}

	@Override
	public BCcDataId getNewCustomerId() {
		return newCustomerId;
	}

	@Override
	public BCcDataId getNewProtocolOwnerAreaId() {
		return newProtocolOwnerAreaId;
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
	public BCcDataId getNewProtocolTypeId() {
		return newProtocolTypeId;
	}

	@Override
	public List<BCcDataId> getNewPromoCodeList() {
		return newPromoCodeList;
	}

	@Override
	public BCnProtocolState getNewProtocolState() {
		return newProtocolState;
	}

	@Override
	public BCnProtocolResponsibleUserGroup getNewResponsibleUserGroup() {
		return newResponsibleUserGroup;
	}

	@Override
	public List<BCcDataId> getProtocolDealerIdList() {
		return protocolDealerIdList;
	}

	@Override
	public List<BCcDataId> getProtocolLeaserIdList() {
		return protocolLeaserIdList;
	}

	@Override
	public BCiAbstractFilterNode getProtocolFilterCondition() {
		return protocolFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolCount() {
		return expectedProtocolCount;
	}

	@Override
	public BCiProtocolExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
