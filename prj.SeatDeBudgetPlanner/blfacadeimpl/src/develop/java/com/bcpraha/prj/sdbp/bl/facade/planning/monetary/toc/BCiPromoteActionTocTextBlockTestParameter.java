package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocTextBlockTestParameter}
 * </p>
 * <p>
 * Description: Promote action TOC text block test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 11:29
 */
public interface BCiPromoteActionTocTextBlockTestParameter {

	/**
	 * @return promote action version Id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * Gets toc text block id
	 *
	 * @return toc text block id
	 */
	BCcDataId getTocTextBlockId();

	/**
	 * Gets promote action toc text block id
	 *
	 * @return promote action toc text block id
	 */
	BCcDataId getPromoteActionTocTextBlockId();

	/**
	 * @return expected exceptions
	 */
	BCiPromoteActionTocTextBlockExpectedExceptions getExpectedExceptions();

}
