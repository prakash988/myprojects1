package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCiHaendlerCore}
 * </p>
 * <p>
 * Description: Haendler core interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 1:19 PM
 */
public interface BCiHaendlerCore {

	/**
	 * Get Haendler by his ID
	 *
	 * @param aIdHaendler Haendler ID
	 * @return Haendler with the ID or {@code null}
	 */
	BCcHaendlerEO getHaendler(Long aIdHaendler);

	/**
	 * Gets Haendler JVZ value if found, otherwise <b>null</b>
	 *
	 * @param aIdHaendler id haendler
	 * @param  aJahr jahr
	 * @param aJvzType  JVZ type
	 * @return jvz value
	 */
	Integer getHaendlerJvzEinstufungOrJvz(Long aIdHaendler, Integer aJahr, BCnJvzType aJvzType);

	/**
	 * Get JVZ einstufung for haendler
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @param aJvzType JVZ type
	 * @return jvz einstufung for haendler and specific type
	 */
	Integer getJvzEinstufung(Long aIdHaendler, Integer aJahr, BCnJvzType aJvzType);

	/**
	 * Get jvz for haendler
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @return jvz
	 */
	Integer getJvz(Long aIdHaendler, Integer aJahr);

	/**
	 * Gets haupt haendler id if haupt haendler exist, otherwise return haendler id.
	 * Return -1 if haupt haendler not found.
	 *
	 * @param aIdHaendler id of haendler
	 * @param aJahr year
	 * @return Id of haupt haendler if exist, otherwise haendler id
	 */
	Long getHauptIdHaendler(int aJahr, Long aIdHaendler);

	/**
	 * Get List of haendler for specific gruppe
	 *
	 * @param aJahr jahr
	 * @param aIdHaendler id haendler
	 * @return List of id of haendler
	 */
	List<Long> getHaendlerListOfHaendlerInTheSameHaendlerGrp(Integer aJahr, Long aIdHaendler);

	/**
	 * Get Haendler basic info data
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @param aCalculationDate Date for which should be calculation executed
	 * @param aModellSetGruppeTyp modell set gruppe type
	 * @param aIstPoolingAktiv ist pooling aktive
	 * @return filled {@link BCiHaendlerBasicInfoData}
	 */
	BCiHaendlerBasicInfoData getHaendlerBasicInfoData(Long aIdHaendler,
			Integer aJahr,
			Date aCalculationDate,
			BCnModellSetGruppe aModellSetGruppeTyp,
			Boolean aIstPoolingAktiv);

	/**
	 * Get Haendler basic into OTO.
	 *
	 * @param aHaendlerBasicInfoOTO OTO to fill
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @param aCalculationDate Date for which should be calculation executed
	 * @param aModellSetGruppeTyp nutzen type
	 * @param aJvzEinstufungModificationPermissionLevel jvzEinstufung modify permision level
	 * @return filled {@link BCigdHaendlerBasicInfoOTO}, permissions still need to be filled
	 */
	BCigdHaendlerBasicInfoOTO getHaendlerBasicInfoOTO(BCigdHaendlerBasicInfoOTO aHaendlerBasicInfoOTO,
			Long aIdHaendler,
			Integer aJahr,
			Date aCalculationDate,
			BCnModellSetGruppe aModellSetGruppeTyp,
			Boolean aIstPoolingAktiv,
			BCnPermissionLevel aJvzEinstufungModificationPermissionLevel);

	/**
	 * Modify JVZ Einstufung
	 *
	 * @param aModifyJvzITO {@link BCiModifyJvzITO}
	 */
	void modifyJvzEinstufung(BCiModifyJvzITO aModifyJvzITO);

	/**
	 * Get JVZ einstufung history
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @return List of jvz einstufung history
	 */
	List<BCiJvzEinstufungHistorieOTO> getJvzEinstufungHistorie(Long aIdHaendler, Integer aJahr);

	/**
	 * Create haendler vertrag period for given haendler and vertrag art id
	 *
	 * @param aHaendlerEO haendler EO
	 * @param aHaendlerVertragArtId haendler vertrag ID
	 * @return BCiDatePeriod
	 */
	BCiDatePeriod getHaendlerVertragPeriod(BCcHaendlerEO aHaendlerEO, Long aHaendlerVertragArtId);

