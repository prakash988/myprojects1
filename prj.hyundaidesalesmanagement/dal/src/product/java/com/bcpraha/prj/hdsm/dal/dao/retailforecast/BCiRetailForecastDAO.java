package com.bcpraha.prj.hdsm.dal.dao.retailforecast;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdDistriktListOfRFStichtagDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdExisitngForecastWertForDistriktStichtagLimitOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForeCastHaendlerMvzOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastErfassungDistriktLimitItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastErfassungLimitItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastHaendlerIstOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastHaendlerModellSetIstOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletGraphBarDataItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdRfForecastWertIdValueOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarDataItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.*;


/**
 * <p>
 * Title: {@link BCiRetailForecastDAO}
 * </p>
 * <p>
 * Description: BCiRetailForecast
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 14:29
 */
public interface BCiRetailForecastDAO extends BCiCommonDAO {

	List<BCcRFHaendlerDistriktZielEO> getRFHaendlerDistriktZielList(Integer aJahr, Long aIdDistrikt);

	/**
	 * Long aIdVertriebKanal
	 * @return List<BCcVertriebKanalModellSetEO>
	 */
	List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetsExistsForRfLimits(Long aIdVertriebKanal);

	/**
	 * @param aIdRFStichtag id Stichtag
	 * @param Long aIdRegion
	 * @return List<BCcgdDistriktListOfRFStichtagDistriktOTO>
	 */
	List<BCcgdDistriktListOfRFStichtagDistriktOTO> getDistriktListOfRFStichtagDistrikt(Long aIdStichtag, Long aIdRegion);

	/**
	 * @param aIdRFStichtag id Stichtag
	 * @param BCnForecastGeoTyp aGeoTyp
	 * @return BCcgdRfForecastWertIdValueOTO
	 */
	List<BCcgdRfForecastWertIdValueOTO> getRFForecastWertList(Long aIdRFStichtag, BCnForecastGeoTyp aGeoTyp, Long aId);

	/**
	 * @param aIdStichtag id Stichtag
	 * @param aIdDistrikt id distrikt
	 * @return BCcRFForecastWertEO
	 */
	List<BCcgdExisitngForecastWertForDistriktStichtagLimitOTO> getExisitngForecastWertForDistriktStichtagLimit(Long aIdStichtag);

	/**
	 * @param aId id vertriebkanal
	 * @return Vertrieb kanal
	 */
	BCcVertriebKanalEO getVertriebKanal(Long aId);

