package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;

/**
 * <p>
 * Title: {@link BCiCommonCommentItemOTO}
 * </p>
 * <p>
 * Description: Holds data row of the comment grid. It adds the recipient properties to the
 *  * {@link BCiCommonSimpleCommentItemOTO}.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:07
 */
@BlTO
@PlTO
public interface BCiCommonCommentItemOTO extends BCiOutputDataObject, BCiCommonSimpleCommentItemOTO, BCiCommonCommentInfoTO<BCiCommonEmpfaengerItemOTO> {

	/**
	 * @return the flag whether the comment was already read by all user groups, <code>null</code> if
	 * 		the comment should not be read by any user group at all
	 */
	Boolean getIstGelesenAlle();

	/**
	 * @return right for modification of the Empfaenger-Liste for the given comment and the current
	 * 		user
	 */
	BCiRechtItemOTO getEmpfaengerModificationRight();

	@Nullable(value = true)
	Long getIdParent();
}
