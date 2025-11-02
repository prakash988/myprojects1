package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagPeriodeErgebnisService}
 * </p>
 * <p>
 * Description: Parent interface for planer stichtag period ergebnis LW/VFW core interfaces
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/5/2019 1:52 PM
 */
public interface BCiPlanerStichtagPeriodeErgebnisService extends BCiDatenverarbeitungFacade {
	/**
	 * Calculate stichtag period ergebnis for one haendler
	 *
	 * @param aJahr jahr
	 * @param aDatum datum
	 * @param aIdHaendler ID haendler
	 * @return BCiStichtagPeriodErgebnisData
	 */
	BCiStichtagPeriodErgebnisData calculateStichtagPeriodErgebnisForHaendler(int aJahr, Date aDatum, Long aIdHaendler);

	/**
	 * Calculate stichtag period ergebnis for current datum and all haendler
	 *  @param aProgressInfo Datenverarbeitung progress
	 * @param aJahr jahr
	 * @param aDatum datum
	 * @param aModellSetGruppeId modell set gruppe id
	 * @param aIdHaendler haendler EO
	 * @param aPlanerStichtagPeriodeMessungEO planer stichtag period messung EO
	 */
	void calculateStichtagPeriodErgebnis(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			Integer aJahr,
			Date aDatum,
			Long aModellSetGruppeId,
			Long aIdHaendler,
			BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO);

	/**
	 * Method will create protocol for current data of each Haendler. Protocol data are stored into
	 * {@link com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY#ENTITY_NAME}.
	 *
	 * @param aPlanerStichtagPeriodeMessungEO Stichtag Periode Messung EO
	 * @param aDatum current datum
	 * @param aJahr jahr
	 */
	void createStichtagMessungProtocolForAllHaendler(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Date aDatum, int aJahr);

	/**
	 * Method will create protocol for current data of each Haendler. Protocol data are stored into
	 * {@link com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY#ENTITY_NAME}.
	 *
	 * @param aHaendlerEO haendler EO
	 * @param aPlanerStichtagPeriodeMessungEO Stichtag Periode Messung EO
	 * @param aDatum current datum
	 * @param aJahr jahr
	 * @param aModellSetGruppe modell set gruppe
	 */
	void createStichtagMessungProtocolForHaendler(BCcHaendlerEO aHaendlerEO, BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Date aDatum, int aJahr, BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Calculate planer stichtag period ergebnis for input data
	 *
	 * @param aJahr aJahr
	 * @param aIdHaendler ID haendler
	 * @param aPlanerStichtagPeriodeMessung  planer stichtag period messung
	 * @param aDatum datum
	 * @param aIdModellSetGruppe id model set gruppe
	 * @param aErgebnisCore {@link BCiPlanerStichtagPeriodeErgebnisService}
	 */

	void calculatePlanerStichtagPeriodErgebnisForData(
			int aJahr,
			Long aIdHaendler,
			BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung,
			Date aDatum,
			Long aIdModellSetGruppe,
			BCiPlanerStichtagPeriodeErgebnisService aErgebnisCore);

	/**
	 * Use this method to set flag for Letzte Messung.
	 *
	 * @param aPlanerStichtagPeriodeMessung Stichtag Periode Messung
	 * @param aIstLetzteMessung	flag to set
	 */
	void setLetztePlanerStichtagPeriodMessung(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung, boolean aIstLetzteMessung);

}