	/**
	 * Resolve whether Haendler Elektro Vertrag is valid. We have basically two scenarios. First is when we want to test Vertrag validity for
	 * current time, then input year and year of calculation date are same. Second scenario is when we want to see if Haendler had in the past
	 * years at least one day in year valid contract.
	 *
	 * @param aVertragPeriod {@code null} or vertrag period
	 * @param aJahr year for which we test Vertrag validity (used together with aCalculationDate)
	 * @param aCalculationDate for which time is this resolved
	 * @return {@code true} in case Haendler has valid Elektro Vertrag
	 */
	boolean hasValidVertrag(BCiDatePeriod aVertragPeriod, int aJahr, Date aCalculationDate);

	/**
	 * Common method to get Haendler Art list.
	 *
	 * @return list of available Haendler Art
	 */
	List<BCiKeyValueOTO<Long, String>> getHaendlerArtList();

	/**
	 * Check if is Haendler has Neuwagen Vertrag and has defined JVZ
	 *
	 * @param aIdHaendler id haendler
	 * @param aDatum datum
	 * @param aJvzType jvy tzp
	 * @return {@code true} if Neuwagen Vertrag, otherwise {@code false}
	 */
	boolean isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType);

	/**
	 * Check if is Haendler has Neuwagen Vertrag and has defined JVZ
	 *
	 * @param aIdHaendler id haendler
	 * @param aDatum datum
	 * @param aJvzType jvy tzp
	 * @return {@code true} if Neuwagen and bussines center Vertrag, otherwise {@code false}
	 */
	boolean isNeuwagenBussinesCenterVertragOfMainHaendlerAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType);

	/**
	 * @param aJahr jahr
	 * @param aIdHaendler id haendler
	 * @return boolean if is part of gruppe or not
	 */
	boolean getIsPartOfHaendlerGruppe(Integer aJahr, Long aIdHaendler);

	/**
	 * @param aJahr jahr
	 * @param aCalculationDate calculationDate
	 * @param aJvzType jvz type
	 * @param aIdHaendler id haendler optional
	 * @return list of haendlers for planer reports
	 */
	List<BCiPlanerHaendlerBasicInfoOTO> getPlanerHaendlerBasicInfoList(
			Integer aJahr,
			Date aCalculationDate,
			BCnJvzType aJvzType,
			Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler optional
	 * @return detail of haendler
	 */
	BCiHaendlerDetailHeaderOTO getHaendlerDetailHeader(Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler optional
	 * @return basisdaten of haendler
	 */
	BCiHaendlerDetailBasisdatenOTO getHaendlerDetailBasisdaten(Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler optional
	 * @return emails benachrichtigung of haendler
	 */
	BCiHaendlerDetailEmailBenachrichtigungOTO getHaendlerDetailEmailBenachrichtigung(Long aIdHaendler);

	/**
	 * Modifies haendler data
	 *
	 * @param aChangedHaendlerITO Changed haendler data
	 */
	void modifyHaendlerEmailBenachrichtigung(BCiHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO);

	/**
	 * @param aIdHaendler id haendler
	 * @return list for haendler emails
	 */
	List<String> getHaendlerEmailRegiostrationEmail(Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler
	 * @param aJahr calcualate year
	 * @return list for haendler emails
	 */
	List<String> getHaendlerEmailRegistrationGruppeEmail(Long aIdHaendler, int aJahr);

	/**
	 * @param aIdHaendler id haendler
	 * @param aJahr calcualate year
	 * @param aIstPoolingAktive is pooling aktive
	 * @return (It is Haupt - Pooling - Händler) OR (the dealer isn't in the Pool AND (It is Haupt-Händler of a dealer group OR It is a Single dealer))
	 */
	Boolean getIsHauptPoolingOrNotInPoolButHauptDealerGroupOrSingleDealer(Long aIdHaendler, int aJahr, Boolean aIstPoolingAktive);

	/**
	 * @param aHaendlerEO entity of haendler
	 * @param aCalculationDate a calculate date
	 * @return true if exist business center vetrag for calculate date and haendler
	 */
	Boolean getExistVertragOfTypeBusinessCenter(BCcHaendlerEO aHaendlerEO, Date aCalculationDate);

	/**
	 * @param aHaendlerLike HaendlerLike
	 * @param aGebitRegionRestriction Gebit Restriction
	 * @param aIdHaendler id haendler
	 * @return
	 */

	List<BCiHaendlerWithNameShortInfoOTO> getHaendlerWithNameShortInfoAccLike(String aHaendlerLike, boolean aGebitRegionRestriction, Long aIdHaendler);
}
