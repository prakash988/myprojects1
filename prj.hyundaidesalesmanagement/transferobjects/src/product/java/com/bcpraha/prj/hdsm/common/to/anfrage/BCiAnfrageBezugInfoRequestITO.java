package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugInfoRequestITO}
 * </p>
 * <p>
 * Description: AnfrageBezugInfoRequestITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 14:27
 */
public interface BCiAnfrageBezugInfoRequestITO extends BCiInputDataObject, BCiAnfrageBasicInfoRequestITO {

	/**
	 * @return Anfrge identifier
	 */
	Long getIdAnfrage();

	/**
	 * @return haendler identifier
	 */
	Long getIdHaendler();

	/**
	 * @return gets Anlass
	 */
	BCiCommonLongAndStringITO getAnlass();

	/**
	 * @return Boolen Value Whther its anfrage
	 */
	Boolean getIstAnfrage();
}