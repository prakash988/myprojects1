package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;

/**
 * <p>
 * Title: {@link BCiAnfrageBasicInfoOTO}
 * </p>
 * <p>
 * Description: Anfrage basic info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-06-2023 17:52
 */
@PlTO(idProperty = "idAnfrage")
public interface BCiAnfrageBasicInfoOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * anfrage identifier
	 * @return
	 */
	Long getIdAnfrage();

	/**
	 * anfrage anlass identifier
	 * @return
	 */
	Long getIdAnfrageAnlass();

	/**
	 * anfrage typ
	 * @return
	 */

	BCnAnfrageTypProgramCode getAnfrageTyp();

	/**
	 * haendler identifier
	 * @return
	 */
	Long getIdHaendler();

	/**
	 * anfrage number
	 * @return
	 */
	String getAnfrageNumber();

	/**
	 * Anfrage number _ Anfrage type for details screen
	 * @return
	 */
	String getAnfrageNumberAndTyp();

	/**
	 * haendler number
	 * @return
	 */
	String getHNummer();

	/**
	 * Haendler Number + Name for detail screen
	 * @return
	 */
	String getHaendlerName();

	/**
	 * Haendler group name
	 * @return
	 */
	String getHdlGrpName();

	/**
	 * region
	 * @return
	 */
	String getRegionCode();

	/**
	 * District
	 * @return
	 */
	String getGebietCode();

	/**
	 * create user name
	 * @return
	 */
	String getCreateUserFullName();

	/**
	 * create date
	 * @return
	 */
	Date getCreateDate();

	/**
	 * change user full name
	 * @return
	 */
	String getChangeUserFullName();

	/**
	 * change date
	 * @return
	 */
	Date getChangeDate();

	/**
	 * anfrage status
	 * @return
	 */
	BCnAnfrageStatus getStatus();

	/**
	 * zustaendig
	 * @return
	 */
	BCiCommonLongAndStringOTO getZustaendig();

	/**
	 * bearbeiter
	 * @return
	 */
	BCiCommonLongAndStringOTO getBearbeiter();

	/**
	 * anfrage anlass
	 * @return
	 */
	BCiCommonLongAndStringOTO getAnlass();

	/**
	 * is anfrage
	 * @return
	 */
	boolean getIstAnfrage();

	/**
	 * @return permission for kulanz tab
	 */
	BCnPermissionLevel getKulanzTabPermission();

	/**
	 * @return permission for kulanz button
	 */
	BCnPermissionLevel getKulanzButtonPermission();

	/**
	 * @return permission for kulanz button
	 */
	BCnPermissionLevel getModifyFieldsPermission();


	BCnPermissionLevel getBearbeitenPermission();
}
