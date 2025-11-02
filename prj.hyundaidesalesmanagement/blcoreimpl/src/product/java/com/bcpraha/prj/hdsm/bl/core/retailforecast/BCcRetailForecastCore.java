package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.*;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.*;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xmlsoap.schemas.soap.encoding.Int;

import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCcRetailForecastCore}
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
public class BCcRetailForecastCore implements BCiRetailForecastCore {

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiRetailForecastDAO retailForecastDAO;

	@Autowired
	private BCiRegionDistrictDAO regionDistrictDAO;

	@Autowired
	private BCiRetailForecastSecurityResolver forecastSecurityResolver;

	@Override
	public BCcRFStichtagEO getStichtagById(Long aId) {
		return retailForecastDAO.getStichtagById(aId);
	}

	@Override
	public BCcDistriktEO getDistriktById(Long aId) {
		return regionDistrictDAO.getDistrikt(aId);
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getStichtagForYearList4Combo(int aJahr) {
		List<BCcRFStichtagEO> stichtagList = retailForecastDAO.getStichtagListForYear(aJahr);

		List<BCiCommonLongAndStringOTO> list = new ArrayList<>();

		if (stichtagList != null && stichtagList.size() > 0) {
			for (BCcRFStichtagEO stichtag : stichtagList) {
				BCcgdCommonLongAndStringOTO item = new BCcgdCommonLongAndStringOTO();
				item.setId(stichtag.getIdRFStichtag());
				item.setText(stichtag.getMonatStichtag());
				list.add(item);
			}
		}

		return list;
	}

	@Override
	public BCiForecastFilterDataOTO getForecastFilterData(BCiSessionBenutzer aSessionBenutzer) {
		var stichtag = retailForecastDAO.getLastStichtag();
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());

		BCcgdForecastFilterDataOTO defaultData = new BCcgdForecastFilterDataOTO();
		defaultData.setYear(stichtag != null ? stichtag.getJahr() : cal.get(Calendar.YEAR));
		defaultData.setIdRFStichtag(stichtag != null ? stichtag.getIdRFStichtag() : null);

		if (stichtag != null) {
			var listStichtagDistrikt = retailForecastDAO.getRFStichtagDistriktList(stichtag.getIdRFStichtag());
			defaultData.setIdDistrikt(listStichtagDistrikt.size() > 0 ? listStichtagDistrikt.stream().findFirst().get().getIdDistrikt() : null);
		}
		else {
			defaultData.setIdDistrikt(null);
		}

		defaultData.setForecastNeu(GetForecastNeuPermission(null, aSessionBenutzer));

		return defaultData;
	}

	@Override
	public List<Integer> getFilterDataYearList4Combo(Boolean aAddPlusMonth) {
		var result = this.getFilterData(aAddPlusMonth);

		List<Integer> listYear = new ArrayList<>();

		for (var year : result.getYearList()) {
			listYear.add(year.getJahr());
		}

		return listYear;
	}

	@Override
	public List<BCnMonat> getFilterDataMonthList4Combo(Boolean aAddPlusMonth, int aJahr) {
		var result = this.getFilterData(aAddPlusMonth);

		var year = result.getYearList().stream().filter(y -> y.getJahr().equals(aJahr)).findFirst();
		List<BCnMonat> listMonth = new ArrayList<>();

		if (!year.isPresent()) {
			return listMonth;
		}

		for (var i = 0; i < year.get().getMaxMonat(); i++) {
			var monthId = i + 1;
			BCnMonat month = BCnMonat.findItemByMonatId(monthId);
			listMonth.add(month);
		}

		return listMonth;
	}

