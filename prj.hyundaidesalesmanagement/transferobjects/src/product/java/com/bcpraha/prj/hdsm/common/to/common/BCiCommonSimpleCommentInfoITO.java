package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonSimpleCommentInfoITO}
 * </p>
 * <p>
 * Description: Input object for Bemerkung (comment). It is used for insert/update functions.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappl
 * @date 05-07-2023 10:32
 */
@PlTO
public interface BCiCommonSimpleCommentInfoITO extends BCiCommonSimpleCommentInfoTO<BCiCommonLongAndStringITO>, BCiInputDataObject, BCiModificableItemTO {

	/**
	 * @return the unique identifier of the parent.)
	 */
	Long getIdParent();

	/**
	 * Gets change timestamp
	 *
	 * @return change timestamp
	 */
	@Nullable(value = true)
	Long getChangeTimestamp();

}