package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCiHaendlerDAO}
 * </p>
 * <p>
 * Description: Haendler DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4336 $
 * @date 10.2.2013 14:43:21
 */
public interface BCiHaendlerDAO extends BCiCommonDAO {

	/**
	 * Gets {@link BCcHaendlerEO}
	 *
	 * @param aHaendlerId Identifier of the haendler
	 * @return haendler
	 */
	BCcHaendlerEO getHaendler(Long aHaendlerId);

	/**
	 * @param aDataFilter grid filter
	 * @return list of haendlers
	 */
	List<BCiHaendlerBrowseViewItemOTO> getHaendlerItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aDataFilter grid filter
	 * @return count of records
	 */
	Long getHaendlerItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get Haendler list from table {@link com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY#ENTITY_NAME}
	 * where {@link com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY#WIRD_AUSGEWERTET__NAME} value is positive.
	 *
	 * @param aPlanerStichtagPeriodeMessungEO for which Stichtag Periode Messung
	 * @return List of Haendler ID
	 */
	List<Long> getHaendlerListFromHaendlerStandWithPositiveWirdAusgewertet(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO);

	/**
	 * Insert haendler EO
	 *
	 * @param aHaendlerEO haendler Eo
	 * @return Inserted haendler EO with generated ID
	 */
	BCcHaendlerEO insertHaendler(BCcHaendlerEO aHaendlerEO);

	/**
	 * Update haendler EO
	 *
	 * @param aHaendlerEO haendler EO
	 */
	void updateHaendler(BCcHaendlerEO aHaendlerEO);

	/**
	 * Gets haendler by haendler nummer. Gets {@link BCcHaendlerEO}
	 *
	 * @param aNummer haendler nummer
	 * @return Haendler EO
	 */
	BCcHaendlerEO findHaendlerByNummer(String aNummer);

	/**
	 * Retrieves haendler by sap nummer
	 * @param aSapNummer sap nummer
	 * @return Haendler EO
	 */
	BCcHaendlerEO findHaendlerBySapNummer(String aSapNummer);

	/**
	 * Gets haendler to import by nummer. Gets {@link BCcVExtImpHaendlerEO}
	 *
	 * @param aNummer haendler nummer
	 * @return Haendler to import EO
	 */
	BCcVExtImpHaendlerEO getHaendlerToImport(Integer aNummer);

	/**
	 * Gets list of haendler from impl table
	 *
	 * @return list of haendler
	 */
	List<BCcVExtImpHaendlerEO> getHaendlerFromImplTable();

	/**
	 * Gets list of haendler types definitions
	 *
	 * @return haendler types
	 */
	List<BCcHaendlerArtEO> getHaendlerArtList();

	/**
	 * Finds Haendler by criteria
	 *
	 * @param aJahr year
	 * @param aHaendlerLike search string criteria. Can contains part of haendler nummer, ORT or haendler name.
	 * @return List of haendler
	 */
	List<BCcHaendlerEO> findHaendlerListByCriteria(int aJahr, String aHaendlerLike);

	/**
	 * Finds Haendler by criteria in haendler gruppe. If aIdHaendlerHauptStatistik is null find haendler in all gruppe
	 *
	 * @param aJahr year
	 * @param aHaendlerLike search string criteria. Can contains part of haendler nummer, ORT or haendler name.
	 * @param aIdHaendlerHauptStatistik Id haendler haupt statistik
	 * @return List of haendler
	 */
	List<BCcHaendlerEO> findHaendlerListByCriteria(int aJahr, String aHaendlerLike, Long aIdHaendlerHauptStatistik);

	/**
	 * Find haendler gruppe list by criteria
	 *
	 * @param aJahr year
	 * @param aHaendlerGruppeSearchingCondition searching by haendler gruppe name, nummer and ort
	 * @return List of haupt {@link BCcHaendlerEO}
	 */
	List<BCcHaendlerEO> findHaendlerGruppeListByCriteria(int aJahr, String aHaendlerGruppeSearchingCondition);

	/**
	 * Return nummer of all haendler.
	 *
	 * @param aMaxResults max count
	 * @return list of haendler nummer
	 */
	List<String> getHaendlerNummerList(Integer aMaxResults);


	/**
	 * Gets {@link List of BCcHaendlerInHaendlerGruppeEO}
	 *
	 * @param aHaendlerHauptStatistikId haupt haendler id
	 * @param aJahr a jahr
	 * @return List of {@link BCcHaendlerInHaendlerGruppeEO}
	 */
	List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGrpEntityList(Long aHaendlerHauptStatistikId, Integer aJahr);

	/**
	 * Gets {@link List of BCcHaendlerInHaendlerGruppeEO}
	 *
	 * @param aIdHaendlerHauptPooling haupt haendler id
	 * @param aJahr a jahr
	 * @return List of {@link BCcHaendlerInHaendlerGruppeEO}
	 */
	List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGrpPoolingEntityList(Long aIdHaendlerHauptPooling, Integer aJahr);

	/**
	 * Get haendler in haendler gruppe EO
	 *
	 * @param aIdHaendler idHaendler
	 * @param aJahr jahr
	 * @return haendler in haendler gruppe EO
	 */
	BCcHaendlerInHaendlerGruppeEO getHaendlerInHaendlerGruppeEO(Long aIdHaendler, Integer aJahr);

	/**
	 * Insert haendler in haendler gruppe EO
	 *
	 * @param aHaendlerInHaendlerGruppeEO EO to insert
	 * @return inserted EO with generated
	 */
	BCcHaendlerInHaendlerGruppeEO insertHaendlerInHaendlerGruppeEO(BCcHaendlerInHaendlerGruppeEO aHaendlerInHaendlerGruppeEO);

	/**
	 * Update haendler in haendler gruppe EO
	 *
	 * @param aHaendlerInHaendlerGruppeEO EO to update
	 */
	void updateHaendlerInHaendlerGruppeEO(BCcHaendlerInHaendlerGruppeEO aHaendlerInHaendlerGruppeEO);

	/**
	 * Get active haendler for datum
	 *
	 * @param aDatum datum
	 * @param aJvzType for which jvz type to evaluate
	 * @param aIdHaendler optional
	 * @return List of active haendler
	 */
	List<Long> getNeuwagenAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler);

	/**
	 * Get active haendler for datum
	 *
	 * @param aDatum datum
	 * @param aJvzType for which jvz type to evaluate
	 * @param aIdHaendler optional
	 * @return List of active haendler
	 */
	List<Long> getNeuwagenBussinesCenterAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler);

