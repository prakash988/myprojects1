package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonCommentItemOTO;

/**
 * <p>
 * Title: {@link BCiAnfrageCommentItemOTO}
 * </p>
 * <p>
 * Description: Anfrage Comment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:06
 */
@PlTO
public interface BCiAnfrageCommentItemOTO extends BCiOutputDataObject, BCiCommonCommentItemOTO {

	/**
	 * @return comment's source
	 */
	@DisableValidation
	boolean getIstGesperrt();
}
