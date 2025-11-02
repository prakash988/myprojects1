package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugItemTO}
 * </p>
 * <p>
 * Description: Items for the grid of Kulanz Bezuege
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 14:01
 */
@BlTO
@PlTO
public interface BCiAnfrageBezugItemTO extends BCiSmartDataObject {

	/**
	 * Gets id anfrage bezug.
	 *
	 * @return the id anfrage bezug
	 */
	Long getIdAnfrageBezug();

	/**
	 * Gets fgn.
	 *
	 * @return the fgn
	 */
	String getFgn();

	/**
	 * Gets jahr.
	 *
	 * @return the jahr
	 */
	Integer getJahr();

	/**
	 * Gets modell set name.
	 *
	 * @return the modell set name
	 */
	String getModellSetName();

	/**
	 * Gets modell set identifier.
	 *
	 * @return the modell set identifier
	 */
	Long getIdModellSet();

	/**
	 * Get hnummer string.
	 *
	 * @return the string
	 */
	String getHaendlerNummer();

}
