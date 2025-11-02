package com.bcpraha.prj.hdsm.common.to.planer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPlanerHaendlerBasicInfoOTO}
 * </p>
 * <p>
 * Description: BCiPlanerHaendlerBasicInfoOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/10/2020 7:53 AM
 */
public interface BCiPlanerHaendlerBasicInfoOTO extends BCiOutputDataObject {
	/**
	 * @return idHaendler
	 */
	Long getIdHaendler();
	/**
	 * @return haendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return distrikt
	 */
	String getDistrikt();

	/**
	 * @return region
	 */
	String getRegion();

	/**
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * @return haendler gruppe
	 */
	Boolean getHaendlerGruppe();

	/**
	 * @return ort
	 */
	String getOrt();

	/**
	 * @return jvz
	 */
	Integer getJvz();

	/**
	 * @return jvz einstufung
	 */
	Integer getJvzEinstufung();

	/**
	 * @return exist business center vetrag for haendler and calculatin date of report
	 */
	Boolean getExistVertragOfTypeBusinessCenter();
}
