package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiDataModificationContext}
 * </p>
 * <p>
 * Description: Modification context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2022 11:09
 */
public interface BCiDataModificationContext {

	/**
	 * @return the modificationUser
	 */
	BCcDataId getModificationUserId();

	/**
	 * @return the currentDate
	 */
	Date getModificationDate();

}
