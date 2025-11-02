package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiSubSubChannelTestParameter}
 * </p>
 * <p>
 * Description: sub sub channel test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:12
 */
public interface BCiSubSubChannelTestParameter extends BCiExpectedExceptionsProvider<BCiSubSubChannelExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return sub sub channel id
	 */
	BCcDataId getSubSubChannelId();

	/**
	 * @return valid since used in createSubSubChannel
	 */
	Date getNewValidSince();

	/**
	 * @return valid until used in createSubSubChannel
	 */
	Date getNewValidUntil();

	/**
	 * @return valid since used in modifySubSubChannel
	 */
	Date getModifiedValidSince();

	/**
	 * @return valid until used in modifySubSubChannel
	 */
	Date getModifiedValidUntil();

	/**
	 * @return sub sub channel name
	 */
	String getSubSubChannelName();

	/**
	 * Gets the sub sub channel filtering condition
	 *
	 * @return the sub sub channel filtering condition
	 */
	BCcFilterBinaryCondition<?> getSubSubChannelFilterCondition();

	/**
	 * Gets expected number of found sub sub channels
	 *
	 * @return expected number of found sub sub channels
	 */
	Integer getExpectedSubSubChannelCount();
}