	@Override
	public void createStichtag(BCiCreateStichtagITO aStichtag) {
		var lastStichtag = retailForecastDAO.getLastStichtag();
		if (lastStichtag != null && lastStichtag.getDatumAbgeschlossen() == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.DER_LETZTE_STICHTAG_IST_NOCH_NICHT_ABGESLOSSEN_), null);
		}

		if (lastStichtag != null && aStichtag.getDatumGeplant().before(lastStichtag.getDatumGeplant())) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.DAS_DATUM_DES_GEPLANTEN_STICHTAGS_MUSS_GROSSER_SEIN_ALS_DAS_),
					null);
		}

		var newStichtag = new BCcRFStichtagEO();
		newStichtag.setJahr(BCsHMDDateUtils.getDatePart(aStichtag.getDatumGeplant(), Calendar.YEAR));
		newStichtag.setMonat(BCsHMDDateUtils.getDatePart(aStichtag.getDatumGeplant(), Calendar.MONTH) + 1);
		newStichtag.setDatumGeplant(aStichtag.getDatumGeplant());

		newStichtag = retailForecastDAO.insertStichtag(newStichtag);

		var distriktList = regionDistrictDAO.getAvailableDistriktList();

		for (BCcDistriktEO distrikt : distriktList) {
			var sd = new BCcRFStichtagDistriktEO();
			sd.setDistrikt(distrikt);
			sd.setRfStichtag(newStichtag);
			sd.setStatus(BCnRFStichtagDistriktStatus.IN_BEARBEITUNG);

			retailForecastDAO.insertStichtagDistrikt(sd);
		}

		if (lastStichtag != null && lastStichtag.getMonat().equals(newStichtag.getMonat())
				&& lastStichtag.getJahr().equals(newStichtag.getJahr())) {
			var forecastWertList = retailForecastDAO.getForecastWertForStichtag(lastStichtag.getIdRFStichtag(), null);
			for (var forecastWert : forecastWertList) {
				var newf = new BCcRFForecastWertEO();
				newf.setIdRFStichtag(newStichtag.getIdRFStichtag());
				newf.setIdHaendler(forecastWert.getIdHaendler());
				newf.setIdVertriebKanal(forecastWert.getIdVertriebKanal());
				newf.setIdModellSet(forecastWert.getIdModellSet());
				newf.setWert(forecastWert.getWert());
				newf.setIdRFHaendlerDistrictZiel(forecastWert.getIdRFHaendlerDistrictZiel());

				retailForecastDAO.insertRFForecastWert(newf);
			}
		}

	}

	@Override
	public List<BCcRFHaendlerDistriktZielEO> postProcessHaendlerEOList(
			List<BCcHaendlerEO> haendlerEOList,
			boolean aAllDealersInHaendlerEOList,
			List<BCcDistriktEO> distriktEOList,
			Integer aJahr,
			Long aIdDistrikt) {

		List<BCcRFHaendlerDistriktZielEO> rFHaendlerDistriktZielList = retailForecastDAO.getRFHaendlerDistriktZielList(aJahr, aIdDistrikt);
		if (!CollectionUtils.isEmpty(rFHaendlerDistriktZielList)) {

			for (var rFHaendlerDistriktZiel : rFHaendlerDistriktZielList) {

				var haendler = haendlerEOList.stream()
						.filter(v -> v.getIdHaendler().equals(rFHaendlerDistriktZiel.getIdHaendler())
								&& !v.getDistrictId().equals(rFHaendlerDistriktZiel.getIdDistrikt())
						)
						.findAny().orElse(null);

				if (haendler == null && !aAllDealersInHaendlerEOList) {
					haendler = haendlerDAO.getHaendler(rFHaendlerDistriktZiel.getIdHaendler());
				}

				if (haendler != null) {

					if (distriktEOList == null) {
						distriktEOList = regionDistrictDAO.getAvailableDistriktList();
					}

					var distrikt = distriktEOList.stream()
							.filter(v -> v.getIdDistrikt().equals(rFHaendlerDistriktZiel.getIdDistrikt())
							)
							.findFirst();

					var cloneH = haendler.clone();

					cloneH.setDistrikt(distrikt.get());
					haendlerEOList.add(cloneH);

					haendlerEOList.sort(Comparator.comparing(BCcHaendlerEO::getNummer));
				}

			}
		}

		return rFHaendlerDistriktZielList;
	}

	public List<BCcRFStichtagDistriktEO> getRFStichtagDistriktList(Long aIdStichtag) {
		return retailForecastDAO.getRFStichtagDistriktList(aIdStichtag);
	}

	@Override
	public BCiForecastOTO getForecastUebersicht(BCiForecastUebersichtParamsITO aParams) {
		BCcgdForecastOTO result = new BCcgdForecastOTO();
		result.setData(null);
		result.setModellSetList(null);

		var stichtag = retailForecastDAO.getStichtag(aParams.getIdRFStichtag());

		var regionEOList = regionDistrictDAO.getAvailableRegionList();
		var distriktEOList = retailForecastDAO.getDistriktForStichtag(stichtag.getIdRFStichtag());

		if (distriktEOList.size() == 0) {
			return result;
		}

		var haendlerEOList = retailForecastDAO.getAllActiveHaendlerForForecast(
				stichtag.getJahr(),
				stichtag.getMonat(),
				null,
				true,
				(stichtag.getDatumAbgeschlossen() != null ? stichtag.getIdRFStichtag() : null));

		var rhdzList = postProcessHaendlerEOList(haendlerEOList, true, distriktEOList, stichtag.getJahr(), null);

		var modellSetEOList = retailForecastDAO.getModelSetListForRetailForecasting(stichtag.getJahr());
		var vetriebKanalEOList = retailForecastDAO.getVertriebKanalList(stichtag.getJahr(), stichtag.getMonat());
		var forecastWertEOList = retailForecastDAO.getForecastWertForStichtag(stichtag.getIdRFStichtag(), null);

		var stichtagVorig = retailForecastDAO.getStichtagBeforeStichtag(stichtag);
		List<BCcRFForecastWertEO> forecastWertEOVorigList = new ArrayList<>();
		if (stichtagVorig != null)
			forecastWertEOVorigList = retailForecastDAO.getForecastWertForStichtag(stichtagVorig.getIdRFStichtag(), null);

		var vetriebKanalModellSetEOList = retailForecastDAO.getVertriebKanalModellSetListForYearMonat(stichtag.getJahr(), stichtag.getMonat());
		var haendlerMVZEOList = retailForecastDAO.getHdlMvzListForStichtag(stichtag, null, null);
		var distriktMVZEOList = retailForecastDAO.getDistriktMVZForYearMonat(stichtag.getJahr(), stichtag.getMonat(), null);
		var stichtagDistriktEOList = retailForecastDAO.getRFStichtagDistriktList(stichtag.getIdRFStichtag());
		var haendlerIstList = retailForecastDAO.getHaenlderIstList(stichtag.getJahr(), stichtag.getMonat());
		var haendlerModellSetIstList = retailForecastDAO.getHaendlerModellSetIstList(stichtag.getJahr(), stichtag.getMonat());


		/* SMAZAT !!!!!!!!!!!!!!!!! */
//		haendlerEOList = haendlerEOList.stream().filter(w -> w.getIdHaendler().equals(11917L)).collect(Collectors.toList());
//		distriktEOList = distriktEOList.stream().filter(w->w.getIdDistrikt().equals(10L) || w.getIdDistrikt().equals(23L)).collect(Collectors.toList());

		/* REGION VALUES */
		List<BCiForecastItemOTO> regionValuesList = new ArrayList<>();
		for (var regionEO : regionEOList) {
			var regionDistriktEOList = distriktEOList.stream()
					.filter(d -> d.getIdRegion().equals(regionEO.getIdRegion()))
					.collect(Collectors.toList());

			//-------------------//
			/* DISTRIKT VALUES */
			//-------------------//
			List<BCiForecastItemOTO> distriktValuesList = new ArrayList<>();
			for (var distriktEO : regionDistriktEOList) {
				var distriktHaendlerEOList = haendlerEOList.stream()
						.filter(h -> h.getDistrictId().equals(distriktEO.getIdDistrikt()))
						.collect(Collectors.toList());

				var stichtagDistrikEO = stichtagDistriktEOList.stream()
						.filter(d -> d.getIdDistrikt().equals(distriktEO.getIdDistrikt()))
						.findFirst();

				List<BCiForecastItemOTO> haendlerValueList = new ArrayList<>();

				//-------------------//
				/* HAENDLER VALUES */
				//-------------------//
				for (var haendlerEO : distriktHaendlerEOList) {
					haendlerValueList.add(getHaendlerValue(
							haendlerEO,
							vetriebKanalEOList,
							modellSetEOList,
							vetriebKanalModellSetEOList,
							forecastWertEOList,
							forecastWertEOVorigList,
							haendlerMVZEOList,
							haendlerIstList,
							haendlerModellSetIstList,
							rhdzList,
							false));
				}
				/* END HAENDLER VALUES */

				distriktValuesList.add(getDistriktValue(
						distriktEO,
						haendlerValueList,
						vetriebKanalEOList,
						modellSetEOList,
						distriktMVZEOList,
						stichtagDistrikEO));
			}
			/* END DISTRIKT VALUES */

			// add to list
			regionValuesList.add(getRegionValue(regionEO, distriktValuesList, vetriebKanalEOList, modellSetEOList));
		}
		/* END REGION VALUES */

		/* GESAMT VALUES */
		BCiForecastItemOTO gesamtValue = getGesamtValue(regionValuesList, vetriebKanalEOList, modellSetEOList);

		List<BCiForecastItemOTO> dataList = new ArrayList<>();
		dataList.add(gesamtValue);

		result.setData(dataList);
		result.setModellSetList(getModellSetList(modellSetEOList));

		return result;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getDistriktForStichtagList4Combo(Long aIdStichtag) {
		List<BCiCommonLongAndStringOTO> list = new ArrayList<>();

		var distriktEOList = retailForecastDAO.getDistriktForStichtag(aIdStichtag);

		for (var distriktEO : distriktEOList) {
			BCcgdCommonLongAndStringOTO item = new BCcgdCommonLongAndStringOTO();

			item.setId(distriktEO.getIdDistrikt());
			item.setText(distriktEO.getCodeName());

			list.add(item);
		}

		return list.stream()
				.sorted(Comparator.comparing(BCiCommonLongAndStringOTO::getText))
				.collect(Collectors.toList());
	}

	/**
	 * @param aParams - params for getting forecast distrikt data (stichtag id, disktrikt id)
	 * @return forecas data for distriktf
	 */
	@Override
	public BCiForecastErfassungOTO getForecastErfassung(BCiForecastErfassungParamsITO aParams, BCiSessionBenutzer aSessionBenutzer) {
		var distriktEO = regionDistrictDAO.getDistrikt(aParams.getIdDistrikt());
		BCcRFStichtagEO stichtag = retailForecastDAO.getStichtag(aParams.getIdRFStichtag());

		var haendlerEOList = retailForecastDAO.getAllActiveHaendlerForForecast(
				stichtag.getJahr(),
				stichtag.getMonat(),
				null,
				true,
				(stichtag.getDatumAbgeschlossen() != null ? stichtag.getIdRFStichtag() : null));

		var rhdzList = postProcessHaendlerEOList(haendlerEOList, true, null, stichtag.getJahr(), aParams.getIdDistrikt());

		var modellSetEOList = retailForecastDAO.getModelSetListForRetailForecasting(stichtag.getJahr());
		var vetriebKanalEOList = retailForecastDAO.getVertriebKanalList(stichtag.getJahr(), stichtag.getMonat());
		var forecastWertEOList = retailForecastDAO.getForecastWertForStichtag(stichtag.getIdRFStichtag(), aParams.getIdDistrikt());

		var stichtagVorig = retailForecastDAO.getStichtagBeforeStichtag(stichtag);
		List<BCcRFForecastWertEO> forecastWertEOVorigList = new ArrayList<>();
		if (stichtagVorig != null)
			forecastWertEOVorigList = retailForecastDAO.getForecastWertForStichtag(stichtagVorig.getIdRFStichtag(), aParams.getIdDistrikt());

		var vetriebKanalModellSetEOList = retailForecastDAO.getVertriebKanalModellSetListForYearMonat(stichtag.getJahr(), stichtag.getMonat());
		var haendlerMVZEOList = retailForecastDAO.getHdlMvzListForStichtag(stichtag, null, null);
		var distriktMVZEOList = retailForecastDAO.getDistriktMVZForYearMonat(stichtag.getJahr(), stichtag.getMonat(), null);
		var stichtagDistriktEO = retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());
		var haendlerIstList = retailForecastDAO.getHaenlderIstList(stichtag.getJahr(), stichtag.getMonat());
		var haendlerModellSetIstList = retailForecastDAO.getHaendlerModellSetIstList(stichtag.getJahr(), stichtag.getMonat());

		var rflimitForYearList = getRFLimitsForErfassungFiltered(
				aParams.getIdRFStichtag(),
				stichtag.getJahr(),
				stichtag.getMonat(),
				aParams.getIdDistrikt(),
				distriktEO.getIdRegion(),
				false);

		BCcRFStichtagEO lastStichtag = retailForecastDAO.getLastStichtag();

		var distriktHaendlerEOList = haendlerEOList.stream()
				.filter(h -> h.getDistrictId().equals(distriktEO.getIdDistrikt()))
				.collect(Collectors.toList());

		List<BCiForecastItemOTO> haendlerValueList = new ArrayList<>();

		//-------------------//
		/* HAENDLER VALUES */
		//-------------------//
		for (var haendlerEO : distriktHaendlerEOList) {
			haendlerValueList.add(getHaendlerValue(
					haendlerEO,
					vetriebKanalEOList,
					modellSetEOList,
					vetriebKanalModellSetEOList,
					forecastWertEOList,
					forecastWertEOVorigList,
					haendlerMVZEOList,
					haendlerIstList,
					haendlerModellSetIstList,
					rhdzList,
					true));
		}
		/* END HAENDLER VALUES */
		BCiForecastItemOTO distriktData = getDistriktValue(
				distriktEO,
				haendlerValueList,
				vetriebKanalEOList,
				modellSetEOList,
				distriktMVZEOList,
				Optional.of(stichtagDistriktEO));

		BCcgdForecastItemOTO distriktDataErfassung = new BCcgdForecastItemOTO();
		distriktDataErfassung.setExpanded(distriktData.getExpanded());
		distriktDataErfassung.setIdItem(distriktData.getIdItem());
		distriktDataErfassung.setAnteilKanale(distriktData.getAnteilKanale());
		distriktDataErfassung.setAnteilKanaleFCVorig(distriktData.getAnteilKanaleFCVorig());
		distriktDataErfassung.setDiffHaendlerZiel(distriktData.getDiffHaendlerZiel());
		distriktDataErfassung.setDistriktZiel(distriktData.getDistriktZiel());
		distriktDataErfassung.setForecastWertNodeTyp(distriktData.getForecastWertNodeTyp());
		distriktDataErfassung.setHaendlerIst(distriktData.getHaendlerIst());
		distriktDataErfassung.setHaendlerZiel(distriktData.getHaendlerZiel());
		distriktDataErfassung.setIdRFStichtagDistrikt(distriktData.getIdRFStichtagDistrikt());
		distriktDataErfassung.setModellSetWertValues(distriktData.getModellSetWertValues());
		distriktDataErfassung.setName(distriktData.getName());
		distriktDataErfassung.setStatus(distriktData.getStatus());

		var total = distriktData.getTotal();
		var totalVorig = distriktData.getTotalFCVorig();

		distriktDataErfassung.setTotal(total);
		distriktDataErfassung.setTotalFCVorig(totalVorig);

		distriktDataErfassung.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

		distriktDataErfassung.setZielErreichung(distriktData.getZielErreichung());
		distriktDataErfassung.setZielErreichungDistriktZiel(null);
		distriktDataErfassung.setDiffDistriktZiel(null);
		distriktDataErfassung.setZielErreichung80Perc(null);
		distriktDataErfassung.setDiffHaendlerZiel80Perc(null);

		if (stichtagDistriktEO != null) {
			distriktDataErfassung.setStatusText(setStatusText(stichtagDistriktEO));
		}
		else {
			distriktDataErfassung.setStatusText(null);
		}

		List<BCiForecastItemOTO> vkList = distriktData.getChildren().stream()
				.filter(c -> c.getForecastWertNodeTyp().equals(BCnForecastWertNodeTyp.VERTRIEB_KANAL))
				.collect(Collectors.toList());

		distriktDataErfassung.setChildren(vkList);

		//distriktDataErfassung.setLeaf(distriktData.getLeaf());
		distriktDataErfassung.setLeaf(vkList.isEmpty());
		distriktDataErfassung.setTooltip(null);

		List<BCiForecastItemOTO> haendlerList = distriktData.getChildren().stream()
				.filter(c -> c.getForecastWertNodeTyp().equals(BCnForecastWertNodeTyp.HAENDLER) && c.getHaendlerZiel() != null)
				.collect(Collectors.toList());

		BCcgdForecastErfassungOTO result = new BCcgdForecastErfassungOTO();
		result.setModellSetList(getModellSetList(modellSetEOList));
		result.setDataDistrikt(distriktDataErfassung);

		result.setDataHaendlerItemList(haendlerList);
		result.setRFLimitItemList(rflimitForYearList);

		result.setRegionName(distriktEO.getRegion().getName());

		result.setForecastNeu(GetForecastNeuPermission(lastStichtag, aSessionBenutzer));

		BCnRFStichtagDistriktStatus status = distriktDataErfassung.getStatus();

		setButonsVisibilityBasedOnStatus(aSessionBenutzer, status, result);

		return result;
	}

	private BCnPermissionLevel GetForecastNeuPermission(BCcRFStichtagEO lastStichtag, BCiSessionBenutzer aSessionBenutzer) {
		var enableNeu = forecastSecurityResolver.resolveForecastAbschliessen(aSessionBenutzer);
		if (enableNeu == BCnPermissionLevel.ENABLED && lastStichtag != null) {
			enableNeu = (lastStichtag.getDatumAbgeschlossen() != null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED);
		}
		return enableNeu;
	}

	private List<BCiForecastErfassungLimitItemOTO> getRFLimitsForErfassungFiltered(
			Long aIdRFStichtag,
			int aJahr,
			int aMonat,
			Long aIdDistrikt,
			Long aIdRegion,
			boolean checkLimitBeforeSave) {

		var erfassungLimits = retailForecastDAO.getRFLimitsForErfassung(aJahr, aMonat, aIdDistrikt);

		List<BCcgdForecastErfassungLimitItemOTO> list = new ArrayList<>();

		if (erfassungLimits != null && erfassungLimits.size() > 0) {

			var efdsList = retailForecastDAO.getExisitngForecastWertForDistriktStichtagLimit(
					aIdRFStichtag);

			for (var eLimit : erfassungLimits) {
				var idModelSet = eLimit.getIdModellSet();
				var idVertriebKanal = eLimit.getIdVertriebKanal();

				if (checkLimitBeforeSave) {
					var checkLimit = efdsList.stream().filter(w -> idVertriebKanal.equals(w.getIdVertriebKanal())
							&& idModelSet.equals(w.getIdModellSet()) && w.getIdDistrikt().equals(aIdDistrikt)).count() != 0;

					if (!checkLimit)
						continue;
				}

				BCnForecastGeoTyp gt = BCnForecastGeoTyp.HAENDLERNETZ_GESAMT;
				if (eLimit.getIdDistrikt() != null) {
					gt = BCnForecastGeoTyp.DISTRIKT;
				}
				else if (eLimit.getIdRegion() != null) {
					gt = BCnForecastGeoTyp.REGION;
				}

				if (efdsList != null && efdsList.size() > 0) {
					var q = efdsList.stream().filter(w -> idVertriebKanal.equals(w.getIdVertriebKanal())
							&& idModelSet.equals(w.getIdModellSet()));

					if (!checkLimitBeforeSave) {
						if (gt.equals(BCnForecastGeoTyp.DISTRIKT)) {
							q = q.filter(w -> w.getIdDistrikt().equals(9999)); //Do not return anything to client at all
						}
						else if (gt.equals(BCnForecastGeoTyp.REGION)) {
							q = q.filter(w -> w.getIdRegion().equals(aIdRegion) && !w.getIdDistrikt().equals(aIdDistrikt));
						}
						else if (gt.equals(BCnForecastGeoTyp.HAENDLERNETZ_GESAMT)) {
							q = q.filter(w -> !w.getIdDistrikt().equals(aIdDistrikt));
						}
					}
					else {
						if (gt.equals(BCnForecastGeoTyp.DISTRIKT)) {
							q = q.filter(w -> w.getIdDistrikt().equals(aIdDistrikt));
						}
						else if (gt.equals(BCnForecastGeoTyp.REGION)) {
							q = q.filter(w -> w.getIdRegion().equals(aIdRegion));
						}
					}

					var found = q.map(w -> w.getWert()).collect(Collectors.toList());

					var item = new BCcgdForecastErfassungLimitItemOTO();
					item.setWert(eLimit.getWert());
					item.setIdModellSet(idModelSet);
					item.setIdVertriebKanal(idVertriebKanal);
					item.setDiffHaendlerForecast(null);
					item.setGeoTyp(gt);

					if (found != null) {
						var value = found.stream().reduce(0, Integer::sum);

						if (value != 0) {
							if (!checkLimitBeforeSave) {

								item.setDiffHaendlerForecast(value);

							}
							else {
								if (value > eLimit.getWert()) {
									throw new BCxLocalizableException(
											BCsLocalizator.getText(BCrgHDSMBundle.__ES_WAREN_LIMITS_UBERSCHREITET__BITTE_AKTUALISIEREN_SIE_DI),
											null);
								}
							}
						}
					}

					list.add(item);

				}
			}
		}

		List<BCiForecastErfassungLimitItemOTO> resultList = new ArrayList<>(list);

		return resultList;
	}

	private String setStatusText(BCcRFStichtagDistriktEO aStichtagDistriktEO) {
		if (!aStichtagDistriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.IN_BEARBEITUNG)) {
			var cu = aStichtagDistriktEO.getChangeUser() != null ? aStichtagDistriktEO.getChangeUser() : aStichtagDistriktEO.getCreateUser();
			var cd = aStichtagDistriktEO.getChangeDate() != null ? aStichtagDistriktEO.getChangeDate() : aStichtagDistriktEO.getCreateDate();
			if (cu != null) {
				SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
				String strDate = formatter.format(cd);

				return "(" + cu.getVorName() + " " + cu.getNachName() + " / " + strDate + ")";
			}
		}
		return null;
	}

	private void setButonsVisibilityBasedOnStatus(
			BCiSessionBenutzer aSessionBenutzer,
			BCnRFStichtagDistriktStatus status,
			BCcgdForecastErfassungOTO result) {

		var dataAvailable = result.getDataHaendlerItemList().stream().filter(w -> !w.getChildren().isEmpty()).count() != 0;

		if (!dataAvailable) {
			result.setForecastZurueckDLV(BCnPermissionLevel.HIDDEN);
			result.setForecastAbgabeRL(BCnPermissionLevel.HIDDEN);
			result.setForecastAbschliessen(BCnPermissionLevel.HIDDEN);
			result.setForecastZurueckRL(BCnPermissionLevel.HIDDEN);
			result.setForecastBearbeiten(BCnPermissionLevel.HIDDEN);
			result.setForecastAbgabeDLV(BCnPermissionLevel.HIDDEN);
			return;
		}

		result.setForecastBearbeiten(forecastSecurityResolver.resolveForecastModifingPermissionLevel(aSessionBenutzer));

		result.setForecastAbgabeDLV(forecastSecurityResolver.resolveForecastAbgabeDLV(aSessionBenutzer));
		result.setForecastZurueckDLV(forecastSecurityResolver.resolveForecastZurueckDLV(aSessionBenutzer));
		result.setForecastAbgabeRL(forecastSecurityResolver.resolveForecastAbgabeRL(aSessionBenutzer));
		result.setForecastZurueckRL(forecastSecurityResolver.resolveForecastZurueckRL(aSessionBenutzer));
		result.setForecastAbschliessen(forecastSecurityResolver.resolveForecastAbschliessen(aSessionBenutzer));

		if (result.getForecastBearbeiten().equals(BCnPermissionLevel.ENABLED)
				&& BCnRFStichtagDistriktStatus.IN_BEARBEITUNG.equals(status)) {
			result.setForecastZurueckDLV(BCnPermissionLevel.HIDDEN);
			result.setForecastAbgabeRL(BCnPermissionLevel.HIDDEN);
			result.setForecastAbschliessen(BCnPermissionLevel.HIDDEN);
			result.setForecastZurueckRL(BCnPermissionLevel.HIDDEN);
			return;
		}

		//DL_ABGEGEBEN
		if (BCnRFStichtagDistriktStatus.DL_ABGEGEBEN.equals(status)) {
			if (BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
			}
			else if (BCnBenutzerRolle.REGION_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())
					|| BCnBenutzerRolle.SYS_ADM.equals(aSessionBenutzer.getCurrentBenutzerRole())
					|| BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastAbschliessen(BCnPermissionLevel.HIDDEN);
				result.setForecastZurueckRL(BCnPermissionLevel.HIDDEN);
			}
			return;
		}

		//RL_ABGEGEBEN
		if (BCnRFStichtagDistriktStatus.RL_ABGEGEBEN.equals(status)) {
			if (BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
			}
			else if (BCnBenutzerRolle.REGION_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastZurueckDLV(BCnPermissionLevel.DISABLED);
				result.setForecastAbgabeRL(BCnPermissionLevel.DISABLED);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
			}
			else if (BCnBenutzerRolle.SYS_ADM.equals(aSessionBenutzer.getCurrentBenutzerRole())
					|| BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.HIDDEN);
				result.setForecastZurueckDLV(BCnPermissionLevel.HIDDEN);
				result.setForecastAbgabeRL(BCnPermissionLevel.HIDDEN);
			}
			return;
		}

		//ABGESCHLOSSEN
		if (BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
			if (BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
			}
			else if (BCnBenutzerRolle.REGION_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.DISABLED);
				result.setForecastZurueckDLV(BCnPermissionLevel.DISABLED);
				result.setForecastAbgabeRL(BCnPermissionLevel.DISABLED);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
			}
			else if (BCnBenutzerRolle.SYS_ADM.equals(aSessionBenutzer.getCurrentBenutzerRole())
					|| BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
				result.setForecastAbgabeDLV(BCnPermissionLevel.HIDDEN);
				result.setForecastZurueckDLV(BCnPermissionLevel.HIDDEN);
				result.setForecastAbgabeRL(BCnPermissionLevel.HIDDEN);
				result.setForecastBearbeiten(BCnPermissionLevel.DISABLED);
				result.setForecastZurueckRL(BCnPermissionLevel.DISABLED);
				result.setForecastAbschliessen(BCnPermissionLevel.DISABLED);
			}
			return;
		}

	}

