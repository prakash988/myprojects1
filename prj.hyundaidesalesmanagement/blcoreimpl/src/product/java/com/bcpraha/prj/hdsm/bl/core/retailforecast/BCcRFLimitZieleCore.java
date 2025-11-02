package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcDistriktMVZEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFLimitEO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonIntAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonIntAndStringOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcVertriebKanalEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcVertriebKanalModellSetEO;

/**
 * <p>
 * Title: {@link BCcRFLimitZieleCore}
 * </p>
 * <p>
 * Description: BCcRetailForecastCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 14:24
 */
@Service
public class BCcRFLimitZieleCore implements BCiRFLimitZieleCore {

	@Autowired
	private BCiRetailForecastDAO retailForecastDAO;

	@Autowired
	private BCiRetailForecastSecurityResolver forecastSecurityResolver;

	@Autowired
	private BCiRegionDistrictDAO regionDistrictDAO;

	@Override
	public BCiRFLimitAndZielOTO getRFLimitAndZiel(BCiRFLimitAndZielParamsITO aParams, BCiSessionBenutzer aSessionBenutzer) {
		int aJahr = aParams.getJahr();
		int aMonat = aParams.getMonat().getIdMonat();

		var rFlimitListEO = retailForecastDAO.getRFLimitList(aJahr, aMonat);
		var rFDistriktZielList = retailForecastDAO.getAllDistriktForZiel(aJahr, aMonat);
		var regionEOList = regionDistrictDAO.getAvailableRegionList();
		var distriktEOList = retailForecastDAO.getAllDistrikt();
		var haendlerEOList = retailForecastDAO.getAllActiveHaendlerForForecast(aJahr, aMonat,null, false, null); // re-using method from forcast
		var modellSetEOList = retailForecastDAO.getModelSetListForRetailForecasting(aJahr);
		var haendlerMVZEOList = retailForecastDAO.getHaendlerMvzListForMonat(aJahr, aMonat, null);

		var vertriebKanalEOList = retailForecastDAO.getVertriebKanalList(aJahr, aMonat);
		vertriebKanalEOList = vertriebKanalEOList.stream().filter(x -> x.getTyp().equals(BCnVertriebKanalTyp.OPTIONAL)).collect(Collectors.toList());
		var vertriebKanalModellSetEOList = retailForecastDAO.getVertriebKanalModellSetListForYearMonat(aJahr, aMonat);

		if (modellSetEOList.isEmpty()) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.MODELSET_NOT_DEFINED_MODEL_SET_IS_NOT_DEFINED_),null);
		}
		//else if (vertriebKanalEOList.isEmpty()) {
		//			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.VERTRIB_KANAL_NOT_DEFINED_VERTRIEB_KANAL_IS_NOT_DEFINED_),null);
		//		}
		else if (vertriebKanalModellSetEOList.isEmpty()) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.VERTRIB_KANAL_MODELL_SET_NOT_DEFINED_VERTRIEB_KANAL_MODELL_),null);
		}
		/* REGION VALUES */
		List<BCiLimitZielItemOTO> regionValuesList = new ArrayList<>();
		int distriktZielForGesamt = 0;

		for (var regionEO : regionEOList) {
			var regionDistriktEOList = distriktEOList.stream()
					.filter(d -> d.getIdRegion().equals(regionEO.getIdRegion()))
					.collect(Collectors.toList());

			//-------------------//
			/* DISTRIKT VALUES */
			//-------------------//
			var distriktZielForRegion = 0;
			List<BCiLimitZielItemOTO> distriktValuesList = new ArrayList<>();
			for (var distriktEO : regionDistriktEOList) {
				var distriktHaendlerEOList = haendlerEOList.stream()
						.filter(h -> h.getDistrictId().equals(distriktEO.getIdDistrikt()))
						.collect(Collectors.toList());

				var distriktMVZ = rFDistriktZielList.stream().filter(d -> d.getIdDistrikt().equals(distriktEO.getIdDistrikt())).findFirst();
				var distriktZiel = distriktMVZ.map(BCcDistriktMVZEO::getMvz).orElse(0);
				var zielId = distriktMVZ.map(BCcDistriktMVZEO::getIdDistriktMVZ).orElse(null);
				distriktZielForRegion += distriktZiel;
				//-------------------//
				/* HAENDLER VALUES */
				//-------------------//
				List<BCiLimitZielItemOTO> haendlerValueList = new ArrayList<>();
				for (var haendlerEO : distriktHaendlerEOList) {
					haendlerValueList.add(getLimitHaendlerValue(haendlerEO, haendlerMVZEOList));
				}
				/* END HAENDLER VALUES */

				distriktValuesList.add(getLimitDistriktValue(
						distriktEO,
						distriktZiel,
						zielId,
						rFlimitListEO,
						modellSetEOList,
						haendlerValueList,
						vertriebKanalEOList,
						vertriebKanalModellSetEOList));
			}
			/* END DISTRIKT VALUES */
			distriktZielForGesamt += distriktZielForRegion;
			// add to list
			regionValuesList.add(getLimitRegionValue(regionEO,
					distriktZielForRegion,
					rFlimitListEO,
					vertriebKanalEOList,
					distriktValuesList,
					modellSetEOList,
					vertriebKanalModellSetEOList));
		}
		/* GESAMT VALUES */
		BCiRFLimitAndZielOTO gesamtValue = getLimitGesamtValue(
				regionValuesList,
				distriktZielForGesamt,
				rFlimitListEO,
				modellSetEOList,
				vertriebKanalEOList,
				vertriebKanalModellSetEOList,
				aSessionBenutzer);
		return gesamtValue;
	}

	@Override
	public List<BCcRFLimitEO> getRFLimitZielList(int aJahr, int aMonat) {
		return retailForecastDAO.getRFLimitList(aJahr, aMonat);
	}

	@Override
	public void modifyRFLimitZielList(BCiRFLimitAndZielITO aItemToProcess) {

		if(aItemToProcess.getLimitList() != null)
		for (var limit : aItemToProcess.getLimitList()) {
			var vkmList = retailForecastDAO.getVertriebKanalModellSetListForYearMonat(aItemToProcess.getJahr(), aItemToProcess.getMonat().getIdMonat());

			for (var model : limit.getLimitModelSet()) {
				var vkm = getVertriebKanalModelSet(vkmList, limit.getIdVertriebKanal(), model.getModellSetId());
				if (vkm.isEmpty()) {
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.UNKNOWN_VERTRIEB_KANAL_MODELSET),null);
				}
				var IdVertriebKanalModelSet = vkm.get().getIdVertriebKanalModellSet();
				var rfL = retailForecastDAO.getRFLimit(
						aItemToProcess.getJahr(),
						aItemToProcess.getMonat().getIdMonat(),
						limit.getIdRegion(),
						limit.getIdDistrikt(),
						IdVertriebKanalModelSet);

				if(rfL == null && model.getWert() != null){
					var ItemToInsert = fillRFLimitZielEOFromITO(new BCcRFLimitEO(),
							limit,
							IdVertriebKanalModelSet,
							model.getWert());
					retailForecastDAO.insertRFLimit(ItemToInsert);

				}
				else if(rfL != null){
					if(model.getWert() == null) retailForecastDAO.deleteRFLimit(rfL);
					else{
						var ItemToUpdate = fillRFLimitZielEOFromITO(rfL, limit, IdVertriebKanalModelSet, model.getWert());
						retailForecastDAO.updateRFLimit(ItemToUpdate);
					}
				}
			}
		}

		if(aItemToProcess.getDistriktMvzList() != null)
		for (var distriktMvz : aItemToProcess.getDistriktMvzList()) {
			var dMvz = retailForecastDAO.getRFDistriktMVZ(distriktMvz.getIdDistrikt(), aItemToProcess.getJahr(), aItemToProcess.getMonat());

			if(dMvz == null && distriktMvz.getMvz() != null){
				var ItemToInsert = fillDistriktMVZEOFromITO(new BCcDistriktMVZEO(),
						distriktMvz,
						aItemToProcess.getJahr(),
						aItemToProcess.getMonat());
				retailForecastDAO.insertDistriktMVZ(ItemToInsert);
			}
			else if (dMvz != null){
				if(distriktMvz.getMvz() == null) retailForecastDAO.deleteDistriktMVZ(dMvz);
				else{
					var ItemToUpdate = fillDistriktMVZEOFromITO(dMvz, distriktMvz, aItemToProcess.getJahr(), aItemToProcess.getMonat());
					retailForecastDAO.updateDistriktMVZ(ItemToUpdate);
				}
			}

		}

	}

	@Override
	public List<Integer> getLimitZielFilterDataYearList4Combo() {
		var result = this.getLimitZielFilterData();

		List<Integer> listYear = new ArrayList<>();

		for (var year : result.getYearList()) {
			listYear.add(year.getJahr());
		}

		return listYear;

	}

	@Override
	public BCiRFLimitAndZielParamsOTO getDefaultRFLimitAndZielParams() {
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());

		var defaultYear = cal.get(Calendar.MONTH) == Calendar.DECEMBER ? cal.get(Calendar.YEAR) + 1 : cal.get(Calendar.YEAR);
		var defaultMonth = cal.get(Calendar.MONTH) == Calendar.DECEMBER ?  BCnMonat.JANUAR.getIdMonat() : cal.get(Calendar.MONTH) + 2 ;

		BCcgdRFLimitAndZielParamsOTO defaultParam = new BCcgdRFLimitAndZielParamsOTO();
		defaultParam.setJahr(defaultYear);

		defaultParam.setMonat(BCnMonat.findItemByMonatId(defaultMonth));

		return defaultParam;
	}

	@Override
	public BCiLimitZielFilterDataOTO getLimitZielFilterData() {
		var limitziel = retailForecastDAO.getLastVertibalKanal();
		var limitzielYearList = retailForecastDAO.getLimitZielYearList();
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());

		BCcgdLimitZielFilterDataOTO result = new BCcgdLimitZielFilterDataOTO();
		BCiRFLimitAndZielParamsOTO defaultParam = getDefaultRFLimitAndZielParams();
		result.setDefaultMonat(defaultParam.getMonat());
		result.setDefaultYear(defaultParam.getJahr());

		List<BCiLimitZielYearOTO> yearList = new ArrayList<>();
		var currentYear = cal.get(Calendar.YEAR);
		var currentMonth = cal.get(Calendar.MONTH);

		if (limitzielYearList.size() == 0) {
			BCcgdLimitZielYearOTO yearOTO = new BCcgdLimitZielYearOTO();
			yearOTO.setJahr(currentYear);
			yearOTO.setMaxMonat(currentMonth == Calendar.DECEMBER ? 12 : currentMonth + 1);
			yearList.add(yearOTO);
			if (currentMonth == Calendar.DECEMBER) {
				BCcgdLimitZielYearOTO yearNextOTO = new BCcgdLimitZielYearOTO();
				yearNextOTO.setJahr(currentYear + 1);
				yearNextOTO.setMaxMonat(1);
				yearList.add(yearNextOTO);
			}

		}
		else {
			for (Integer year : limitzielYearList) {
				BCcgdLimitZielYearOTO yearOTO = new BCcgdLimitZielYearOTO();
				yearOTO.setJahr(year);
				// if previous year max monat will be 12, if currentyear monat will be current monat (+1), if next year monat will be january
				yearOTO.setMaxMonat((year < currentYear || (year == currentYear && currentMonth == Calendar.DECEMBER))
						? 12
						: year == currentYear
								? (currentMonth + 1) + 1
								: 1);
				yearList.add(yearOTO);
			}

			var existNextYear = limitzielYearList.stream().filter(y -> y == (currentYear + 1)).count();
			if (existNextYear == 0 && cal.get(Calendar.MONTH) == Calendar.DECEMBER) {
				BCcgdLimitZielYearOTO yearNextOTO = new BCcgdLimitZielYearOTO();
				yearNextOTO.setJahr(currentYear + 1);
				yearNextOTO.setMaxMonat(1);
				yearList.add(yearNextOTO);
			}

		}

		result.setYearList(yearList);

		return result;

	}

	@Override
	public List<BCnMonat> getLimitZielFilterDataMonthList4Combo(int aJahr) {
		var result = this.getLimitZielFilterData();

		var year = result.getYearList().stream().filter(y -> y.getJahr().equals(aJahr)).findFirst();
		List<BCnMonat> listMonth = new ArrayList<>();

		if (!year.isPresent()) {
			return listMonth;
		}

		for (var i = 0; i < year.get().getMaxMonat(); i++) {
			var monthId = i + 1;
			listMonth.add(BCnMonat.findItemByMonatId(monthId));
		}

		return listMonth;
	}

	//-----------------//
	/* PRIVATE METHOD */
	//-----------------//

	private Optional<BCcVertriebKanalModellSetEO> getVertriebKanalModelSet(
			List<BCcVertriebKanalModellSetEO> aVKModelSetList,
			Long aVertibKanalId,
			Long aModelSetId) {
		var vkm = aVKModelSetList.stream().filter(v -> v.getIdVertriebKanal().equals(aVertibKanalId)
				&& v.getIdModellSet().equals(aModelSetId)).findFirst();
		return vkm;
	}

	private List<BCiLimitZielItemOTO> getVertriebKanalForRegion(
			BCcRegionEO aRegionEO, List<BCcRFLimitEO> aRFLimitEOList, List<BCcVertriebKanalEO> aVertriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCcVertriebKanalModellSetEO> aVertriebKanalModellSetEOList) {

		List<BCiLimitZielItemOTO> limitKanalList = new ArrayList<>();
		for (BCcVertriebKanalEO vk : aVertriebKanalEOList) {
			var limitKanal = new BCcgdLimitZielItemOTO();

			limitKanal.setIdItem(vk.getIdVertriebKanal());
			limitKanal.setName(vk.getName());
			limitKanal.setLimitZielMark(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
			limitKanal.setLeaf(true);
			limitKanal.setExpanded(false);
			limitKanal.setDistriktZiel(null);
			limitKanal.setHaendlerZiel(null);
			limitKanal.setChildren(null);
			Map<Long, BCiLimitModelSetOTO> modelSet = new HashMap<>();
			for (BCcModellSetEO modelSetEO : aModellSetEOList) {
				BCcgdLimitModelSetOTO ms = new BCcgdLimitModelSetOTO();
				ms.setIdModellSet(modelSetEO.getId());
				ms.setIsAvailableForVetriebKanal(false);
				var vkms = aVertriebKanalModellSetEOList.stream().filter(x -> x.getIdVertriebKanal().equals(vk.getIdVertriebKanal())
						&& x.getIdModellSet().equals(modelSetEO.getId())
				).findFirst();
				if (vkms.isPresent()) {
					ms.setIsAvailableForVetriebKanal(true);
					var rflz = aRFLimitEOList.stream().filter(x -> x.getIdDistrikt() == null && x.getIdVertriebKanalModelSet() != null
							&& x.getIdRegion() != null
							&& x.getIdRegion().equals(aRegionEO.getIdRegion())
							&& x.getIdVertriebKanalModelSet().equals(vkms.get().getIdVertriebKanalModellSet())).findFirst();

					if (rflz.isPresent()) {
						var wert = rflz.get().getWert();
						//ms.setWert(wert == 0 ? null : wert);
						ms.setWert(wert);
					}
					else
						ms.setWert(null);
				}
				else
					ms.setWert(null);

				modelSet.put(ms.getIdModellSet(), ms);
			}
			limitKanal.setModelSetList(modelSet);
			limitKanal.setIsDistriktZielEditable(true);
			limitKanal.setIsHaendlerZielEditable(false);
			limitKanalList.add(limitKanal);
		}

		return limitKanalList;

	}

	private BCcgdLimitZielItemOTO getLimitRegionValue(
			BCcRegionEO aRegionEO, int idistriktZielForRegion, List<BCcRFLimitEO> aRFLimitEOList, List<BCcVertriebKanalEO> aVertriebKanalEOList,
			List<BCiLimitZielItemOTO> aDistriktValuesList, List<BCcModellSetEO> aModellSetEOList,
			List<BCcVertriebKanalModellSetEO> aVertriebKanalModellSetEOList) {
		BCcgdLimitZielItemOTO item = new BCcgdLimitZielItemOTO();
		item.setIdItem(aRegionEO.getIdRegion());
		item.setName(aRegionEO.getName());
		item.setLimitZielMark(BCnForecastWertNodeTyp.REGION);
		item.setLeaf(false);
		item.setExpanded(false);

		item.setDistriktZiel(idistriktZielForRegion);
		item.setIsDistriktZielEditable(true);
		item.setHaendlerZiel(getLimitHaendlerZiel(aDistriktValuesList));
		item.setIsHaendlerZielEditable(false);
		List<BCiLimitZielItemOTO> childrenList = new ArrayList<>();
		var kanalListForRegion = getVertriebKanalForRegion(aRegionEO,
				aRFLimitEOList,
				aVertriebKanalEOList,
				aModellSetEOList,
				aVertriebKanalModellSetEOList);
		childrenList.addAll(kanalListForRegion);
		childrenList.addAll(aDistriktValuesList);
		item.setChildren(childrenList);
		item.setModelSetList(null);
		//item.setModelSetList(getModelSetFromKanalList(kanalListForRegion, aModellSetEOList));
		return item;

	}

	private BCiRFLimitAndZielOTO getLimitGesamtValue(
			List<BCiLimitZielItemOTO> regionValuesList, int distriktZielForGesamt,
			List<BCcRFLimitEO> aRFLimitEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCcVertriebKanalEO> aVertriebKanalEOList,
			List<BCcVertriebKanalModellSetEO> aVertriebKanalModelSetList,
			BCiSessionBenutzer aSessionBenutzer
	) {
		BCcgdRFLimitAndZielOTO gesamt = new BCcgdRFLimitAndZielOTO();
		List<BCiLimitZielItemOTO> gesamtData = new ArrayList<>();
		var item = new BCcgdLimitZielItemOTO();
		item.setIdItem(null);
		item.setLimitZielMark(BCnForecastWertNodeTyp.GESAMT);
		item.setName(BCrgHDSMBundle.HANDLERNETZ_GESAMT.getName());
		item.setDistriktZiel(distriktZielForGesamt);
		item.setIsDistriktZielEditable(false);
		List<BCiLimitZielItemOTO> childrenList = new ArrayList<>();
		var kanalListForgesamt = getkanalForGesamt(aRFLimitEOList, aVertriebKanalEOList, aModellSetEOList, aVertriebKanalModelSetList);
		childrenList.addAll(kanalListForgesamt);
		childrenList.addAll(regionValuesList);
		item.setChildren(childrenList);
		item.setExpanded(true);
		item.setLeaf(false);
		//item.setModelSetList(getModelListFromVertiebKanalList(kanalListForgesamt, aModellSetEOList, regionValuesList));
		item.setModelSetList(null);
		item.setHaendlerZiel(getLimitHaendlerZiel(regionValuesList));
		item.setIsHaendlerZielEditable(false);
		gesamtData.add(item);
		gesamt.setData(gesamtData);
		gesamt.setModellSetList(getRFModellSetList(aModellSetEOList));
		gesamt.setLimitViewPermission(forecastSecurityResolver.resolveRFLimitZielViewingPermissionLevel(aSessionBenutzer));
		gesamt.setLimitModifyPermission(forecastSecurityResolver.resolveRFLimitZielModifingPermissionLevel(aSessionBenutzer));
		return gesamt;

	}

	private List<BCiLimitZielModellSetOTO> getRFModellSetList(List<BCcModellSetEO> aModellSetEOList) {
		List<BCiLimitZielModellSetOTO> modellSetList = new ArrayList<>();

		for (var modellSetEO : aModellSetEOList) {
			BCcgdLimitZielModellSetOTO modellSetWertOTO = new BCcgdLimitZielModellSetOTO();
			modellSetWertOTO.setIdModellSet(modellSetEO.getId());
			modellSetWertOTO.setModellSetName(modellSetEO.getName());
			modellSetList.add(modellSetWertOTO);
		}

		return modellSetList;
	}

	private List<BCiLimitZielItemOTO> getkanalForGesamt(
			List<BCcRFLimitEO> aRFLimitEOList, List<BCcVertriebKanalEO> aVertriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList, List<BCcVertriebKanalModellSetEO> aVertriebKanalModelSetList) {
		var gesamtLimitZielEOList = aRFLimitEOList.stream().filter(x ->
				x.getIdRegion() == null && x.getIdDistrikt() == null && x.getIdVertriebKanalModelSet() != null)
				.collect(Collectors.toList());
		List<BCiLimitZielItemOTO> kList = new ArrayList();
		for (BCcVertriebKanalEO kanalEO : aVertriebKanalEOList) {
			var kanalValue = new BCcgdLimitZielItemOTO();
			kanalValue.setIdItem(kanalEO.getIdVertriebKanal());
			kanalValue.setName(kanalEO.getName());
			kanalValue.setLeaf(true);
			kanalValue.setExpanded(false);
			kanalValue.setLimitZielMark(BCnForecastWertNodeTyp.VERTRIEB_KANAL);

			kanalValue.setChildren(null);
			Map<Long, BCiLimitModelSetOTO> msList = new HashMap<>();
			for (var ms : aModellSetEOList) {
				var modelSet = new BCcgdLimitModelSetOTO();
				modelSet.setIdModellSet(ms.getId());

				var kanalModelSet = aVertriebKanalModelSetList.stream()
						.filter(x -> x.getIdVertriebKanal().equals(kanalEO.getIdVertriebKanal()) && x.getIdModellSet().equals(ms.getId()))
						.findFirst();
				modelSet.setIsAvailableForVetriebKanal(false);
				if (kanalModelSet.isPresent()) {
					modelSet.setIsAvailableForVetriebKanal(true);
					var res = gesamtLimitZielEOList.stream().filter(x -> x.getIdVertriebKanalModelSet()
							.equals(kanalModelSet.get().getIdVertriebKanalModellSet())).findFirst();
					if (res.isPresent()) {
						var wert = res.get().getWert();
						//modelSet.setWert(wert == 0 ? null : wert);
						modelSet.setWert(wert);
					}
					else
						modelSet.setWert(null);
				}
				else
					modelSet.setWert(null);

				msList.put(modelSet.getIdModellSet(), modelSet);

			}
			kanalValue.setModelSetList(msList);
			kanalValue.setDistriktZiel(null);
			kanalValue.setHaendlerZiel(null);
			kanalValue.setIsDistriktZielEditable(false);
			kanalValue.setIsHaendlerZielEditable(false);
			kList.add(kanalValue);
		}

		return kList;

	}

	private Map<Long, BCiLimitModelSetOTO> getModelListFromVertiebKanalList(
			List<BCiLimitZielItemOTO> aLimitKanalList,
			List<BCcModellSetEO> aModellSetEOList, List<BCiLimitZielItemOTO> aRegionValueList) {
		Map<Long, BCiLimitModelSetOTO> modelSet = new HashMap<>();
		for (BCcModellSetEO modelSetEO : aModellSetEOList) {
			BCcgdLimitModelSetOTO ms = new BCcgdLimitModelSetOTO();
			ms.setIdModellSet(modelSetEO.getId());

			ms.setIsAvailableForVetriebKanal(false);
			Integer wertValue = 0;
			for (BCiLimitZielItemOTO kanalVal : aLimitKanalList) {
				for (Map.Entry<Long, BCiLimitModelSetOTO> set : kanalVal.getModelSetList().entrySet()) {
					var mod = set.getValue();
					if (mod.getIdModellSet() == modelSetEO.getId()) {
						if (mod.getWert() != null) {
							wertValue += mod.getWert();
						}
						//ms.setIsAvailableForVetriebKanal(false);
					}
				}
			}
			var wert = wertValue + getTotalForModelFromRegion(aRegionValueList, modelSetEO);
			ms.setWert(wert == 0 ? null : wert );
			modelSet.put(ms.getIdModellSet(), ms);
		}
		return modelSet;
	}

	private Integer getTotalForModelFromRegion(List<BCiLimitZielItemOTO> aRegionValueList, BCcModellSetEO aModellSetEO) {

		Integer count = 0;
		for (var region : aRegionValueList) {
			for (BCiLimitZielItemOTO dist : region.getChildren()) {
				if (dist.getLimitZielMark().equals(BCnForecastWertNodeTyp.DISTRIKT)) {
					var m = dist.getModelSetList().entrySet().stream().filter(x -> x.getValue().getIdModellSet().equals(aModellSetEO.getId())).findFirst();
					if (m.isPresent())
						count += m.get().getValue().getWert();
				}
			}
		}
		return count;
	}

	private BCcgdLimitZielItemOTO getLimitKanalValue(
			BCcDistriktEO aDistriktEO, BCcVertriebKanalEO kanalEO, List<BCcVertriebKanalModellSetEO> aVertriebKanalModelSetList,
			List<BCcRFLimitEO> aRFLimitEOList, List<BCcModellSetEO> aModellSetEOList) {

		BCcgdLimitZielItemOTO kanalValue = new BCcgdLimitZielItemOTO();
		kanalValue.setName(kanalEO.getName());
		kanalValue.setLimitZielMark(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
		kanalValue.setChildren(null);
		kanalValue.setDistriktZiel(null);
		kanalValue.setHaendlerZiel(null);
		kanalValue.setIsDistriktZielEditable(false);
		kanalValue.setIsHaendlerZielEditable(false);
		kanalValue.setIdItem(kanalEO.getIdVertriebKanal());
		kanalValue.setLeaf(true);
		kanalValue.setExpanded(false);
		var VKMSForKanal = aVertriebKanalModelSetList.stream()
				.filter(x -> x.getIdVertriebKanal().equals(kanalEO.getIdVertriebKanal()))
				.collect(Collectors.toList());

		var limitForKanal = aRFLimitEOList.stream()
				.filter(x -> VKMSForKanal.stream().
						filter(k -> k.getIdVertriebKanalModellSet().
								equals(x.getIdVertriebKanalModelSet())).count() > 0)
				.collect(Collectors.toList());
		kanalValue.setModelSetList(getLimitModellSetList(aDistriktEO, aModellSetEOList, VKMSForKanal, limitForKanal));
		return kanalValue;

	}

	private Map<Long, BCiLimitModelSetOTO> getLimitModellSetList(
			BCcDistriktEO aDistriktEO, List<BCcModellSetEO> aModellSetEOList, List<BCcVertriebKanalModellSetEO> aVertriebKanalModelSetList,
			List<BCcRFLimitEO> aRFLimitList) {
		Map<Long, BCiLimitModelSetOTO> modellSetList = new HashMap<>();

		for (var modellSetEO : aModellSetEOList) {
			BCcgdLimitModelSetOTO modellSetWertOTO = new BCcgdLimitModelSetOTO();
			modellSetWertOTO.setIdModellSet(modellSetEO.getId());

			var VKMSForModelSet = aVertriebKanalModelSetList.stream()
					.filter(x -> x.getIdModellSet().equals(modellSetEO.getId())).collect(Collectors.toList());
			modellSetWertOTO.setIsAvailableForVetriebKanal(false);
			if (!VKMSForModelSet.isEmpty()) {
				modellSetWertOTO.setIsAvailableForVetriebKanal(true);
				var limitZielForModel = aRFLimitList.stream()
						.filter(x -> x.getIdDistrikt() != null && x.getIdDistrikt() == aDistriktEO.getIdDistrikt().intValue() && x.getIdVertriebKanalModelSet().equals(VKMSForModelSet.get(0).getIdVertriebKanalModellSet()))
						.collect(Collectors.toList());
				if (limitZielForModel.isEmpty())
					modellSetWertOTO.setWert(null);
				else
					modellSetWertOTO.setWert(getWertForModellSetFromRFLimitZielList(limitZielForModel));
			}
			else
				modellSetWertOTO.setWert(null);

			modellSetList.put(modellSetWertOTO.getIdModellSet(), modellSetWertOTO);
		}

		return modellSetList;
	}

	private Integer getWertForModellSetFromRFLimitZielList(List<BCcRFLimitEO> aRFLimitList) {
		Integer count = 0;
		for (var vk : aRFLimitList) {
			if(vk.getWert() != null)
					count = count + vk.getWert();
		}
		return count;
	}

	private BCcgdLimitZielItemOTO getLimitDistriktValue(
			BCcDistriktEO aDistriktEO, int distriktZiel, Long aZielId, List<BCcRFLimitEO> aRFLimitEOList,
			List<BCcModellSetEO> aModellSetEOList, List<BCiLimitZielItemOTO> aHaendlerValueList,
			List<BCcVertriebKanalEO> vertriebKanalEOList, List<BCcVertriebKanalModellSetEO> vertriebKanalModellSetEOList) {

		BCcgdLimitZielItemOTO item = new BCcgdLimitZielItemOTO();
		List<BCiLimitZielItemOTO> kanalValueList = new ArrayList<>();

		for (BCcVertriebKanalEO kanalEO : vertriebKanalEOList) {

			kanalValueList.add(getLimitKanalValue(aDistriktEO, kanalEO, vertriebKanalModellSetEOList, aRFLimitEOList, aModellSetEOList));
		}
		item.setIdItem(aDistriktEO.getIdDistrikt());
		item.setName(BCrgHDSMBundle.DISTRIKT.getName() + " " + aDistriktEO.getCodeName());
		item.setLimitZielMark(BCnForecastWertNodeTyp.DISTRIKT);
		item.setExpanded(false);
		item.setDistriktZiel(distriktZiel);
		item.setHaendlerZiel(getLimitHaendlerZiel(aHaendlerValueList));
		//item.setModelSetList(getModelSetFromKanalList(kanalValueList, aModellSetEOList));
		item.setModelSetList(null);
		List<BCiLimitZielItemOTO> childernList = new ArrayList<>();
		childernList.addAll(kanalValueList);
		item.setChildren(childernList);
		item.setLeaf(childernList.size() == 0);
		item.setIsDistriktZielEditable(true);
		item.setIsHaendlerZielEditable(false);
		return item;

	}

	private Map<Long, BCiLimitModelSetOTO> getModelSetFromKanalList(
			List<BCiLimitZielItemOTO> aKanalValueList,
			List<BCcModellSetEO> aModellSetEOList) {

		Map<Long, BCiLimitModelSetOTO> modelSet = new HashMap<>();

		for (BCcModellSetEO modelSetEO : aModellSetEOList) {
			BCcgdLimitModelSetOTO ms = new BCcgdLimitModelSetOTO();
			ms.setIdModellSet(modelSetEO.getId());
			ms.setIsAvailableForVetriebKanal(false);
			Integer wertValue = 0;
			for (BCiLimitZielItemOTO kanal : aKanalValueList) {
				for (Map.Entry<Long, BCiLimitModelSetOTO> set : kanal.getModelSetList().entrySet()) {
					var mod = set.getValue();

					if (mod.getIdModellSet() == modelSetEO.getId()) {
						if (mod.getWert() != null) {
							wertValue += mod.getWert();
						}
						//ms.setIsAvailableForVetriebKanal(true);
					}
				}
			}
			ms.setWert(wertValue == 0 ? null : wertValue);
			modelSet.put(ms.getIdModellSet(), ms);
		}
		return modelSet;
	}

	private BCcgdLimitZielItemOTO getLimitHaendlerValue(
			BCcHaendlerEO aHaendlerEO,
			List<BCcHaendlerMvzEO> aHaendlerMvzEOList) {

		BCcgdLimitZielItemOTO item = new BCcgdLimitZielItemOTO();

		item.setIdItem(null);
		item.setName(null);
		item.setLimitZielMark(BCnForecastWertNodeTyp.HAENDLER);
		item.setLeaf(false);
		item.setExpanded(false);
		item.setDistriktZiel(null);
		var mvz = aHaendlerMvzEOList.stream().filter(m -> m.getIdHaendler().equals(aHaendlerEO.getIdHaendler())).findFirst();
		item.setHaendlerZiel((mvz != null && mvz.isPresent()) ? mvz.get().getMvz(): 0);
		item.setModelSetList(null);
		item.setChildren(null);
		item.setIsDistriktZielEditable(false);
		item.setIsHaendlerZielEditable(false);

		return item;

	}

	private Integer getLimitHaendlerZiel(List<BCiLimitZielItemOTO> aWertValuesList) {
		Integer count = 0;
		for (var wert : aWertValuesList) {
			count += (wert.getHaendlerZiel() != null ? wert.getHaendlerZiel() : 0);
		}

		return count;
	}

	private BCcRFLimitEO fillRFLimitZielEOFromITO(
			BCcRFLimitEO aRFLimitEO,
			BCiRFLimitItemITO aLimit,
			Long aVertriebKanalModelSetId,
			Integer aWert) {
		if (aRFLimitEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.UNKNOWN_RFLIMIT),null);
		}

		aRFLimitEO.setIdRFLimit(aRFLimitEO.getIdRFLimit());
		aRFLimitEO.setIdDistrikt(aLimit.getIdDistrikt());
		aRFLimitEO.setIdRegion(aLimit.getIdRegion());
		aRFLimitEO.setIdVertriebKanalModelSet(aVertriebKanalModelSetId);
		aRFLimitEO.setWert(aWert == null ? 0 : aWert);

		return aRFLimitEO;
	}

	private BCcDistriktMVZEO fillDistriktMVZEOFromITO(
			BCcDistriktMVZEO aDistriktMVZEO,
			BCiDistrictMVZItemITO aDistrictMvz,
			Integer aJahr,
			BCnMonat aMonat) {
		if (aDistriktMVZEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.UNKNOWN_RFDISTRIKTMVZ),null);
		}
		aDistriktMVZEO.setIdDistriktMVZ(aDistriktMVZEO.getIdDistriktMVZ());
		aDistriktMVZEO.setIdDistrikt(aDistrictMvz.getIdDistrikt());
		aDistriktMVZEO.setJahr(aJahr);
		aDistriktMVZEO.setMonat(aMonat.getIdMonat());
		aDistriktMVZEO.setMvz(aDistrictMvz.getMvz());
		return aDistriktMVZEO;
	}

	public static String theMonth(int month) {
		String[] monthNames = {
				BCnMonat.JANUAR.getText(),
				BCnMonat.FEBRUAR.getText(),
				BCnMonat.MAERZ.getText(),
				BCnMonat.APRIL.getText(),
				BCnMonat.MAI.getText(),
				BCnMonat.JUNI.getText(),
				BCnMonat.JULI.getText(),
				BCnMonat.AUGUST.getText(),
				BCnMonat.SEPTEMBER.getText(),
				BCnMonat.OKTOBER.getText(),
				BCnMonat.NOVEMBER.getText(),
				BCnMonat.DEZEMBER.getText()
		};
		return monthNames[month];
	}
}
