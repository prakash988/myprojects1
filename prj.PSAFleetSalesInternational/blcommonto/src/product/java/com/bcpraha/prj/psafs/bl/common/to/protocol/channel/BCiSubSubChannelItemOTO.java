package com.bcpraha.prj.psafs.bl.common.to.protocol.channel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSubSubChannelItemOTO}
 * </p>
 * <p>
 * Description: sub sub channel item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 14:11
 */
@BlTO
@PlTO(idProperty = "subSubChannelId")
public interface BCiSubSubChannelItemOTO extends BCiOutputDataObject {

	/**
	 * @return sub sub channel id
	 */
	BCcDataId getSubSubChannelId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return sub sub channel code
	 */
	String getSubSubChannelCode();

	/**
	 * @return sub sub channel name
	 */
	String getSubSubChannelName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return state
	 */
	boolean isActive();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}
