package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;

/**
 * <p>
 * Title: {@link BCcHaendlerBasicInfoData}
 * </p>
 * <p>
 * Description: Haendler Basic Info object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/19/2019 1:28 PM
 */
public class BCcHaendlerBasicInfoData implements BCiHaendlerBasicInfoData {

	/**
	 * For which jahr it is requested to calculate basic info.
	 */
	private Integer jahr;

	/**
	 * JVZ view history permission level
	 */
	private BCnPermissionLevel jvzViewHistoryPermissionLevel;

	/**
	 * Haendler EO
	 */
	private BCcHaendlerEO haendlerEO;

	/**
	 * List of haendler in haendler gruppe EO
	 */
	private List<BCcHaendlerInHaendlerGruppeEO> haendlerGruppeEOList;

	/**
	 * Haendler JVZ EO
	 */
	private BCcHaendlerJvzEO jvzHaendlerEO;

	/**
	 * JVZ einstufung EO
	 */
	private BCcHaendlerJvzEinstufungEO jvzEinstufungEO;

	/**
	 * Reference to haupt haendler
	 */
	private  BCcHaendlerEO hauptHaendler;

	/**
	 * When Haendler has Vertrag for Elektrofahrzeuge then this period is defined.
	 */
	private BCiDatePeriod elektroVertragPeriod;

	/**
	 * Flag whether PL should display symbol of Elektro Vertrag.
	 */
	private Boolean  elektroVertragSymbol;

	/**
	 * jvz pooling
	 */
	private Integer jvzPooling;


	/**
	 * Default constructor
	 *
	 * @param aJahr for which jahr it is requested to calculate basic info
	 * @param aJvzViewHistoryPermissionLevel view JVZ history permission level
	 * @param aAHaendlerEO haendler EO
	 * @param aHauptHaendler Haupt Haendler
	 * @param aHaendlerGruppeEOList haendler gruppe EO list
	 * @param aJvzHaendlerEO JVZ haendler EO
	 * @param aJvzEinstufungEO jvz einstufung EO
	 * @param aElektroVertragPeriod period of elektro vertrag, can be {@code null}
	 * @param aElektroVertragSymbol flag whether PL should display symbol of Elektro Vertrag
	 */
	public BCcHaendlerBasicInfoData(
			Integer aJahr,
			BCnPermissionLevel aJvzViewHistoryPermissionLevel,
			BCcHaendlerEO aAHaendlerEO,
			BCcHaendlerEO aHauptHaendler,
			List<BCcHaendlerInHaendlerGruppeEO> aHaendlerGruppeEOList,
			BCcHaendlerJvzEO aJvzHaendlerEO,
			BCcHaendlerJvzEinstufungEO aJvzEinstufungEO,
			BCiDatePeriod aElektroVertragPeriod,
			Boolean aElektroVertragSymbol,
			Integer aJvzPooling) {
		jahr = aJahr;
		jvzViewHistoryPermissionLevel = aJvzViewHistoryPermissionLevel;
		haendlerEO = aAHaendlerEO;
		hauptHaendler = aHauptHaendler;
		haendlerGruppeEOList = aHaendlerGruppeEOList;
		jvzHaendlerEO = aJvzHaendlerEO;
		jvzEinstufungEO = aJvzEinstufungEO;
		elektroVertragPeriod = aElektroVertragPeriod;
		elektroVertragSymbol = aElektroVertragSymbol;
		jvzPooling = aJvzPooling;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @return the jvzViewHistoryPermissionLevel
	 */
	@Override
	public BCnPermissionLevel getJvzViewHistoryPermissionLevel() {
		return jvzViewHistoryPermissionLevel;
	}

	/**
	 * @return the haendlerEO
	 */
	@Override
	public BCcHaendlerEO getHaendlerEO() {
		return haendlerEO;
	}

	/**
	 * @return the haendlerGruppeEOList
	 */
	@Override
	public List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGruppeEOList() {
		return haendlerGruppeEOList;
	}

	/**
	 * @return the jvzHaendlerEO
	 */
	@Override
	public BCcHaendlerJvzEO getJvzHaendlerEO() {
		return jvzHaendlerEO;
	}

	/**
	 * @return the jvzEinstufungEO
	 */
	@Override
	public BCcHaendlerJvzEinstufungEO getJvzEinstufungEO() {
		return jvzEinstufungEO;
	}

	/**
	 * @return the hauptHaendler
	 */
	@Override
	public BCcHaendlerEO getHauptHaendler() {
		return hauptHaendler;
	}

	/**
	 * @return the elektroVertragPeriod
	 */
	@Override
	public BCiDatePeriod getElektroVertragPeriod() {
		return elektroVertragPeriod;
	}

	/**
	 * @return the elektroVertragSymbol
	 */
	@Override
	public Boolean getElektroVertragSymbol() {
		return elektroVertragSymbol;
	}

	/**
	 * @return the jvzPooling
	 */
	@Override
	public Integer getJvzPooling() { return jvzPooling; }
}
