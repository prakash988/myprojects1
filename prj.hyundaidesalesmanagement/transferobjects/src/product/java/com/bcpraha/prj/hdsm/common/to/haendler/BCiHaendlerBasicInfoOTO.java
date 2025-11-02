package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiHaendlerBasicInfoOTO}
 * </p>
 * <p>
 * Description: OTO object with information for Planer headers.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/10/2019 3:05 PM
 */
@BlTO
@PlTO
public interface BCiHaendlerBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * @return Id of the haendler
	 */
	Long getIdHaendler();

	/**
	 * @return haendler number
	 */
	String getHnummer();

	/**
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * @return haendler group nummer
	 */
	String getHaendlerGrpNummer();

	/**
	 * @return haendler group name
	 */
	String getHaendlerGrpName();

	/**
	 * @return the hauptPoolingHaendlerNummer
	 */
	String getHauptPoolingHaendlerNummer();

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	String getHauptPoolingHaendlerName();

	/**
	 * @return JVZ value
	 */
	Integer getJvz();

	/**
	 * @return  JVZ Einstufung LW
	 */
	Integer getJvzEinstufungLw();

	/**
	 * @return JVZ Pooling
	 */
	Integer getJvzPooling();

	/**
	 * @return  JVZ Einstufung VFW
	 */
	Integer getJvzEinstufungVfw();

	/**
	 * @return  JVZ Einstufung VB
	 */
	Integer getJvzEinstufungVb();

	/**
	 * @return Distrikt code
	 */
	String getDistriktCode();

	/**
	 * @return year of the report
	 */
	Integer getJahr();

	/**
	 * Gets List of haendler in haendler gruppe
	 *
	 * @return list of haendler in haendler gruppe
	 */
	List<BCiHaendlerInHaendlerGruppeOTO> getHaendlerListInGroup();

	/* Permission levels */

	/**
	 * Gets permission level for JVZ Einstufung modification
	 *
	 * @return JVZ Einstufung modification permission level
	 */
	BCnPermissionLevel getJvzEinstufungModificationPermissionLevel();

	/**
	 * Gets JVZ history permission level
	 *
	 * @return JVZ einstufung history permission level
	 */
	BCnPermissionLevel getJvzEinstufungHistoryViewPermissionLevel();

	/**
	 * @return {@code true} in case when Haendler has valid Vertrag for Elektrofahrzeuge. Otherwise returns {@code false}.
	 */
	Boolean getShowElektroVertragSymbol();
}
