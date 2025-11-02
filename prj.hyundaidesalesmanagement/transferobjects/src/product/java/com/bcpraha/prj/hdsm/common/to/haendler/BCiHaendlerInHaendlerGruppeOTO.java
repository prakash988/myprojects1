package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerInHaendlerGruppeOTO}
 * </p>
 * <p>
 * Description: OTO object representing Haendler in Haendler gruppe
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/15/2019 7:28 AM
 */
@PlTO
public interface BCiHaendlerInHaendlerGruppeOTO extends BCiOutputDataObject {

	/**
	 * Gets haendler id
	 *
	 * @return haendler id
	 */
	Long getIdHaendler();

	/**
	 * Gets haendler name
	 *
	 * @return haendler name
	 */
	String getName();

	/**
	 * Gets haendler nummer
	 *
	 * @return haendler nummer
	 */
	String getNummer();
}
