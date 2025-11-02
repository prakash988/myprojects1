package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugPramienAntragCheckTO}
 * </p>
 * <p>
 * Description: KulanzBezugPramienAntragCheck
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 05-10-2023 12:38
 */
public interface BCiAnfrageBezugPramienAntragCheckTO extends BCiOutputDataObject, BCiInputDataObject {

	/**
	 * @return  identifier for haendler
	 */
	Long getIdHandler();

	/**
	 * Gets fgn.
	 *
	 * @return the fgn
	 */
	String getFgn();

}