//	private BCnPermissionLevel getForecastAbgabeRL(BCiSessionBenutzer aSessionBenutzer, BCnRFStichtagDistriktStatus status) {
//
//		if (BCnRFStichtagDistriktStatus.RL_ABGEGEBEN.equals(status) ||
//				BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
//			return BCnPermissionLevel.DISABLED;
//		}
//
//		return forecastSecurityResolver.resolveForecastAbgabeRL(aSessionBenutzer);
//	}
//
//	private BCnPermissionLevel getForecastZurueckDLV(BCiSessionBenutzer aSessionBenutzer, BCnRFStichtagDistriktStatus status) {
//
//		return forecastSecurityResolver.resolveForecastZurueckDLV(aSessionBenutzer);
//	}
//
//	private BCnPermissionLevel getForecastAbgabeDLVRight(BCiSessionBenutzer aSessionBenutzer, BCnRFStichtagDistriktStatus status) {
//		var right = forecastSecurityResolver.resolveForecastAbgabeDLV(aSessionBenutzer);
//
//		// For role DL/RL/SYS-ADM: the button is disabled in status “Abgegeben DLV” and higher
//		if (right == BCnPermissionLevel.ENABLED &&
//				(BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())
//						|| BCnBenutzerRolle.REGION_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())
//						|| BCnBenutzerRolle.SYS_ADM.equals(aSessionBenutzer.getCurrentBenutzerRole()))
//		) {
//			if (BCnRFStichtagDistriktStatus.DL_ABGEGEBEN.equals(status) ||
//					BCnRFStichtagDistriktStatus.RL_ABGEGEBEN.equals(status) ||
//					BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
//				right = BCnPermissionLevel.DISABLED;
//			}
//		}
//
//		return right;
//	}
//
//	private BCnPermissionLevel getBearbeitenRight(BCiSessionBenutzer aSessionBenutzer, BCnRFStichtagDistriktStatus status) {
//
//		/*/ DLV: button is disabled in status “Abgegeben DLV” and higher
//		if (BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
//			if (BCnRFStichtagDistriktStatus.DL_ABGEGEBEN.equals(status) ||
//					BCnRFStichtagDistriktStatus.RL_ABGEGEBEN.equals(status) ||
//					BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
//				return BCnPermissionLevel.DISABLED;
//			}
//			else {
//				return BCnPermissionLevel.ENABLED;
//			}
//		}
//
//		// RL: button is disabled in status “Abgegeben RL” and higher
//		if (BCnBenutzerRolle.REGION_DIRECTOR.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
//			if (BCnRFStichtagDistriktStatus.RL_ABGEGEBEN.equals(status) ||
//					BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
//				return BCnPermissionLevel.DISABLED;
//			}
//			else {
//				return BCnPermissionLevel.ENABLED;
//			}
//		}
//
//		// ID-LES: the button is in every status disabled
//		if (BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY.equals(aSessionBenutzer.getCurrentBenutzerRole())) {
//			return BCnPermissionLevel.DISABLED;
//		}
//
//		// ID-ADM/SYS-ADM: the button is disabled in status “Forecast abgeschlossen”
//		if (BCnBenutzerRolle.SYS_ADM.equals(aSessionBenutzer.getCurrentBenutzerRole()) ||
//				BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aSessionBenutzer.getCurrentBenutzerRole())
//		) {
//			if (BCnRFStichtagDistriktStatus.ABGESCHLOSSEN.equals(status)) {
//				return BCnPermissionLevel.DISABLED;
//			}
//			else {
//				return BCnPermissionLevel.ENABLED;
//			}
//		}
//
//		return BCnPermissionLevel.HIDDEN;
//	}

	/**
	 * @param aData - distrikt forecast data fore save
	 */
	@Override
	public void modifyForecastErfassung(BCiForecastErfassungITO aData) {
		if (aData.getIdDistrikt() == null || aData.getIdRFStichtag() == null) {
			throw new IllegalStateException("The data stored must be of type distrikt!");
		}

		var stichtagDistrikt = retailForecastDAO.getRFStichtagDistrikt(aData.getIdRFStichtag(), aData.getIdDistrikt());

		List<BCcRFForecastWertEO> forSaveWertList = new ArrayList<>();

		var stichtag = retailForecastDAO.getStichtag(aData.getIdRFStichtag());
		var rhdzList = retailForecastDAO.getRFHaendlerDistriktZielList(stichtag.getJahr(), aData.getIdDistrikt());

		for (BCiForecastErfassungItemITO erfassungItemITO : aData.getForecastErfassungItemList()) {

			Long idRFHaendlerDistrictZiel = null;

			if (!CollectionUtils.isEmpty(rhdzList)) {
				var rhdz = rhdzList.stream().filter(m -> m.getIdHaendler().equals(erfassungItemITO.getIdHaendler())).findAny().orElse(null);
				if (rhdz != null) {
					idRFHaendlerDistrictZiel = rhdz.getIdRFHaendlerDistrictZiel();
				}
			}

			var forecastWertEOList = this.retailForecastDAO.getForecastWertForDistrikt(
					stichtagDistrikt.getIdRFStichtagDistrikt(),
					erfassungItemITO.getIdHaendler(),
					idRFHaendlerDistrictZiel);

			for (var modellSet : erfassungItemITO.getModelSetList()) {
				BCcRFForecastWertEO forSaveWert = null;

				var wertEO = forecastWertEOList.stream()
						.filter(w -> w.getIdRFStichtag().equals(aData.getIdRFStichtag()) &&
								w.getIdHaendler().equals(erfassungItemITO.getIdHaendler()) &&
								w.getIdVertriebKanal().equals(erfassungItemITO.getIdVertriebKanal()) &&
								w.getIdModellSet().equals(modellSet.getIdModellSet()))
						.findFirst();

				// exist in DB
				if (wertEO.isPresent()) {
					forSaveWert = wertEO.get();
				}
				// no exist in DB create new if set value
				else if (modellSet.getWert() != null) {
					forSaveWert = new BCcRFForecastWertEO();
				}

				if (forSaveWert != null) {
					// values is same do nothing
					if (forSaveWert.getWert() != null && modellSet.getWert() != null
							&& forSaveWert.getWert().equals(modellSet.getWert())) {
						continue;
					}

					// delete wert
					if (modellSet.getWert() == null && forSaveWert.getIdRFForecastWert() != null) {
						this.retailForecastDAO.deleteRFForecastWert(forSaveWert);
						continue;
					}

					forSaveWert.setWert(modellSet.getWert());
					// insert
					if (forSaveWert.getIdRFForecastWert() == null) {
						forSaveWert.setIdHaendler(erfassungItemITO.getIdHaendler());
						forSaveWert.setIdModellSet(modellSet.getIdModellSet());
						forSaveWert.setIdVertriebKanal(erfassungItemITO.getIdVertriebKanal());
						forSaveWert.setIdRFStichtag(stichtagDistrikt.getIdRFStichtag());
						forSaveWert.setIdRFHaendlerDistrictZiel(idRFHaendlerDistrictZiel);

						forSaveWertList.add(forSaveWert);

						this.retailForecastDAO.insertRFForecastWert(forSaveWert);
					}
					// update
					else {
						forSaveWertList.add(forSaveWert);

						this.retailForecastDAO.updateRFForecastWert(forSaveWert);
					}
				}
			}
		}

		checkLimitsOverflow(aData, stichtagDistrikt.getDistrikt().getIdRegion());

	}

	private void checkLimitsOverflow(BCiForecastErfassungITO aData, Long aIdRegion) {
		var stichtag = retailForecastDAO.getStichtagById(aData.getIdRFStichtag());
		getRFLimitsForErfassungFiltered(
				aData.getIdRFStichtag(),
				stichtag.getJahr(),
				stichtag.getMonat(),
				aData.getIdDistrikt(),
				aIdRegion,
				true);

//		if (!aData.getForecastErfassungItemList().isEmpty() && !availableLimits.isEmpty()) {
//			var efdsList = retailForecastDAO.getExisitngForecastWertForDistriktStichtagLimit(
//					aData.getIdRFStichtag());
//			if (!efdsList.isEmpty()) {
//
//				for (var efds : efdsList) {
//
//					var limit = availableLimits.stream()
//							.filter(w -> w.getIdModellSet().equals(efds.getIdModellSet()) &&
//									w.getIdVertriebKanal().equals(efds.getIdVertriebKanal())
//							).findFirst();
//
//					if (limit.isPresent() && efds.getWert() > limit.get().getWert()) {
//						throw new BCxLocalizableException(
//								BCsLocalizator.getText(BCrgHDSMBundle.__ES_WAREN_LIMITS_UBERSCHREITET__BITTE_AKTUALISIEREN_SIE_DI),
//								null);
//					}
//				}
//
//
//			}
//		}
	}

	@Override
	public void abgabeDLV(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEO = this.retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());

		//if (stichtagDtisriktEO == null || !stichtagDtisriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.IN_BEARBEITUNG)) {
