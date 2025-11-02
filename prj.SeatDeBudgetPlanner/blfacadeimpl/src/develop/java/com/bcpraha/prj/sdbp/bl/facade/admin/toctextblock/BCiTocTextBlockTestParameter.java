package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiTocTextBlockTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 11:31
 */
public interface BCiTocTextBlockTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets toc text block id
	 *
	 * @return toc text block id
	 */
	BCcDataId getTocTextBlockId();

	/**
	 * Gets toc category id
	 *
	 * @return toc category id
	 */
	BCcDataId getTocCategoryId();

	/**
	 * Gets expected toc text block count
	 *
	 * @return expected toc text block count
	 */
	Integer getExpectedTocTextBlockCount();

	/**
	 * Gets expected toc category count
	 *
	 * @return expected toc category count
	 */
	Integer getExpectedTocCategoryCount();
}
