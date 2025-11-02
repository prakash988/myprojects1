package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;

/**
 * <p>
 * Title: {@link BCiTocTextBlockPromoteActionItemOTO}
 * </p>
 * <p>
 * Description: TOC text block promote action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 12:31
 */
@PlTO(idProperty = "tocTextBlockPromoteActionId")
@BlTO
public interface BCiTocTextBlockPromoteActionItemOTO extends BCiOutputDataObject {

	/**
	 * @return the toc text block promote action id
	 */
	BCcDataId getTocTextBlockPromoteActionId();

	/**
	 * @return the unique code of the promote action
	 */
	String getPromoteActionCode();

	/**
	 * @return the name of the promote action
	 */
	String getPromoteActionName();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the promote action version state
	 */
	BCnPromoteActionVersionState getPromoteActionVersionState();

	/**
	 * @return the versionNumber
	 */
	Integer getVersionNumber();

}
