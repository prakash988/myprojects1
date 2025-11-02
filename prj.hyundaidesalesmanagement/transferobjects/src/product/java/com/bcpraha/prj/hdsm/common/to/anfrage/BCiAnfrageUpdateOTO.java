package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;

/**
 * <p>
 * Title: {@link BCiAnfrageUpdateOTO}
 * </p>
 * <p>
 * Description: Anfrage Update OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 07-07-2023 15:00
 */
public interface BCiAnfrageUpdateOTO extends BCiOutputDataObject {

	/**
	 * @returns error when performing kulanz update
	 */
	String getError();

	/**
	 * @returns old status
	 */
	BCnAnfrageStatus getOldStatus();

	/**
	 * @returns final status
	 */
	BCnAnfrageStatus getNewStatus();

	/**
	 * @returns id kulanz
	 */
	Long getIdKulanz();

	/**
	 * @returns anlass typ Program Code
	 */
	BCnAnfrageTypProgramCode getKulanzTypProgramCode();

	/**
	 * @returns anlass IstAbweichungMatchFreigeben
	 */
	Boolean getIstAbweichungMatchFreigeben();
}