	/**
	 * Get active haendler entity objects for specific datum
	 *
	 * @param aDatum datum
	 * @param aJvzType for which jvz type to evaluate
	 * @param aIdHaendler optional
	 * @return List of active haendler
	 */
	List<BCcHaendlerEO> getNeuwagenAktivAndJvzDefinedHaendlerEOList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler);

	/**
	 * Check if is haendler neuwagen
	 *
	 * @param aIdHaendler id haendler
	 * @param aDatum datum
	 * @param aJvzType jvy tzp
	 * @return <b>True</b> if neuwagen aktiv, otherwise <b>false</b>
	 */
	boolean isHaendlerNeuwagenVertragAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType);

	/**
	 * Check if is haendler neuwagen and bussines center
	 *
	 * @param aIdHaendler id haendler
	 * @param aDatum datum
	 * @param aJvzType jvy tzp
	 * @return <b>True</b> if neuwagen and bussines center aktiv, otherwise <b>false</b>
	 */
	boolean isHaendlerNeuwagenBussinesCenterVertragAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType);

	/**
	 * Get {@link BCcPlanerStichtagPeriodeHaendlerStandEO}
	 *
	 * @param aPlanerStichtagPeriodeMessungEO id planer stichtag periode messung
	 * @param aIdHaendler id haendler
	 * @return BCcPlanerStichtagPeriodeHaendlerStandEO
	 */
	BCcPlanerStichtagPeriodeHaendlerStandEO getHaendlerStand(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Long aIdHaendler);

	/**

	 * Get haendler List
	 *
	 * @return List of all haendler
	 */
	List<BCcHaendlerEO> getHaendlerList();

	/**
	 * Get haendler nummer list to be imported from V_EXT_IMP_HAENDLER
	 *
	 * @param aMaxResults max results to return. If null then return all results.
	 * @return haendler nummer list to be imported
	 */
	List<Integer> getHaendlerNummerListToImport(Integer aMaxResults);

	/**
	 * Get haendler art EO
	 *
	 * @param aBezeichnung bezeichnung
	 * @param aCode code
	 * @return haendler art EO
	 */
	BCcHaendlerArtEO getHaendlerArt(String aBezeichnung, Integer aCode);

	/**
	 * Insert haendler art EO
	 *
	 * @param aHaendlerArtEO haendler art EO
	 * @return haendler art EO with generated ID
	 */
	BCcHaendlerArtEO insertHaendlerArt(BCcHaendlerArtEO aHaendlerArtEO);

	/**
	 * Update haendler art EO
	 *
	 * @param aHaendlerArtEO haendler art EO to update
	 */
	void updateHaendlerArt(BCcHaendlerArtEO aHaendlerArtEO);

	/**
	 * Gets distrikt
	 *
	 * @param aCode distrikt code
	 * @return distrikt EO
	 */
	BCcDistriktEO getDistrikt(String aCode);

	/**
	 * Find region by ID
	 *
	 * @param aIdRegion id region
	 * @return BCcRegionEO
	 */
	BCcRegionEO findRegion(Long aIdRegion);

	/**
	 * Get active haendler for datum
	 * @param aIdHaendler optional
	 * @return List of active haendler
	 */
	List<Long> getVfwFilialenIdHaendlerList(Long aIdHaendler);

	List<Long> getVfwFilialenIdHaendlerFilialenList(Long aIdHaendler);


	/**
	 *
	 * @param aHaendlerLike haendlerLike
	 * @param aGebitRestriction Gabit
	 * @param aRegionRestriction region restriction
	 * @param aIdHandler Id handler
	 * @return
	 */
	List<BCiHaendlerWithNameShortInfoOTO>  getHaendlerWithNameShortInfoListAccLike(String aHaendlerLike, boolean aGebitRestriction,boolean aRegionRestriction, Long aIdHandler);
}
