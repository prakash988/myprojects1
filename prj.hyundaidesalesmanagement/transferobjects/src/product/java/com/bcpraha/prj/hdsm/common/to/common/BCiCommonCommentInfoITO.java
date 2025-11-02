package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonCommentInfoITO}
 * </p>
 * <p>
 * Description:  Input object for Bemerkung (comment). It is used for insert/update functions. It
 *  adds the properties for recipient of the comment in comparison with
 *  {@link BCiCommonSimpleCommentInfoITO}.
 *  </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 10:31
 */
@PlTO
public interface BCiCommonCommentInfoITO
		extends BCiInputDataObject, BCiCommonSimpleCommentInfoITO, BCiCommonCommentInfoTO<BCiCommonEmpfaengerItemITO> {
}
