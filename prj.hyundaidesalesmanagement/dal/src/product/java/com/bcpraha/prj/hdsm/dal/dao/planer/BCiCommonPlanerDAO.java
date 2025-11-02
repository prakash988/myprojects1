package com.bcpraha.prj.hdsm.dal.dao.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellMatrixEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetMinAnzahlEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcVExtImpModellMatrixEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCiCommonPlanerDAO}
 * </p>
 * <p>
 * Description: Planer DAO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 2/28/2019 2:27 PM
 */
public interface BCiCommonPlanerDAO extends BCiCommonDAO {

	/**
	 * Get Modell set
	 *
	 * @param aIdModellSet ID Modell set
	 * @return Model set
	 */
	BCcModellSetEO getModellSetEO(Long aIdModellSet);

	/**
	 * Get list of modell set which ID is in list.
	 * @param aModellSetIdList list of modell set IDs to query
	 * @return list of modell set EOs which ID is in list
	 */
	List<BCcModellSetEO> getModellSetEOList(List<Long> aModellSetIdList);

	/**
	 * Get model gruppe
	 *
	 * @param aModellSetGruppe Modell set gruppe
	 * @param aJahr jahr
	 * @return eo model gruppe
	 */
	BCcModellSetGruppeEO getModellSetGruppeEO(BCnModellSetGruppe aModellSetGruppe, int aJahr);

