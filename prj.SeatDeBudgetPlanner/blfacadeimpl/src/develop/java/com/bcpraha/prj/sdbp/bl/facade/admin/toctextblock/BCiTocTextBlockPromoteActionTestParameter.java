package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiTocTextBlockPromoteActionTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Promote Action Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.10.2023 10:39
 */
public interface BCiTocTextBlockPromoteActionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets toc text block id
	 *
	 * @return toc text block id
	 */
	BCcDataId getTocTextBlockId();

	/**
	 * Gets expected toc text block promote action count
	 *
	 * @return expected toc text block promote action count
	 */
	Integer getExpectedTocTextBlockPromoteActionCount();

}
