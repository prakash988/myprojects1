package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionTestParameter}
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
 * @date 22.05.2023 10:16
 */
public interface BCiProtocolAccountingDefinitionTestParameter
		extends BCiExpectedExceptionsProvider<BCiProtocolAccountingDefinitionExpectedExceptions> {

	/**
	 * Gets protocol accounting definition id
	 *
	 * @return protocol accounting definition id
	 */
	BCcDataId getProtocolAccountingDefinitionId();

	/**
	 * Gets protocol accounting definition id
	 *
	 * @return protocol accounting definition id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * Gets protocol accounting definition id
	 *
	 * @return protocol accounting definition id
	 */
	BCcDataId getSubSubChannelId();

	/**
	 * @return valid since used in createProtocolAccountingDefinition
	 */
	Date getNewValidSince();

	/**
	 * @return valid until used in createProtocolAccountingDefinition
	 */
	Date getNewValidUntil();

	/**
	 * @return valid since used in modifyProtocolAccountingDefinition
	 */
	Date getModifiedValidSince();

	/**
	 * @return valid until used in modifyProtocolAccountingDefinition
	 */
	Date getModifiedValidUntil();

	/**
	 * Gets expected number of found protocol accounting definition items
	 *
	 * @return expected number of found protocol accounting definition items
	 */
	Integer getExpectedProtocolAccountingDefinitionCount();

	/**
	 * @return protocol accounting definition file name
	 */
	String getImportProtocolAccountingDefinitionDataFileName();
}