	/**
	 * Gets supported jahre for Modell set gruppe
	 *
	 * @param aModellSetGruppe Modell set gruppe
	 * @return List of supported jahre
	 */
	List<Integer> getSupportedJahreForModellSetGruppeTyp(BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Anzahl for Modell set in JVZ
	 *
	 * @param aJahr jahr
	 * @param aNutzungType nutzung type
	 * @param aJvz jvz
	 * @return List of min anzahl for jvz
	 */
	List<BCcModellSetMinAnzahlEO> getModellSetMinAnzahlEOList(int aJahr, String aNutzungType, int aJvz);

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Modell Matrix
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Gets Modell Matrix EO
	 *
	 * @param aFscCode fsc code
	 * @return Modell Matrix EO
	 */
	BCcModellMatrixEO getModellMatrixEO(String aFscCode);

	/**
	 * Insert Modell Matrix EO
	 *
	 * @param aModellMatrixEO Modell Matrix EO to be inserted
	 * @return Modell Matrix EO
	 */
	BCcModellMatrixEO insertModellMatrix(BCcModellMatrixEO aModellMatrixEO);

	/**
	 * Update Model Matrix EO
	 *
	 * @param aModellMatrixEO Modell Matrix EO
	 */
	void updateModellMatrix(BCcModellMatrixEO aModellMatrixEO);

	/**
	 * Gets list of Modell Matrix to be imported
	 *
	 * @return list of Modell Matrix to be imported
	 */
	List<BCcVExtImpModellMatrixEO> getModellMatrixToImp();

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Planer Ausnahmegenehmigung
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Get Ausnahmegenehmigung
	 *
	 * @param aIdAusnahmegenehmigung ID of ausnahmegenehmigung
	 * @return Ausnahmegenehmigung EO
	 */
	BCcPlanerAusnahmegenehmigungEO getAusnahmegenehmigungEO(Long aIdAusnahmegenehmigung);

	/**
	 * Gets ausnahmegenehmigung list for specific haendler and ID Modell set
	 *
	 * @param aIdHaendler ID haendler
	 * @param aIdModellSet ID Modell set
	 * @return List of ausnahmegenehmigung
	 */
	/* LPTASK Stefan Felber 21.10 15:18:06 Probable this method and its usage can be replaced completely by
	    	{@link #getAusnahmegenehmigung(aIdHaendler, aJahr, aModellSetGruppe, aAusnahmegenehmigungType)} - check code and do refactiring if needed. */
	List<BCcPlanerAusnahmegenehmigungEO> getAusnahmegenehmigungEOList(Long aIdHaendler, Long aIdModellSet);

	/**
	 * Get all planer Ausnahmegenehmigungen of the given Haendler for the selected year and modell set group.
	 * Method can be used to load either list of all Stichtagmessung Ausnahmegenehmigungen or list of modell set Ausnahmegenehmigungen.
	 *
	 * @param aIdHaendler the haendler
	 * @param aJahr for the selected year
	 * @param aModellSetGruppe for which modell set
	 * @param aAusnahmegenehmigungType list contains only Ausnahmegenehmigungen of the given type
	 * @return the list of haendler Ausnahmegenehmigungen of the defined type, created during the selected year. Can be {@code empty}.
	 */
	List<BCcPlanerAusnahmegenehmigungEO> getAusnahmegenehmigungEOList(
			Long aIdHaendler,
			Integer aJahr,
			BCnModellSetGruppe aModellSetGruppe,
			BCnAusnahmegenehmigungType aAusnahmegenehmigungType);

	/**
	 * Insert Ausnahmegenehmigung
	 *
	 * @param aAusnahmegenehmigungEO Ausnahmegenehmigung
	 * @return Ausnahmegenehmigung
	 */
	BCcPlanerAusnahmegenehmigungEO insertAusnahmegenehmigung(BCcPlanerAusnahmegenehmigungEO aAusnahmegenehmigungEO);

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Planer Stichtag Periode Ergebnis
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Use this method to set flag for Letzte Messung.
	 *
	 * @param aPlanerStichtagPeriodeMessung Stichtag Periode Messung
	 * @param aIstLetzteMessung	flag to set
	 */
	void setLetztePlanerStichtagPeriodMessung(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung, boolean aIstLetzteMessung);

	/**
	 * Find planer Stichtag Periode Messung for the given planer Stichtag Periode which is set as letzte.
	 * @param aPlanerStichtagPeriodeEO
	 * @param aIstLetzteMessung
	 * @return Planer Stichtag Periode Messung EO
	 */
	BCcPlanerStichtagPeriodeMessungEO findPlanerStichtagPeriodeMessung(BCcPlanerStichtagPeriodeEO aPlanerStichtagPeriodeEO, boolean aIstLetzteMessung);

	/**
	 * Get planer Stichtag Periode Messung for specific date and planer Modell set gruppe which is not yet set as letzte messung
	 * Used typically to find latest Stichtag Period Messung definition for the date.
	 *
	 * @param aDatum a datum
	 * @param aModellSetGruppe Modell set gruppe
	 * @return Planer Stichtag Periode Messung EO
	 */
	BCcPlanerStichtagPeriodeMessungEO findPlanerStichtagPeriodeMessungByDatumAndModellSetGruppe(Date aDatum, BCcModellSetGruppeEO aModellSetGruppe);

	/**
	 * Get planer Stichtag Periode
	 *
	 * @param aIdPlanerStichtagPeriode ID planer Stichtag Periode
	 * @return Stichtag Periode
	 */
	BCcPlanerStichtagPeriodeEO getPlanerStichtagPeriodeEO(Long aIdPlanerStichtagPeriode);

	/**
	 * Get planer Stichtag Periode Messung
	 *
	 * @param aIdPlanerStichtagPeriodeMessung ID planer Stichtag Periode Messung
	 * @return Stichtag Periode Messung
	 */
	BCcPlanerStichtagPeriodeMessungEO getPlanerStichtagPeriodeMessungEO(Long aIdPlanerStichtagPeriodeMessung);

	/**
	 * Insert planer Stichtag Periode Ergebnis
	 *
	 * @param aPlanerStichtagPeriodeErgebnisEO EO to insert
	 * @return inserted EO with ID
	 */
	BCcPlanerStichtagPeriodeErgebnisEO insertPlanerStichtagPeriodeErgebnis(BCcPlanerStichtagPeriodeErgebnisEO aPlanerStichtagPeriodeErgebnisEO);

	/**
	 * Check if Stichtag Periode Ergebnis exists for Haendler. It means if Stichtag Periode Ergebnis was for
	 * Haendler already computed and stored in database.
	 *
	 * @param aIdHaendler ID haendler
	 * @param aPlanerStichtagPeriodeMessungEO Planer Stichtag Periode Messung
	 * @return {@code true} if Haendler already has Stichtag Periode Ergebnis for the given aIdStichtagPeriode,
	 * 	else return {@code false}
	 */
	boolean existStichtagPeriodeErgebnisForHaendler(Long aIdHaendler, BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO);

	/**
	 * Get list of all Stichtag Periode Ergebnis for the specific Haendler and specific Modell Set group.
	 *
	 * @param aIdHaendler Haendler ID
	 * @param aModellSetGruppe Modell set gruppe
	 * @return list of Stichtag Periode Ergebnis
	 */
	List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
			Long aIdHaendler,
			BCcModellSetGruppeEO aModellSetGruppe);