	/**
	 * @param aVertriebKanalEO insert vertriebkanal
	 * @return new Vertrieb kanal
	 */
	BCcVertriebKanalEO insertVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO);

	/**
	 * @param aVertriebKanalEO update vertreibkanal
	 */
	void updateVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO);

	/**
	 * @param aIdVertriebKanal check if Rf limit exist for Vertriebkanal
	 */
	boolean IsExistRfLimitForVertriebKanal(Long aIdVertriebKanal);

	/**
	 * @param aVertriebKanalEO  entita vertrieb kanal
	 */
	void deleteVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 */
	void deleteVertriebKanalsOverrideCopying(Integer aJahr, Integer aMonat);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of vertrieb kanal for year and month
	 */
	List<BCcVertriebKanalEO> getVertriebKanalList(int aJahr, int aMonat);

	/**
	 * @param aIdVertriebKanal id v. kanal
	 * @return list of ModellSet for Vertriebkanal
	 */
	List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetList(Long aIdVertriebKanal);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of VertriebKanalModellSet for year and monat
	 */
	List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetListForYearMonat(int aJahr, int aMonat);

	/**
	 * @return list of year for VertriebKanal is defined
	 */
	List<Integer> getVertribKanalYearList();

	/**
	 * @param aIdVertriebKanal id v. kanal
	 * @return list of Forecast Wert for Vertriebkanal
	 */
	List<BCcRFForecastWertEO> getRFForecastWertForVertriebKanal(Long aIdVertriebKanal);

	/**
	 * @param aJahr year
	 * @return list of modellset defined for RF and Year
	 */
	List<BCcModellSetEO> getModelSetListForRetailForecasting(int aJahr);

	/**
	 * @param aVertriebKanalModellSetEO insert new record of VertriebKanalModellSet
	 * @return new VertriebKanalModellSet
	 */
	BCcVertriebKanalModellSetEO insertVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO);

	/**
	 * @param aVertriebKanalModellSetEO update VertriebKanalModellSet
	 */
	void updateVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO);

	/**
	 * @param aVertriebKanalModellSetEO delete model from vertriebkanal
	 */
	void deleteVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO);

	/**
	 * @return list of all stichtage
	 */
	List<BCcRFStichtagEO> getAllStichtageList();

	/**
	 * @param aJahr year
	 * @return list of stichtag defined for Year
	 */
	List<BCcRFStichtagEO> getStichtagListForYear(int aJahr);

	/**
	 * @param aJahr year
	 * @param aMonat month
	 * @return last stichtag for year and month
	 */
	BCcRFStichtagEO getLastStichtagForYearMonth(int aJahr, int aMonat);

	/**
	 * @param aIdRFStichtag id stichtage
	 * @return stichtag
	 */
	BCcRFStichtagEO getStichtag(Long aIdRFStichtag);

	void frozeHaendlerMvzForStichTag(Long aIdRFStichtag);

	/**
	 * @return get last stichtag
	 */
	BCcRFStichtagEO getLastStichtag();

	/**
	 * @param aId
	 * @return stichtag by Id
	 */
	BCcRFStichtagEO getStichtagById(Long aId);

	/**
	 * @return list of stichtag years
	 */
	List<Integer> getStichtagYearList();

	/**
	 * @param aRFStichtagEO insert new record of stichtag
	 * @return new stichtag
	 */
	BCcRFStichtagEO insertStichtag(BCcRFStichtagEO aRFStichtagEO);

	/**
	 * @param aRFStichtagEO update RFStichtagEO
	 */
	void updateStichtag(BCcRFStichtagEO aRFStichtagEO);


	/**
	 * @param aRFStichtagDistriktEO insert new record of stichtagdistrikt
	 * @return new stichtag distrikt
	 */
	BCcRFStichtagDistriktEO insertStichtagDistrikt(BCcRFStichtagDistriktEO aRFStichtagDistriktEO);

	/**
	 * @param aRFStichtagDistriktEO update entity BCcRFStichtagDistriktEO
	 */
	void updateRFStichtagDistrikt(BCcRFStichtagDistriktEO aRFStichtagDistriktEO);

	/**
	 * @param aIdRFStichtagDistrikt id RFStichtagDistrikt
	 * @return BCcRFStichtagDistriktEO
	 */
	BCcRFStichtagDistriktEO getRFStichtagDistriktById(Long aIdRFStichtagDistrikt);

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of distrikt for stichtag
	 */
	List<BCcDistriktEO> getDistriktForStichtag(Long aIdStichtag);

	/**
	 * @return list of distrikt for stichtag
	 */
	List<BCcDistriktEO> getAllDistrikt();

	/**
	 * @param aJahr year
	 * @return list of haendlers
	 */
	List<BCcHaendlerEO> getAllActiveHaendlerForForecast(Integer aJahr, Integer aMonat, Long aIdDistrikt, boolean isMvzNotNull, Long aIdRfStichtagAbgeschlossen);

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of forecast wert or stichtag
	 */
	List<BCcRFForecastWertEO> getForecastWertForStichtag(Long aIdStichtag, Long aIdDistrikt);

	BCcRFStichtagEO getStichtagBeforeStichtag(BCcRFStichtagEO aStichtag);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of haendler mvz for year and monat
	 */
	List<BCcHaendlerMvzEO> getHaendlerMvzListForMonat(Integer aJahr, Integer aMonat, Long aIdDistrikt);

	List<BCcgdForeCastHaendlerMvzOTO> getHdlMvzListForStichtag(BCcRFStichtagEO stichtag, Long aIdDistrikt, Long aIdHaendler);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @param aIdDistrikt aIdDistrikt
	 * @return list of limit and distrikt ziele for year and monat
	 */
	List<BCcDistriktMVZEO> getDistriktMVZForYearMonat(Integer aJahr, Integer aMonat, Long aIdDistrikt);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of limit and distrikt ziele for year and monat
	 */
	List<BCcgdRfForecastWertIdValueOTO> getRegionMVZForYearMonat(Integer aJahr, Integer aMonat);

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of distrikt for stichtag
	 */
	List<BCcDistriktEO> getDistriktForStichtag4Combo(Long aIdStichtag);

	/**
	 * @param aIdStichtag id stichtag
	 * @param aIdDistrikt id distrikt
	 * @return BCcRFStichtagDistriktEO
	 */
	BCcRFStichtagDistriktEO getRFStichtagDistrikt(Long aIdStichtag, Long aIdDistrikt);


	/**
	 * @param aIdStichtag id stichtag
	 * @param aIdDistrikt id distrikt
	 * @return List<BCcRFStichtagDistriktEO>
	 */
	List<BCcRFStichtagDistriktEO> getRFStichtagDistriktOfRegionList(Long aIdStichtag, Long aIdDistrikt);

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of BCcRFStichtagDistriktEO for stichtag
	 */
	List<BCcRFStichtagDistriktEO> getRFStichtagDistriktList(Long aIdStichtag);

	/**
	 * @param aIdStichtag id stichtag
	 * @return if exist some distrikt stichtag with status not RL_ABGEGEBEN
	 */
	List<String> getDistrikNotRLAbgegebenList(Long aIdStichtag);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of haendler IST for year and monat
	 */
	List<BCcgdForecastHaendlerIstOTO> getHaenlderIstList(int aJahr, int aMonat);

	/**
	 * @param aJahr year
	 * @param aMonat month
	 * @param aIdDistrikt distrikt
	 * @return list of relevant limits for year and month per kanal and modelset
	 */
	List<BCcgdForecastErfassungDistriktLimitItemOTO> getRFLimitsForErfassung(int aJahr, int aMonat, Long aIdDistrikt);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of haendler modellSet IST for year and monat
	 */
	List<BCcgdForecastHaendlerModellSetIstOTO> getHaendlerModellSetIstList(int aJahr, int aMonat);

	/**
	 *  @param aJahr year
	 * 	@param aMonat monat
	 *  @param aIdRegion region Id
	 *  @param aIdDistrikt distrikt Id
	 *  @param aIdVertribKanalModelSetId VertribKanalModelSetId Id
	 * @return RFLimitZiel
	 */
	BCcRFLimitEO getRFLimit(int aJahr, int aMonat,Long aIdRegion,Long aIdDistrikt,Long aIdVertribKanalModelSetId);

	/**
	 * @param aRFLimitZielEO insert RFLimit
	 * @return new RFLimit
	 */
	BCcRFLimitEO insertRFLimit(BCcRFLimitEO aRFLimitZielEO);

	/**
	 * @param aRFLimitZielEO update RFLimit
	 */
	void updateRFLimit(BCcRFLimitEO aRFLimitZielEO);

	/**
	 * @param aRFLimitZielEO  entita RFLimit
	 */
	void deleteRFLimit(BCcRFLimitEO aRFLimitZielEO);

	/**
	 * @param aDistriktMVZEO insert DistriktMVZ
	 * @return new DistriktMVZ
	 */
	BCcDistriktMVZEO insertDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO);

	/**
	 * @param aDistriktMVZEO update RFDistriktMVZ
	 */
	void updateDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO);

	/**
	 * @param aDistriktMVZEO  entita RFDistriktMVZ
	 */
	void deleteDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO);

	/**
	 * @param aJahr year
	 * @param aMonat monat
	 * @return list of Limit for year and month
	 */
	List<BCcRFLimitEO> getRFLimitList(int aJahr, int aMonat);

	/**
	 * @param aDistrikt distrikt
	 * @param aJahr year
	 * @param aMonat monat
	 * @return  DistriktMVZ for year and month and DistriktId
	 */
	BCcDistriktMVZEO getRFDistriktMVZ(Long aDistrikt,int aJahr, BCnMonat aMonat);

	/**
	 * @param aJahr year
	 * @param aMonat month
	 * @return DistriktZiel for year and 'month'
	 */
	List<BCcDistriktMVZEO> getAllDistriktForZiel(Integer aJahr,Integer aMonat);

	/**
	 * @param aJahr year
	 * @param aMonat month
	 * @return true if exist some vertrieb kanal for year and 'month'
	 */
	Boolean getExistVetriebKanaleForYearMonat(Integer aJahr, Integer aMonat);

	/**
	 * @param aJahr year
	 * @param aMonat month
	 * @return true if exist some forecast data for year and 'month'
	 */
	Boolean getExistForecastWertForYearMonat(Integer aJahr, Integer aMonat);

	/**
	 * @param aRFForecastWertEO insert RFForecastWert
	 * @return new RFForecastWert
	 */
	BCcRFForecastWertEO insertRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO);

	/**
	 * @param aRFForecastWertEO update RFForecastWert
	 */
	void updateRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO);

	/**
	* @param aRFForecastWertEO entita RFLimitZiel
	*/
	void deleteRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO);

	/**
	 * @param aId id RFForecastWert
	 * @return BCcRFForecastWertEO
	 */
	BCcRFForecastWertEO getRFForecastWert(Long aId);

	/**
	 * @param aIdRFStichtagDistrikt id rf_stichtag_distrikt
	 * @param aIdHaedler id haendler
	 * @return list of forecast value for haendler and stichtag
	 */
	List<BCcRFForecastWertEO> getForecastWertForDistrikt(Long aIdRFStichtagDistrikt, Long aIdHaedler, Long idRFHaendlerDistrictZiel);
	/**
	 * @return list of limitziel years
	 */

	List<Integer> getLimitZielYearList();
	/**
	 * @return last VertibalKanal
	 */
	BCcVertriebKanalEO getLastVertibalKanal();


	/**
	 * @param aNutzungTyp  NutzungTyp
	 * @return list of ModellSet value
	 */
	List<BCcModellSetEO> getModelSetByNutzungTyp(String aNutzungTyp);

	/**
	 * @param aProgramCode  ProgramCode
	 * @return BCcDokumentEO
	 */
	BCcDokumentEO getTemplateByProgramCode(String aProgramCode);
}
