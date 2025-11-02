package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiAnfrageBemerkungInfoOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 10-08-2023 10:35
 */
@PlTO
public interface BCiAnfrageBemerkungInfoOTO extends BCiOutputDataObject {

//	/**
//	 * @return {@link BCcKulanzAnlassEO#getBereich()}
//	 */
//	BCnAnfrageAnlassBereich getBereich();

	/**
	 * @return {@link BCcKulanzEO#getKulanzAnlass()}
	 */
	BCiCommonLongAndStringOTO getAnlass();


	/**
	 * getHaendlerInfo
	 * @return
	 */
	BCiHaendlerWithNameShortInfoOTO getHaendlerInfo();

	/**
	 * @return {@link BCcKulanzTypEO#getProgramCode()}
	 */
	BCnAnfrageTypProgramCode getAnfrageTyp();

	/**
	 * @return {@link BCcKulanzEO#getIdKulanz()}
	 */
	Long getIdAnfrage();

	/**
	 * @return Empfaenger Modification Permission
	 */
	BCnPermissionLevel getEmpfaengerModificationPermission();

	/**
	 * @return Haendler Field Modification Permission
	 */
	BCnPermissionLevel getHaendlerFieldModificationPermission();

	/**
	 * @return Other Modification Permission
	 */
	BCnPermissionLevel getOtherModificationPermission();
}