	/**
	 * Get list of all Stichtag Periode Ergebnis for the specific Haendler and specific Modell Set group.
	 *
	 * @param aIdHaendler Haendler ID
	 * @param aIdPlanerStichtagPeriode id planer stichtag periode
	 * @param aModellSetGruppe Modell set gruppe
	 * @return list of Stichtag Periode Ergebnis
	 */
	List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
			Long aIdHaendler,
			Long aIdPlanerStichtagPeriode,
			BCcModellSetGruppeEO aModellSetGruppe);

	/**
	 * Gets all Stichtag Periode for which 'Basis Bedingungen Erfuellt' is false and they don't have Ausnahmegenehmigung yet.
	 *
	 * @param aModellSetGruppe the model set gruppe
	 * @param aJahr the year
	 * @param aIdHaendler ID of Haendler
	 * @param aIdStichtagPeriodeToInclude ID Stichtag Messung Periode to include only in case there exists messung for that Stichtag periode
	 * @return List of Stichtag Periode
	 */
	List<BCcPlanerStichtagPeriodeEO> getStichtagPeriodeEOListOfNotErfuelltBasisBedingungenAndNotCreatedAusnahmegenehmigung(
			BCnModellSetGruppe aModellSetGruppe,
			Integer aJahr,
			Long aIdHaendler,
			Long aIdStichtagPeriodeToInclude);

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Plane Aktuelles Ergebnis
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Insert Aktuelles Ergebnis
	 *
	 * @param aAktuellesErgebnisEO Aktuelle Ergebnis EO
	 * @return inserted {@link BCcPlanerAktuellesErgebnisEO}
	 */
	BCcPlanerAktuellesErgebnisEO insertAktuellesErgebnis(BCcPlanerAktuellesErgebnisEO aAktuellesErgebnisEO);

	/**
	 * Delete all Aktuelle Ergebnis for specific modell set gruppe
	 *
	 * @param aModellSetGruppe modell set gruppe
	 * @return number of deleted Aktuelle Ergebnis results
	 */
	int deleteAllAktuelleErgebnis(BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Get specific Aktuelle Ergebnis by Haendler ID and modell set gruppe (LW, VWF).
	 *
	 * @param aIdHaendler Haendler ID
	 * @param aModellSetGruppe modell set gruppe
	 * @return If exists return Aktuelle Ergebnis for Haendler and specific Planer.
	 */
	BCcPlanerAktuellesErgebnisEO getAktuellesErgebnisEO(Long aIdHaendler, BCnModellSetGruppe aModellSetGruppe);

	/**
	 * @param aJahr current year
	 * @param aModellSetGruppe modell set gruppe type (nutzen typ)
	 * @return is pooling for type and year active
	 */
	Boolean getIstPoolingAktive(Integer aJahr, BCnModellSetGruppe aModellSetGruppe);


	/**
	 * getPlusMinAnzahlHHData
	 * @param aIdHauptHaendler
	 * @param aYear
	 * @return
	 */
	List<BCiPlusMinAnzahlHhOTO> getPlusMinAnzahlHHData(Long aIdHauptHaendler, int aYear, String aNutzungTyp);
}
