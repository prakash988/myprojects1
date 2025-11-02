package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiAbstractAnfrageInfoITO}
 * </p>
 * <p>
 * Description: Anfrage Info ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 11:17
 */
public interface BCiAbstractAnfrageInfoITO extends BCiInputDataObject {

	/**
	 * Comment
	 * @return
	 */
	BCiAnfrageCommentInfoITO getComment();
}
