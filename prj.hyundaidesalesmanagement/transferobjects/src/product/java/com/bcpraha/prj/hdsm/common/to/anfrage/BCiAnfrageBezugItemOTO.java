package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageBezugType;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugItemOTO}
 * </p>
 * <p>
 * Description: AnfrageBezugItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 14:07
 */
@PlTO(idProperty = "idAnfrageBezug")
public interface BCiAnfrageBezugItemOTO extends BCiOutputDataObject, BCiAnfrageBezugItemTO {

	/**
	 * Gets bezug type.
	 *
	 * @return the bezug type
	 */
	BCnAnfrageBezugType getBezugType();

	/**
	 * Gets bezug detail.
	 *
	 * @return the bezug detail
	 */
	String getBezugDetail();

}
