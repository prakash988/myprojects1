package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolTestParameter}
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
 * @date 8/26/2020 9:12 AM
 */
public interface BCiProtocolTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return bulkScheduleExternalSystemProtocolDataExportFileName
	 */
	String getBulkScheduleExternalSystemProtocolDataExportFileName();

	/**
	 * @return customer id for new protocol
	 */
	BCcDataId getNewCustomerId();

	/**
	 * @return protocol owner id for new protocol
	 */
	BCcDataId getNewProtocolOwnerAreaId();

	/**
	 * @return the valid since for new protocol
	 */
	Date getNewValidSince();

	/**
	 * @return the valid until for new protocol
	 */
	Date getNewValidUntil();

	/**
	 * @return the protocol type for new protocol
	 */
	BCcDataId getNewProtocolTypeId();

	/**
	 * @return the protocol codes for new protocol
	 */
	List<BCcDataId> getNewPromoCodeList();

	/**
	 * @return the protocol state for new protocol
	 */
	BCnProtocolState getNewProtocolState();

	/**
	 * @return the responsible user group for new protocol
	 */
	BCnProtocolResponsibleUserGroup getNewResponsibleUserGroup();

	/**
	 * @return the list of protocol dealers
	 */
	List<BCcDataId> getProtocolDealerIdList();

	/**
	 * @return the list of protocol leasers
	 */
	List<BCcDataId> getProtocolLeaserIdList();

	/**
	 * Gets the protocol filtering condition
	 *
	 * @return the protocol filtering condition
	 */
	BCiAbstractFilterNode getProtocolFilterCondition();

	/**
	 * Gets expected number of found protocols
	 *
	 * @return expected number of found protocols
	 */
	Integer getExpectedProtocolCount();

}