//		if (stichtagDtisriktEO == null) {
//			throw new BCxLocalizableException(
//					BCsLocalizator.getText(BCrgHDSMBundle.THE_DISTRIKT_STICHTAG_WAS_CHANGED_BY_ANOTHER_USER__THE_OPER),
//					null);
//		}

		stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN);
		this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);
	}

	@Override
	public void zurueckDLV(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEO = this.retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());

		//if (stichtagDtisriktEO == null || !stichtagDtisriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN)) {
//		if (stichtagDtisriktEO == null) {
//			throw new BCxLocalizableException(
//					BCsLocalizator.getText(BCrgHDSMBundle.THE_DISTRIKT_STICHTAG_WAS_CHANGED_BY_ANOTHER_USER__THE_OPER),
//					null);
//		}

		stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.IN_BEARBEITUNG);
		this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);
	}

	@Override
	public void abgabeRL(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEO = this.retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());

		//if (stichtagDtisriktEO == null || !stichtagDtisriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN)) {
//		if (stichtagDtisriktEO == null) {
//			throw new BCxLocalizableException(
//					BCsLocalizator.getText(BCrgHDSMBundle.THE_DISTRIKT_STICHTAG_WAS_CHANGED_BY_ANOTHER_USER__THE_OPER),
//					null);
		//}

		stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN);
		this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);
	}

	@Override
	public void abgabeRLRegion(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEOList = this.retailForecastDAO.getRFStichtagDistriktOfRegionList(
				aParams.getIdRFStichtag(),
				aParams.getIdDistrikt());

		//if (stichtagDtisriktEO == null || !stichtagDtisriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN)) {
//		if (stichtagDtisriktEOList == null) {
//			throw new BCxLocalizableException(
//					BCsLocalizator.getText(BCrgHDSMBundle.THE_DISTRIKT_STICHTAG_WAS_CHANGED_BY_ANOTHER_USER__THE_OPER),
//					null);
//		}

		for (var stichtagDtisriktEO : stichtagDtisriktEOList) {
			stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN);
			this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);
		}
	}

	@Override
	public void zurueckRL(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEO = this.retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());

		//if (stichtagDtisriktEO == null || !stichtagDtisriktEO.getStatus().equals(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN)) {
