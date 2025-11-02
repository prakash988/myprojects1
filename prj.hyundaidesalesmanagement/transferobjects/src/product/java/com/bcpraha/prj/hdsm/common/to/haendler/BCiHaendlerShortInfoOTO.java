package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerShortInfoOTO}
 * </p>
 * <p>
 * Description: Haendler Search output data object.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 1:27 PM
 */
@PlTO
public interface BCiHaendlerShortInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets id of haendler
	 *
	 * @return id of haendler
	 */
	Long getIdHaendler();

	/**
	 * Gets number of haendler
	 *
	 * @return number of haendler
	 */
	String getHaendlerNummer();

	/**
	 * Gets haendler name
	 *
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * Gets ort
	 *
	 * @return ort
	 */
	String getOrt();
}