//		if (stichtagDtisriktEO == null) {
//			throw new BCxLocalizableException(
//					BCsLocalizator.getText(BCrgHDSMBundle.THE_DISTRIKT_STICHTAG_WAS_CHANGED_BY_ANOTHER_USER__THE_OPER),
//					null);
//		}

		stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN);
		this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);
	}

	@Override
	public void abschliessenDistrikt(BCiForecastChangeStatusParamsITO aParams) {
		var stichtagDtisriktEO = this.retailForecastDAO.getRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdDistrikt());
		var existNotRLAbgegebenDistrikt = this.retailForecastDAO.getDistrikNotRLAbgegebenList(aParams.getIdRFStichtag());

		if (existNotRLAbgegebenDistrikt.size() > 0) {
			var text = BCsLocalizator.getText(BCrgHDSMBundle.YOU_CAN_T_MAKE_ABSCHLIESSEN_BECAUSE_SOME_DISTRICT_STICHTAGS).replace(
					"{0}",
					String.join(", ", existNotRLAbgegebenDistrikt));

			throw new BCxLocalizableException(
					text,
					null);
		}

		stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.ABGESCHLOSSEN);
		this.retailForecastDAO.updateRFStichtagDistrikt(stichtagDtisriktEO);

		var stichtag = this.retailForecastDAO.getStichtag(aParams.getIdRFStichtag());
		stichtag.setDatumAbgeschlossen(BCsHMDDateUtils.getCurrentDateWithTime());
		this.retailForecastDAO.updateStichtag(stichtag);
	}

	private Long postProcessRhdzValueBase(
			BCcRFHaendlerDistriktZielEO aRhdz,
			Long aValue) {

		if (aValue != null) {

			if (aRhdz != null) {

				var result = CountZielValue(aRhdz, aValue);
				return result;

			}
			else {
				return aValue;
			}
		}

		return null;
	}

	@Override
	public Long postProcessRhdzValue(
			List<BCcRFHaendlerDistriktZielEO> aRhdzList,
			BCcHaendlerEO aHaendler,
			Long aValue) {

		if (aValue != null && !CollectionUtils.isEmpty(aRhdzList)) {
			var rhdz = aRhdzList.stream().filter(m -> m.getIdDistrikt().equals(aHaendler.getDistrictId())
					&& m.getIdHaendler().equals(aHaendler.getIdHaendler())).findAny().orElse(null);

			return postProcessRhdzValueBase(rhdz, aValue);
		}

		return null;
	}

	@Override
	public void abschliessenAll(Long aStichTagId) {

		var stichtagDtisriktEOList = this.retailForecastDAO.getRFStichtagDistriktList(aStichTagId);
		var existNotRLAbgegebenDistrikt = this.retailForecastDAO.getDistrikNotRLAbgegebenList(aStichTagId);

		if (existNotRLAbgegebenDistrikt.size() > 0) {
			var text = BCsLocalizator.getText(BCrgHDSMBundle.YOU_CAN_T_MAKE_ABSCHLIESSEN_BECAUSE_SOME_DISTRICT_STICHTAGS).replace(
					"{0}",
					String.join(", ", existNotRLAbgegebenDistrikt));

			throw new BCxLocalizableException(
					text,
					null);
		}

		for (var stichtagDtisriktEO : stichtagDtisriktEOList) {
			stichtagDtisriktEO.setStatus(BCnRFStichtagDistriktStatus.ABGESCHLOSSEN);
		}

		var stichtag = this.retailForecastDAO.getStichtag(aStichTagId);
		stichtag.setDatumAbgeschlossen(BCsHMDDateUtils.getCurrentDateWithTime());

		this.frozeHaendlerMvzForStichTag(aStichTagId);
	}

	//-----------------//
	/* PRIVATE METHOD */
	//-----------------//
	private void frozeHaendlerMvzForStichTag(Long aStichTagId) {

		this.retailForecastDAO.frozeHaendlerMvzForStichTag(aStichTagId);
	}

	private BCiForecastItemOTO getGesamtValue(
			List<BCiForecastItemOTO> regionValuesList,
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList
	) {
		BCcgdForecastItemOTO gesamtValue = new BCcgdForecastItemOTO();

		// LIST of VETREIB_KANALE for gesamt
		var vkList = getVertriebKanalListForGesamt(aVetriebKanalEOList, aModellSetEOList, regionValuesList);
		List<BCiForecastItemOTO> childrenList = new ArrayList<>();
		childrenList.addAll(vkList);
		// LIST of region values for gesamt
		childrenList.addAll(regionValuesList);
		gesamtValue.setChildren(childrenList);
		gesamtValue.setIdItem(null);
		gesamtValue.setName("Händlernetz Gesamt");
		gesamtValue.setForecastWertNodeTyp(BCnForecastWertNodeTyp.GESAMT);
		gesamtValue.setLeaf(false);
		gesamtValue.setTooltip(null);
		gesamtValue.setExpanded(true);
		gesamtValue.setStatus(null);
		gesamtValue.setIdRFStichtagDistrikt(null);
		gesamtValue.setStatusText(null);

		// LIST of MODELL_SET for gesamt
		gesamtValue.setModellSetWertValues(getModellSetWertValues(aModellSetEOList, vkList, null));

		gesamtValue.setDistriktZiel(getDistriktZiel(gesamtValue.getChildren()));
		gesamtValue.setHaendlerZiel(getHaendlerZiel(gesamtValue.getChildren()));
		gesamtValue.setHaendlerIst(getHaendlerIst(gesamtValue.getChildren()));

		var total = getTotal(gesamtValue.getModellSetWertValues(), false);
		var totalVorig = getTotal(gesamtValue.getModellSetWertValues(), true);

		gesamtValue.setTotal(total);
		gesamtValue.setTotalFCVorig(totalVorig);

		gesamtValue.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

		gesamtValue.setAnteilKanale(setAnteilKanale(total));
		gesamtValue.setAnteilKanaleFCVorig(setAnteilKanale(totalVorig));

		gesamtValue.setZielErreichung(calculateZielErreichung(gesamtValue.getTotal(), gesamtValue.getHaendlerZiel()));
		gesamtValue.setDiffHaendlerZiel(calculateDiffHaendlerZiel(gesamtValue.getTotal(), gesamtValue.getHaendlerZiel()));
		gesamtValue.setZielErreichungDistriktZiel(null);
		gesamtValue.setDiffDistriktZiel(null);
		gesamtValue.setZielErreichung80Perc(null);
		gesamtValue.setDiffHaendlerZiel80Perc(null);

		return gesamtValue;
	}

	private BCiForecastItemOTO getRegionValue(
			BCcRegionEO aRegionEO, List<BCiForecastItemOTO> aDistriktValuesList,
			List<BCcVertriebKanalEO> aVetriebKanalEOList, List<BCcModellSetEO> aModellSetEOList
	) {
		BCcgdForecastItemOTO regionValue = new BCcgdForecastItemOTO();
		regionValue.setIdItem(aRegionEO.getIdRegion());
		regionValue.setName(aRegionEO.getName());
		regionValue.setForecastWertNodeTyp(BCnForecastWertNodeTyp.REGION);
		regionValue.setLeaf(false);
		regionValue.setTooltip(null);
		regionValue.setExpanded(false);
		regionValue.setIdRFStichtagDistrikt(null);
		regionValue.setStatus(null);
		regionValue.setStatusText(null);

		/* LIST of VETREIB_KANALE for REGION */
		var vkList = getVertriebKanalListForRegion(aVetriebKanalEOList, aModellSetEOList, aDistriktValuesList);
		List<BCiForecastItemOTO> childrenList = new ArrayList<>();
		childrenList.addAll(vkList);
		childrenList.addAll(aDistriktValuesList);
		regionValue.setChildren(childrenList);

		/* LIST of MODELL_SET for REGION */
		regionValue.setModellSetWertValues(getModellSetWertValues(aModellSetEOList, vkList, null));

		regionValue.setDistriktZiel(getDistriktZiel(regionValue.getChildren()));
		regionValue.setHaendlerZiel(getHaendlerZiel(regionValue.getChildren()));
		regionValue.setHaendlerIst(getHaendlerIst(regionValue.getChildren()));

		var total = getTotal(regionValue.getModellSetWertValues(), false);
		var totalVorig = getTotal(regionValue.getModellSetWertValues(), true);

		regionValue.setTotal(total);
		regionValue.setTotalFCVorig(totalVorig);
		regionValue.setAnteilKanale(setAnteilKanale(total));
		regionValue.setAnteilKanaleFCVorig(setAnteilKanale(totalVorig));

		regionValue.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

		regionValue.setZielErreichung(calculateZielErreichung(regionValue.getTotal(), regionValue.getHaendlerZiel()));
		regionValue.setDiffHaendlerZiel(calculateDiffHaendlerZiel(regionValue.getTotal(), regionValue.getHaendlerZiel()));
		regionValue.setZielErreichungDistriktZiel(null);
		regionValue.setDiffDistriktZiel(null);
		regionValue.setZielErreichung80Perc(null);
		regionValue.setDiffHaendlerZiel80Perc(null);

		return regionValue;
	}

	private BCiForecastItemOTO getDistriktValue(
			BCcDistriktEO aDistriktEO,
			List<BCiForecastItemOTO> aHaendlerValueList,
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCcDistriktMVZEO> aDistriktMVZEOList,
			Optional<BCcRFStichtagDistriktEO> aRFStichtagDistrikt
	) {
		BCcgdForecastItemOTO distriktValue = new BCcgdForecastItemOTO();
		distriktValue.setIdItem(aDistriktEO.getIdDistrikt());
		distriktValue.setName("Distrikt " + aDistriktEO.getItemCode());
		distriktValue.setForecastWertNodeTyp(BCnForecastWertNodeTyp.DISTRIKT);
		distriktValue.setLeaf(false);
		distriktValue.setTooltip(null);
		distriktValue.setExpanded(false);
		distriktValue.setStatus(aRFStichtagDistrikt.isPresent()
				? aRFStichtagDistrikt.get().getStatus()
				: BCnRFStichtagDistriktStatus.IN_BEARBEITUNG);
		distriktValue.setIdRFStichtagDistrikt(aRFStichtagDistrikt.isPresent() ? aRFStichtagDistrikt.get().getIdRFStichtagDistrikt() : null);
		distriktValue.setStatusText(null);

		/* LIST of VETREIB_KANALE for DISTRIKT */
		var vkList = getVertriebKanalListForDistrikt(aVetriebKanalEOList, aModellSetEOList, aHaendlerValueList);
		List<BCiForecastItemOTO> childrenList = new ArrayList<>();
		childrenList.addAll(vkList);
		childrenList.addAll(aHaendlerValueList);
		distriktValue.setChildren(childrenList);

		/* list of modellset for DISTRIKT */
		distriktValue.setModellSetWertValues(getModellSetWertValues(aModellSetEOList, vkList, null));

		var distriktZiel = aDistriktMVZEOList.stream()
				.filter(l -> l.getIdDistrikt().equals(aDistriktEO.getIdDistrikt()))
				.findFirst();
		distriktValue.setDistriktZiel(distriktZiel.map(BCcDistriktMVZEO::getMvz).orElse(null));
		distriktValue.setHaendlerZiel(getHaendlerZiel(distriktValue.getChildren()));
		distriktValue.setHaendlerIst(getHaendlerIst(distriktValue.getChildren()));

		var total = getTotal(distriktValue.getModellSetWertValues(), false);
		var totalVorig = getTotal(distriktValue.getModellSetWertValues(), true);

		distriktValue.setTotal(total);
		distriktValue.setTotalFCVorig(totalVorig);

		distriktValue.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

		distriktValue.setAnteilKanale(setAnteilKanale(total));
		distriktValue.setAnteilKanaleFCVorig(setAnteilKanale(totalVorig));
		distriktValue.setZielErreichung(calculateZielErreichung(distriktValue.getTotal(), distriktValue.getHaendlerZiel()));
		distriktValue.setDiffHaendlerZiel(calculateDiffHaendlerZiel(distriktValue.getTotal(), distriktValue.getHaendlerZiel()));
		distriktValue.setZielErreichungDistriktZiel(null);
		distriktValue.setDiffDistriktZiel(null);
		distriktValue.setZielErreichung80Perc(null);
		distriktValue.setDiffHaendlerZiel80Perc(null);

		return distriktValue;
	}

	private BCiForecastItemOTO getHaendlerValue(
			BCcHaendlerEO aHaendlerEO,
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCcVertriebKanalModellSetEO> aVertriebKanalModellSetEOList,
			List<BCcRFForecastWertEO> aForecastWertEOList,
			List<BCcRFForecastWertEO> aForecastWertEOVorigList,
			List<BCcgdForeCastHaendlerMvzOTO> aHaendlerMvzEOList,
			List<BCcgdForecastHaendlerIstOTO> aHaendlerIstList,
			List<BCcgdForecastHaendlerModellSetIstOTO> aHaendlerModellSetIstList,
			List<BCcRFHaendlerDistriktZielEO> aRhdzList,
			boolean forErfassung
	) {
		BCcgdForecastItemOTO haendlerValue = new BCcgdForecastItemOTO();

		haendlerValue.setIdItem(aHaendlerEO.getIdHaendler());
		haendlerValue.setName("HDL " + aHaendlerEO.getNummer() + " " + aHaendlerEO.getName1());
		haendlerValue.setForecastWertNodeTyp(BCnForecastWertNodeTyp.HAENDLER);
		haendlerValue.setExpanded(false);
		haendlerValue.setStatus(null);
		haendlerValue.setIdRFStichtagDistrikt(null);
		haendlerValue.setStatusText(null);

		Long idRFHaendlerDistrictZiel = null;

		var rhdz = aRhdzList.stream().filter(m -> m.getIdDistrikt().equals(aHaendlerEO.getDistrictId())
				&& m.getIdHaendler().equals(aHaendlerEO.getIdHaendler())).findAny().orElse(null);

		if (!forErfassung) {
			if (rhdz != null) {
				idRFHaendlerDistrictZiel = rhdz.getIdRFHaendlerDistrictZiel();
			}
		}

		/* LIST of VETREIB_KANALE for HAENDLER */
		var vkList = getVertriebKanalListForHaendler(
				aVetriebKanalEOList,
				aModellSetEOList,
				aVertriebKanalModellSetEOList,
				aForecastWertEOList,
				aForecastWertEOVorigList,
				aHaendlerEO,
				idRFHaendlerDistrictZiel);
		haendlerValue.setChildren(vkList);

		haendlerValue.setLeaf(vkList.isEmpty());
		haendlerValue.setTooltip(null);

		/* LIST of MODELL_SET_IST FOR HAENDLER*/
		var modellSetIstList = aHaendlerModellSetIstList.stream()
				.filter(m -> m.getIdHaendler().equals(aHaendlerEO.getIdHaendler()))
				.collect(Collectors.toList());

		PostProcessModellSetIstList(modellSetIstList, rhdz, aHaendlerEO);

		/* LIST of MODELL_SET for HAENDLER */
		haendlerValue.setModellSetWertValues(getModellSetWertValues(aModellSetEOList, vkList, modellSetIstList));

		haendlerValue.setDistriktZiel(null);
		var mvz = aHaendlerMvzEOList.stream().filter(m -> m.getIdHaendler().equals(aHaendlerEO.getIdHaendler())).findAny().orElse(null);
		var mvzValue = postProcessRhdzValueBase(rhdz, (mvz != null ? mvz.getMvz().longValue() : null));

		haendlerValue.setHaendlerZiel(mvzValue.intValue());

		var haendlerIst = aHaendlerIstList.stream().filter(i -> i.getIdHaendler().equals(aHaendlerEO.getIdHaendler())).findFirst();
		haendlerValue.setHaendlerIst((haendlerIst != null && haendlerIst.isPresent()) ?
				//haendlerIst.get().getIst()
				postProcessRhdzValueBase(rhdz, haendlerIst.get().getIst())
				: 0);

		var total = getTotal(haendlerValue.getModellSetWertValues(), false);
		var totalVorig = getTotal(haendlerValue.getModellSetWertValues(), true);

		haendlerValue.setTotal(total);
		haendlerValue.setTotalFCVorig(totalVorig);

		haendlerValue.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

		haendlerValue.setAnteilKanale(setAnteilKanale(total));
		haendlerValue.setAnteilKanaleFCVorig(setAnteilKanale(totalVorig));
		haendlerValue.setZielErreichung(calculateZielErreichung(haendlerValue.getTotal(), haendlerValue.getHaendlerZiel()));
		haendlerValue.setDiffHaendlerZiel(calculateDiffHaendlerZiel(haendlerValue.getTotal(), haendlerValue.getHaendlerZiel()));
		haendlerValue.setZielErreichungDistriktZiel(null);
		haendlerValue.setDiffDistriktZiel(null);
		haendlerValue.setZielErreichung80Perc(null);
		haendlerValue.setDiffHaendlerZiel80Perc(null);

		return haendlerValue;
	}

	private Double setAnteilKanale(Integer aTotal)
	{
			if (aTotal>0)
				return 100D;
			else
				return null;
	}

	private void PostProcessModellSetIstList(
			List<BCcgdForecastHaendlerModellSetIstOTO> aModellSetIstList,
			BCcRFHaendlerDistriktZielEO aRhdz,
			BCcHaendlerEO aHaendler) {
		if (aRhdz != null) {

			for (var modellSetIst : aModellSetIstList) {
				var result = CountZielValue(aRhdz, modellSetIst.getIst());
				modellSetIst.setIst(result);
			}
		}
	}

	private Long CountZielValue(BCcRFHaendlerDistriktZielEO aRhdz, Long aValue) {
		var ziel = aRhdz.getZiel().intValue();
		var doubleValue = (double) aValue / (100 / (double) ziel);
		var result = (Long) Math.round(doubleValue);

		return result;
	}

	private Long getHaendlerIst(List<? extends BCiForecastItemOTO> aWertValuesList) {
		Long count = 0L;
		for (var wert : aWertValuesList) {
			count += (wert.getHaendlerIst() != null ? wert.getHaendlerIst() : 0L);
		}

		return count;
	}

	private Double calculateAnteilKanale(Integer aTotal, Integer aHaendlerTotal) {
		if (aTotal == null) {
			return 0D;
		}

		if (aHaendlerTotal == null || aHaendlerTotal == 0) {
			return 0D;
		}

		return ((double) aTotal / (double) aHaendlerTotal) * 100;
	}

	private Integer calculateDiffHaendlerZiel(Integer aTotal, Integer aHaendlerZiel) {
		if (aHaendlerZiel == null)
			aHaendlerZiel = 0;

		if (aTotal == null)
			aTotal = 0;

		return aTotal - aHaendlerZiel;
	}

	private Double calculateZielErreichung(Integer aTotal, Integer aHaendlerZiel) {
		if (aHaendlerZiel == null || aHaendlerZiel == 0)
			return null;

		if (aTotal == null)
			return null;

		return ((double) aTotal / (double) aHaendlerZiel) * 100;
	}

	private Integer getTotal(Map<Long, BCiForecastModellSetWertOTO> aModellSetWertList, boolean aIsVorig) {
		Integer count = 0;

		for (Map.Entry<Long, BCiForecastModellSetWertOTO> ms : aModellSetWertList.entrySet()) {
			if (aIsVorig)
				count += ms.getValue().getWertVorig() != null ? ms.getValue().getWertVorig() : 0;
			else
				count += ms.getValue().getWert() != null ? ms.getValue().getWert() : 0;
		}
		return count;
	}

	private Integer getDistriktZiel(List<? extends BCiForecastItemOTO> aWertValuesList) {
		Integer count = 0;
		for (var wert : aWertValuesList) {
			count += (wert.getDistriktZiel() != null ? wert.getDistriktZiel() : 0);
		}

		return count;
	}

	private Integer getHaendlerZiel(List<? extends BCiForecastItemOTO> aWertValuesList) {
		Integer count = 0;
		for (var wert : aWertValuesList) {
			count += (wert.getHaendlerZiel() != null ? wert.getHaendlerZiel() : 0);
		}

		return count;
	}

	private BCcgdForecastModellSetWertOTO getModellSetWertForHaendler(
			BCcVertriebKanalEO aVkEO,
			BCcModellSetEO aModellSetEO,
			List<BCcVertriebKanalModellSetEO> aVetriebKanalModellSetEOList,
			List<BCcRFForecastWertEO> aForecastWertEOList,
			List<BCcRFForecastWertEO> aForecastWertEOVorigList,
			BCcHaendlerEO aHaendlerEO,
			Long idRFHaendlerDistrictZiel
	) {
		BCcgdForecastModellSetWertOTO vkModellSetWertOTO = new BCcgdForecastModellSetWertOTO();

		vkModellSetWertOTO.setIdModellSet(aModellSetEO.getId());
		vkModellSetWertOTO.setIsAvailableForVetriebKanal(isModellSetAvailableForVetribKanal(
				aVetriebKanalModellSetEOList,
				aVkEO.getIdVertriebKanal(),
				aModellSetEO.getId()));
		vkModellSetWertOTO.setRetailIst(null);

		if (vkModellSetWertOTO.getIsAvailableForVetriebKanal()) {
			var wert = aForecastWertEOList.stream()
					.filter(w -> w.getIdHaendler().equals(aHaendlerEO.getIdHaendler())
							&& w.getIdVertriebKanal().equals(aVkEO.getIdVertriebKanal())
							&& w.getIdModellSet().equals(aModellSetEO.getId())
							&& (idRFHaendlerDistrictZiel == null || w.getIdRFHaendlerDistrictZiel() == null || w.getIdRFHaendlerDistrictZiel().equals(
							idRFHaendlerDistrictZiel))
					)
					.findFirst();

			if (wert.isPresent()) {
				vkModellSetWertOTO.setWert(wert.map(BCcRFForecastWertEO::getWert).orElse(null));
			}
			else {
				vkModellSetWertOTO.setWert(null);
			}

			var wertVorig = aForecastWertEOVorigList.stream()
					.filter(w -> w.getIdHaendler().equals(aHaendlerEO.getIdHaendler())
							&& w.getIdVertriebKanal().equals(aVkEO.getIdVertriebKanal())
							&& w.getIdModellSet().equals(aModellSetEO.getId())
							&& (idRFHaendlerDistrictZiel == null || w.getIdRFHaendlerDistrictZiel() == null || w.getIdRFHaendlerDistrictZiel().equals(
							idRFHaendlerDistrictZiel))
					)
					.findFirst();

			if (wertVorig.isPresent()) {
				vkModellSetWertOTO.setWertVorig(wertVorig.map(BCcRFForecastWertEO::getWert).orElse(null));
			}
			else {
				vkModellSetWertOTO.setWertVorig(null);
			}
			//vkModellSetWertOTO.setIdRFForecastWert(wert.map(BCcRFForecastWertEO::getIdRFForecastWert).orElse(null));
		}
		else {
			vkModellSetWertOTO.setWert(null);
			vkModellSetWertOTO.setWertVorig(null);
			//vkModellSetWertOTO.setIdRFForecastWert(null);
		}

		return vkModellSetWertOTO;
	}

	private BCcgdForecastModellSetWertOTO getModellSetWert(
			BCcVertriebKanalEO aVkEO,
			BCcModellSetEO aModellSetEO,
			List<? extends BCiForecastItemOTO> aWertValuesList) {
		BCcgdForecastModellSetWertOTO vkModellSetWertOTO = new BCcgdForecastModellSetWertOTO();

		vkModellSetWertOTO.setIdModellSet(aModellSetEO.getId());
		vkModellSetWertOTO.setIsAvailableForVetriebKanal(false);
		var wert = getVetribKanalWertForModellSet(aWertValuesList, aModellSetEO.getId(), aVkEO.getIdVertriebKanal(), false);
		vkModellSetWertOTO.setWert(wert);
		var wertVorig = getVetribKanalWertForModellSet(aWertValuesList, aModellSetEO.getId(), aVkEO.getIdVertriebKanal(), true);
		vkModellSetWertOTO.setWertVorig(wertVorig);
		vkModellSetWertOTO.setRetailIst(null);
		//vkModellSetWertOTO.setIdRFForecastWert(null);

		return vkModellSetWertOTO;
	}

	private Map<Long, BCiForecastModellSetWertOTO> getModellSetWertValuesForVertriebKanal(
			BCcVertriebKanalEO aVkEO,
			List<BCcModellSetEO> aModellSetEOList,
			List<? extends BCiForecastItemOTO> aWertList
	) {
		Map<Long, BCiForecastModellSetWertOTO> vkModellSetWertList = new HashMap<>();
		for (var modellSetEO : aModellSetEOList) {
			vkModellSetWertList.put(modellSetEO.getId(), getModellSetWert(aVkEO, modellSetEO, aWertList));
		}

		return vkModellSetWertList;
	}

	private List<BCiForecastItemOTO> getVertriebKanalListForGesamt(
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCiForecastItemOTO> aRegionValuesList
	) {
		List<BCiForecastItemOTO> vertriebKanalList = new ArrayList<>();
		int totalGesamt = 0;
		int totalGesamtVorig = 0;
		for (var vkEO : aVetriebKanalEOList) {
			var vk = new BCcgdForecastItemOTO();

			vk.setIdItem(vkEO.getIdVertriebKanal());
			vk.setName(vkEO.getName());
			vk.setTooltip(vkEO.getBeschreibung());
			vk.setForecastWertNodeTyp(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
			vk.setLeaf(true);
			vk.setExpanded(false);
			vk.setModellSetWertValues(getModellSetWertValuesForVertriebKanal(vkEO, aModellSetEOList, aRegionValuesList));

			vk.setChildren(null);
			vk.setHaendlerIst(null);
			vk.setIdRFStichtagDistrikt(null);
			vk.setStatus(null);
			vk.setStatusText(null);
			vk.setDistriktZiel(null);
			vk.setHaendlerZiel(null);
			int total = getTotal(vk.getModellSetWertValues(), false);
			vk.setTotal(total);
			totalGesamt += total;

			int totalVorig = getTotal(vk.getModellSetWertValues(), true);
			vk.setTotalFCVorig(totalVorig);
			totalGesamtVorig += totalVorig;

			vk.setVeraenderungFCVorigVsFCAktuell(total - totalVorig);

			vk.setAnteilKanaleFCVorig(null);

			vk.setAnteilKanale(null);
			vk.setDiffHaendlerZiel(null);
			vk.setZielErreichung(null);
			vk.setZielErreichungDistriktZiel(null);
			vk.setDiffDistriktZiel(null);
			vk.setZielErreichung80Perc(null);
			vk.setDiffHaendlerZiel80Perc(null);

			vertriebKanalList.add(vk);
		}
		for (BCiForecastItemOTO vk : vertriebKanalList) {
			var vkl = (BCcgdForecastItemOTO) vk;
			vkl.setAnteilKanale(calculateAnteilKanale(vk.getTotal(), totalGesamt));
			vkl.setAnteilKanaleFCVorig(calculateAnteilKanale(vk.getTotalFCVorig(), totalGesamtVorig));
		}
		return vertriebKanalList;
	}

	private List<BCiForecastItemOTO> getVertriebKanalListForRegion(
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCiForecastItemOTO> aDistriktValuesList
	) {
		List<BCiForecastItemOTO> vertriebKanalList = new ArrayList<>();
		int totalRegion = 0;
		int totalRegionVorig = 0;
		for (var vkEO : aVetriebKanalEOList) {
			var vk = new BCcgdForecastItemOTO();

			vk.setIdItem(vkEO.getIdVertriebKanal());
			vk.setName(vkEO.getName());
			vk.setTooltip(vkEO.getBeschreibung());
			vk.setForecastWertNodeTyp(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
			vk.setLeaf(true);
			vk.setExpanded(false);
			vk.setModellSetWertValues(getModellSetWertValuesForVertriebKanal(vkEO, aModellSetEOList, aDistriktValuesList));

			vk.setChildren(null);
			vk.setHaendlerIst(null);
			vk.setIdRFStichtagDistrikt(null);
			vk.setStatus(null);
			vk.setStatusText(null);
			vk.setDistriktZiel(null);
			vk.setHaendlerZiel(null);

			int total = getTotal(vk.getModellSetWertValues(), false);
			totalRegion += total;
			vk.setTotal(total);

			int totalVorig = getTotal(vk.getModellSetWertValues(), true);
			totalRegionVorig += totalVorig;
			vk.setTotalFCVorig(totalVorig);

			vk.setVeraenderungFCVorigVsFCAktuell(total - totalVorig);

			vk.setAnteilKanale(null);
			vk.setAnteilKanaleFCVorig(null);
			vk.setDiffHaendlerZiel(null);
			vk.setZielErreichung(null);
			vk.setZielErreichungDistriktZiel(null);
			vk.setDiffDistriktZiel(null);
			vk.setZielErreichung80Perc(null);
			vk.setDiffHaendlerZiel80Perc(null);

			vertriebKanalList.add(vk);
		}
		// calculate AnteilKanale
		for (BCiForecastItemOTO vk : vertriebKanalList) {
			var vkl = (BCcgdForecastItemOTO) vk;
			vkl.setAnteilKanale(calculateAnteilKanale(vk.getTotal(), totalRegion));
			vkl.setAnteilKanaleFCVorig(calculateAnteilKanale(vk.getTotalFCVorig(), totalRegionVorig));
		}
		return vertriebKanalList;
	}

	private List<BCiForecastItemOTO> getVertriebKanalListForDistrikt(
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCiForecastItemOTO> aHaendlerValueList
	) {
		List<BCiForecastItemOTO> vertriebKanaleList = new ArrayList<>();
		Integer totalDist = 0;
		Integer totalDistVorig = 0;
		for (var vkEO : aVetriebKanalEOList) {
			var vk = new BCcgdForecastItemOTO();

			vk.setIdItem(vkEO.getIdVertriebKanal());
			vk.setName(vkEO.getName());
			vk.setTooltip(vkEO.getBeschreibung());
			vk.setForecastWertNodeTyp(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
			vk.setLeaf(true);
			vk.setExpanded(false);
			vk.setModellSetWertValues(getModellSetWertValuesForVertriebKanal(vkEO, aModellSetEOList, aHaendlerValueList));

			vk.setChildren(null);
			vk.setHaendlerIst(null);
			vk.setIdRFStichtagDistrikt(null);
			vk.setStatus(null);
			vk.setStatusText(null);
			vk.setDistriktZiel(null);
			vk.setHaendlerZiel(null);

			int total = getTotal(vk.getModellSetWertValues(), false);
			vk.setTotal(total);
			totalDist += total;

			int totalVorig = getTotal(vk.getModellSetWertValues(), true);
			vk.setTotalFCVorig(totalVorig);
			totalDistVorig += totalVorig;

			vk.setVeraenderungFCVorigVsFCAktuell(total - totalVorig);

			vk.setAnteilKanale(null);
			vk.setAnteilKanaleFCVorig(null);
			vk.setDiffHaendlerZiel(null);
			vk.setZielErreichung(null);
			vk.setZielErreichungDistriktZiel(null);
			vk.setDiffDistriktZiel(null);
			vk.setZielErreichung80Perc(null);
			vk.setDiffHaendlerZiel80Perc(null);

			vertriebKanaleList.add(vk);
		}
		// calculate AnteilKanale
		for (BCiForecastItemOTO vk : vertriebKanaleList) {
			var vkl = (BCcgdForecastItemOTO) vk;
			vkl.setAnteilKanale(calculateAnteilKanale(vk.getTotal(), totalDist));
			vkl.setAnteilKanaleFCVorig(calculateAnteilKanale(vk.getTotalFCVorig(), totalDistVorig));
		}
		return vertriebKanaleList;
	}

	private List<BCiForecastItemOTO> getVertriebKanalListForHaendler(
			List<BCcVertriebKanalEO> aVetriebKanalEOList,
			List<BCcModellSetEO> aModellSetEOList,
			List<BCcVertriebKanalModellSetEO> aVetriebKanalModellSetEOList,
			List<BCcRFForecastWertEO> aForecastWertEOList,
			List<BCcRFForecastWertEO> aForecastWertEOVorigList,
			BCcHaendlerEO aHaendlerEO,
			Long idRFHaendlerDistrictZiel) {
		List<BCiForecastItemOTO> vertriebKanaleList = new ArrayList<>();
		Integer totalHeandler = 0;
		for (var vkEO : aVetriebKanalEOList) {
			BCcgdForecastItemOTO vk = new BCcgdForecastItemOTO();

			vk.setIdItem(vkEO.getIdVertriebKanal());
			vk.setName(vkEO.getName());
			vk.setTooltip(vkEO.getBeschreibung());
			vk.setForecastWertNodeTyp(BCnForecastWertNodeTyp.VERTRIEB_KANAL);
			vk.setLeaf(true);
			vk.setExpanded(false);

			Map<Long, BCiForecastModellSetWertOTO> vkModellSetWertList = new HashMap<>();
			for (var modellSetEO : aModellSetEOList) {
				vkModellSetWertList.put(
						modellSetEO.getId(),
						getModellSetWertForHaendler(
								vkEO,
								modellSetEO,
								aVetriebKanalModellSetEOList,
								aForecastWertEOList,
								aForecastWertEOVorigList,
								aHaendlerEO,
								idRFHaendlerDistrictZiel));
			}
			vk.setModellSetWertValues(vkModellSetWertList);
			vk.setChildren(null);
			vk.setHaendlerIst(null);
			vk.setIdRFStichtagDistrikt(null);
			vk.setStatus(null);
			vk.setStatusText(null);
			vk.setDistriktZiel(null);
			vk.setHaendlerZiel(null);
			Integer total = getTotal(vkModellSetWertList, false);
			totalHeandler += total;
			vk.setTotal(total);
			var totalVorig = getTotal(vkModellSetWertList, true);
			vk.setTotalFCVorig(totalVorig);

			vk.setVeraenderungFCVorigVsFCAktuell((total == null ? 0 : total) - (totalVorig == null ? 0 : totalVorig));

			vk.setAnteilKanale(null);
			vk.setAnteilKanaleFCVorig(null);
			vk.setDiffHaendlerZiel(null);
			vk.setZielErreichung(null);
			vk.setZielErreichungDistriktZiel(null);
			vk.setDiffDistriktZiel(null);
			vk.setZielErreichung80Perc(null);
			vk.setDiffHaendlerZiel80Perc(null);
			vertriebKanaleList.add(vk);
		}

		// calculate AnteilKanale
		for (BCiForecastItemOTO vk : vertriebKanaleList) {
			var vkl = (BCcgdForecastItemOTO) vk;
			vkl.setAnteilKanale(calculateAnteilKanale(vk.getTotal(), totalHeandler));
			vkl.setAnteilKanaleFCVorig(calculateAnteilKanale(vk.getTotalFCVorig(), totalHeandler));
		}

		return vertriebKanaleList;
	}

	private List<BCiForecastModellSetOTO> getModellSetList(List<BCcModellSetEO> aModellSetEOList) {
		List<BCiForecastModellSetOTO> modellSetList = new ArrayList<>();

		for (var modellSetEO : aModellSetEOList) {
			BCcgdForecastModellSetOTO modellSetWertOTO = new BCcgdForecastModellSetOTO();
			modellSetWertOTO.setIdModellSet(modellSetEO.getId());
			modellSetWertOTO.setModellSetName(modellSetEO.getName());
			modellSetList.add(modellSetWertOTO);
		}

		return modellSetList;
	}

	private Map<Long, BCiForecastModellSetWertOTO> getModellSetWertValues(
			List<BCcModellSetEO> aModellSetEOList,
			List<BCiForecastItemOTO> aVertriebKanalList,
			List<BCcgdForecastHaendlerModellSetIstOTO> modellSetIstList
	) {
		Map<Long, BCiForecastModellSetWertOTO> modellSetWerValues = new HashMap<>();

		for (var modellSetEO : aModellSetEOList) {
			BCcgdForecastModellSetWertOTO modellSetWertOTO = new BCcgdForecastModellSetWertOTO();
			modellSetWertOTO.setIdModellSet(modellSetEO.getId());
			modellSetWertOTO.setWert(getWertForModellSetFromVertriebKanaleList(aVertriebKanalList, modellSetEO.getId(), false));

			modellSetWertOTO.setWertVorig(getWertForModellSetFromVertriebKanaleList(aVertriebKanalList, modellSetEO.getId(), true));

			//modellSetWertOTO.setIdRFForecastWert(null);
			modellSetWertOTO.setIsAvailableForVetriebKanal(false);

			Long retailIst = 0L;
			if (modellSetIstList != null) {
				var msIst = modellSetIstList.stream()
						.filter(m -> m.getIdModellSet().equals(modellSetEO.getId()))
						.findAny();

				retailIst = msIst.isPresent() ? msIst.get().getIst() : 0;
			}
			modellSetWertOTO.setRetailIst(retailIst);

			modellSetWerValues.put(modellSetEO.getId(), modellSetWertOTO);
		}

		return modellSetWerValues;
	}

	private Boolean isModellSetAvailableForVetribKanal(
			List<BCcVertriebKanalModellSetEO> aVetriebKanalModellSetEOList,
			Long aIdVertriebKanal,
			Long aModellSetId) {
		var result = aVetriebKanalModellSetEOList.stream()
				.anyMatch(vm -> vm.getIdVertriebKanal().equals(aIdVertriebKanal) && vm.getIdModellSet().equals(aModellSetId));

		return result;
	}

	private Integer getVetribKanalWertForModellSet(
			List<? extends BCiForecastItemOTO> aWertList,
			Long aModellSetId,
			Long aVetriebKanalId,
			boolean aIsVorig) {
		Integer count = 0;

		for (var wertOTO : aWertList) {
			var vertrieb = wertOTO.getChildren().stream()
					.filter(vk -> vk.getForecastWertNodeTyp().equals(BCnForecastWertNodeTyp.VERTRIEB_KANAL))
					.filter(vk -> vk.getIdItem().equals(aVetriebKanalId))
					.findAny();

			if (vertrieb.isPresent()) {
				var modellSet = vertrieb.get().getModellSetWertValues().get(aModellSetId);

				if (modellSet != null) {
					if (aIsVorig)
						count += (modellSet.getWertVorig() == null ? 0 : modellSet.getWertVorig());
					else
						count += (modellSet.getWert() == null ? 0 : modellSet.getWert());
				}
			}
		}

		return count;
	}

	private Integer getWertForModellSetFromVertriebKanaleList(List<BCiForecastItemOTO> aVertriebKanaleList, Long aModellSetId, boolean aIstVorig) {
		Integer count = null;
		for (var vk : aVertriebKanaleList) {
			var modellSet = vk.getModellSetWertValues().get(aModellSetId);

			if (modellSet != null) {
				if (aIstVorig)
					count = (count == null ? 0 : count) + (modellSet.getWertVorig() == null ? 0 : modellSet.getWertVorig());
				else
					count = (count == null ? 0 : count) + (modellSet.getWert() == null ? 0 : modellSet.getWert());
			}
		}
		return count;
	}

	private BCiFilterDataOTO getFilterData(Boolean aAddPlusMonth) {
		var stichtag = retailForecastDAO.getLastStichtag();
		var stichtagYearList = retailForecastDAO.getStichtagYearList();
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());

		BCcgdFilterDataOTO defaultData = new BCcgdFilterDataOTO();

		var monthId = stichtag != null ? stichtag.getMonat() : cal.get(Calendar.MONTH) + 1;
		defaultData.setMonat(BCnMonat.findItemByMonatId(monthId));
		defaultData.setYear(stichtag != null ? stichtag.getJahr() : cal.get(Calendar.YEAR));
		defaultData.setIdRFStichtag(stichtag != null ? stichtag.getIdRFStichtag() : null);

		List<BCiStichtagYearOTO> yearList = new ArrayList<>();
		var currentYear = cal.get(Calendar.YEAR);
		var currentMonth = cal.get(Calendar.MONTH) + 1;

		if (stichtagYearList.size() == 0) {
			BCcgdStichtagYearOTO yearOTO = new BCcgdStichtagYearOTO();
			yearOTO.setJahr(currentYear);
			yearOTO.setMaxMonat(currentMonth == 12 ? 12 : currentMonth + 1);
			yearList.add(yearOTO);

			if (aAddPlusMonth && currentMonth == 12) {
				BCcgdStichtagYearOTO yearNextOTO = new BCcgdStichtagYearOTO();
				yearNextOTO.setJahr(currentYear + 1);
				yearNextOTO.setMaxMonat(1);
				yearList.add(yearNextOTO);
			}
		}
		else {
			for (Integer year : stichtagYearList) {
				int plusMonth = aAddPlusMonth ? 1 : 0;
				BCcgdStichtagYearOTO yearOTO = new BCcgdStichtagYearOTO();
				yearOTO.setJahr(year);
				// if previous year max monat will be 12, if currentyear monat will be current monat (+1), if next year monat will be january
				yearOTO.setMaxMonat((year < currentYear || (year == currentYear && currentMonth == 12))
						? 12
						: year == currentYear
								? currentMonth + plusMonth
								: 1);
				yearList.add(yearOTO);
			}

			var existNextYear = stichtagYearList.stream().filter(y -> y == (currentYear + 1)).count();
			if (aAddPlusMonth && currentMonth == 12 && existNextYear == 0) {
				BCcgdStichtagYearOTO yearNextOTO = new BCcgdStichtagYearOTO();
				yearNextOTO.setJahr(currentYear + 1);
				yearNextOTO.setMaxMonat(1);
				yearList.add(yearNextOTO);
			}
		}

		defaultData.setYearList(yearList);

		return defaultData;
	}
}
