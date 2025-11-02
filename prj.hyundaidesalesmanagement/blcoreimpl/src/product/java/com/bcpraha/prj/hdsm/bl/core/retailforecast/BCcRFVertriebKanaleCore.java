package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdStichtagYearOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalItemITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagYearOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalItemITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcVertriebKanalEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcVertriebKanalModellSetEO;

/**
 * <p>
 * Title: {@link BCcRFVertriebKanaleCore}
 * </p>
 * <p>
 * Description: BCcVertriebKanaleCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/24/2020 2:15 PM
 */
@Service
public class BCcRFVertriebKanaleCore implements BCiRFVertriebKanaleCore {

	@Autowired
	private BCiRetailForecastSecurityResolver forecastSecurityResolver;

	@Autowired
	private BCiRetailForecastDAO retailForecastDAO;

	@Autowired
	private BCiCommonPlanerDAO commonPlanerDAO;

	@Override
	public BCiVertriebKanalOTO getVertriebKanalList(
			BCiVertriebKanalListParamsITO aParams, BCiSessionBenutzer aSessionBenutzer) {

		var monat = aParams.getMonat();

		BCcgdVertriebKanalOTO result = new BCcgdVertriebKanalOTO();
		result.setJahr(aParams.getYear());
		result.setMonat(monat);

		List<BCcVertriebKanalEO> kanalListEO = retailForecastDAO.getVertriebKanalList(aParams.getYear(), monat.getIdMonat());
		List<BCcVertriebKanalModellSetEO> kanalModellSetListYearMonat = retailForecastDAO.getVertriebKanalModellSetListForYearMonat(
				aParams.getYear(),
				monat.getIdMonat());

		List<BCiVertriebKanalItemOTO> list = new ArrayList<>();

		for (BCcVertriebKanalEO kanalEO : kanalListEO) {
			BCcgdVertriebKanalItemOTO item = new BCcgdVertriebKanalItemOTO();
			item.setIdVertriebKanal(kanalEO.getIdVertriebKanal());
			item.setBeschreibung(kanalEO.getBeschreibung());
			item.setName(kanalEO.getName());
			item.setTyp(kanalEO.getTyp());
			item.setSortierungIndex(kanalEO.getSortierungIndex());
			List<BCcVertriebKanalModellSetEO> kanalModellSetList = kanalModellSetListYearMonat.stream()
					.filter(ms -> ms.getIdVertriebKanal().equals(kanalEO.getIdVertriebKanal()))
					.collect(Collectors.toList());

			item.setModellSetIdList(this.getModellSetListForVertriebKanal(kanalModellSetList));

			item.setObjectState(BCnListItemState.UNCHANGED);

			list.add(item);
		}

		result.setVertriebKanalList(list);
		result.setVetriebKanalBearbeiten(forecastSecurityResolver.resolveVertriebKanalModifingPermissionLevel(aSessionBenutzer));
		result.setVetriebKanalCopieren(
				monat == BCnMonat.JANUAR ? BCnPermissionLevel.DISABLED :
				forecastSecurityResolver.resolveVertriebKanalModifingPermissionLevel(aSessionBenutzer));

		return result;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getModelSetList(int aJahr) {
		List<BCcModellSetEO> modellSetEOList = this.retailForecastDAO.getModelSetListForRetailForecasting(aJahr);

		return this.getModellSetListForYear(modellSetEOList);
	}

	@Override
	public void modifyVertriebKanalList(BCiVertriebKanalITO aData) {
		for (BCiVertriebKanalItemITO item : aData.getVertriebKanalList()) {
			switch (item.getObjectState()) {
			case DELETED:
				deleteVertriebKanal(item);
				break;
			case INSERTED:
				BCcVertriebKanalEO newVetriebKanal = fillVertriebKanalEOFromITO(aData, new BCcVertriebKanalEO(), item);
				BCcVertriebKanalEO insertedVertriebKanalEO = retailForecastDAO.insertVertriebKanal(newVetriebKanal);
				updateVertriebKanalModellSetList(insertedVertriebKanalEO, item.getModellSetIdList());
				break;
			case UPDATED:
				BCcVertriebKanalEO updatedVetriebKanal = fillVertriebKanalEOFromITO(
						aData,
						retailForecastDAO.getVertriebKanal(item.getIdVertriebKanal()),
						item);
				retailForecastDAO.updateVertriebKanal(updatedVetriebKanal);
				updateVertriebKanalModellSetList(updatedVetriebKanal, item.getModellSetIdList());
				break;
			}
		}
	}

	private void deleteVertriebKanal(BCiVertriebKanalItemITO item) {
		var forecastWertList = retailForecastDAO.getRFForecastWertForVertriebKanal(item.getIdVertriebKanal());

		if (forecastWertList.size() > 0) {
			var text = BCsLocalizator.getText(BCrgHDSMBundle.THE_CHANNEL___0___CANNOT_BE_DELETED_BECAUSE_FORECAST_VALUES);

			text = text.replace("{0}", item.getName());

			throw new BCxLocalizableException(text, null);
		}

		if(retailForecastDAO.IsExistRfLimitForVertriebKanal(item.getIdVertriebKanal())){
			var text = BCsLocalizator.getText(BCrgHDSMBundle.DIESER_KANAL_KANN_NICHT_GELOSCHT_WERDEN__DA_FUR_DIESEN_MONA);

			throw new BCxLocalizableException(text, null);
		}
		BCcVertriebKanalEO deletedVetriebKanal = retailForecastDAO.getVertriebKanal(item.getIdVertriebKanal());
		retailForecastDAO.deleteVertriebKanal(deletedVetriebKanal);
	}

	@Override
	public void copyVertriebKanalList(BCiVertriebKanalCopyParamsITO aParams, BCiSessionBenutzer aSessionBenutzer) {

		if (!aParams.getSourceJahr().equals(aParams.getTargetJahr())) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.CHANNELS_CANNOT_BE_COPIED_FOR_MORE_THAN_ONE_YEAR_), null);
		}

		BCcgdVertriebKanalListParamsITO aListParams = new BCcgdVertriebKanalListParamsITO();
		aListParams.setYear(aParams.getSourceJahr());
		aListParams.setMonat(aParams.getSourceMonat());
		var allSourceVertriebKanalList = this.getVertriebKanalList(aListParams, aSessionBenutzer);

		var stichtag = retailForecastDAO.getLastStichtagForYearMonth(aParams.getTargetJahr(), aParams.getTargetMonat().getIdMonat());
		if (stichtag != null && stichtag.getDatumAbgeschlossen() != null) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.THE_STICHTAG_FOR_THE_YEAR_AND_MONTH_IS_OVER__CANNOT_COPY_VE),
					null);
		}

		var existVetriebKanale = retailForecastDAO.getExistVetriebKanaleForYearMonat(
				aParams.getTargetJahr(),
				aParams.getTargetMonat().getIdMonat());
		if (existVetriebKanale && !aParams.getOverride()) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.VERTRIEB_KANALE_ALREADY_EXISTS_FOR_THE_TARGET_YEAR_AND_MONT),
					null);
		}

		var existForecastData = retailForecastDAO.getExistForecastWertForYearMonat(
				aParams.getTargetJahr(),
				aParams.getTargetMonat().getIdMonat());
		if (existForecastData) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.FORECAST_DATA_ALREADY_EXISTS_FOR_THE_TARGET_YEAR__MONTH___T),
					null);
		}

		if (aParams.getTargetJahr() < BCsHMDDateUtils.getCurrentYear()) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.CANNOT_COPY_CHANNELS_TO_THE_PREVIOUS_YEAR_), null);
		}

		// delete vk
		if (aParams.getOverride()) {
			retailForecastDAO.deleteVertriebKanalsOverrideCopying(aParams.getTargetJahr(), aParams.getTargetMonat().getIdMonat());
		}

		BCcgdVertriebKanalITO aData = new BCcgdVertriebKanalITO();
		aData.setJahr(aParams.getTargetJahr());
		aData.setMonat(aParams.getTargetMonat());

		for (BCiVertriebKanalItemOTO vk : allSourceVertriebKanalList.getVertriebKanalList()) {
			// not copy standart vk if no
			if (aParams.getCopyStandard() == false && vk.getTyp().equals(BCnVertriebKanalTyp.STANDARD)) {
				continue;
			}

			if (aParams.getCopyOptional() == false && vk.getTyp().equals(BCnVertriebKanalTyp.OPTIONAL)) {
				continue;
			}

			var vkItemITO = fillVertriebKanalITOFromOTO(vk);
			BCcVertriebKanalEO newVetriebKanal = fillVertriebKanalEOFromITO(aData, new BCcVertriebKanalEO(), vkItemITO);
			BCcVertriebKanalEO insertedVertriebKanalEO = retailForecastDAO.insertVertriebKanal(newVetriebKanal);
			updateVertriebKanalModellSetList(insertedVertriebKanalEO, vkItemITO.getModellSetIdList());
		}
	}

	@Override
	public BCiVertriebKanalFilterDataOTO getVertriebKanalFilterData(Boolean aAddPlusMonth) {
		var result = this.getDefaultFilterData(aAddPlusMonth);
		BCcgdVertriebKanalFilterDataOTO defaultData = new BCcgdVertriebKanalFilterDataOTO();

		defaultData.setIdRFStichtag(result.getIdRFStichtag());
		defaultData.setMonat(result.getMonat());
		defaultData.setYear(result.getYear());

		return defaultData;
	}

	@Override
	public List<Integer> getFilterDataYearList4Combo(Boolean aAddPlusMonth) {
		var result = retailForecastDAO.getVertribKanalYearList();

		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());
		int currentYear = cal.get(Calendar.YEAR);
		int currentMonth = cal.get(Calendar.MONTH) + 1;
		int currentYearPlus1 = currentYear + 1;

		var existCurrentYearInList = result.stream().anyMatch(y -> y.equals(currentYear));

		if (!existCurrentYearInList) {
			result.add(currentYear);
		}

		var existCurrentYearPlus1InList = result.stream().anyMatch(y -> y.equals(currentYearPlus1));
		if (currentMonth == BCnMonat.DEZEMBER.getIdMonat() && !existCurrentYearPlus1InList) {
			result.add(currentYearPlus1);
		}

		return result.stream().sorted((a, b) -> a > b ? -1 : 1).collect(Collectors.toList());
	}

	@Override
	public List<BCnMonat> getVertriebKanalCopyMonthList4Combo(BCnMonat aMonth)
	{
			var mId = aMonth.getIdMonat();
			if (mId == 1)
				return null;

			List<BCnMonat> listMonth = new ArrayList<>();

		for (var monthId = 1; monthId < mId; monthId++) {
			BCnMonat month = BCnMonat.findItemByMonatId(monthId);
			listMonth.add(month);
		}

		return listMonth;
	}

	@Override
	public List<BCnMonat> getFilterDataMonthList4Combo(Boolean aAddPlusMonth, int aJahr) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());
		int currentYear = cal.get(Calendar.YEAR);
		int currentMonth = cal.get(Calendar.MONTH) + 1;
		int currentMonthPlus1 = currentMonth + 1;
		List<BCnMonat> listMonth = new ArrayList<>();

		if (aJahr < currentYear) {
			for (var i = 0; i < 12; i++) {
				var monthId = i + 1;
				BCnMonat month = BCnMonat.findItemByMonatId(monthId);
				listMonth.add(month);
			}
			return listMonth;
		}
		else if (aJahr == currentYear) {
			for (var i = 0; i < currentMonthPlus1; i++) {
				var monthId = i + 1;
				BCnMonat month = BCnMonat.findItemByMonatId(monthId);
				listMonth.add(month);
			}
			return listMonth;
		}

		return listMonth;
	}

	/* PRIVATE METHODS */
	private List<Long> getModellSetListForVertriebKanal(List<BCcVertriebKanalModellSetEO> aKanalModellSetList) {

		List<Long> list = new ArrayList<>();

		if (aKanalModellSetList != null && aKanalModellSetList.size() > 0) {
			for (BCcVertriebKanalModellSetEO kanalModellSet : aKanalModellSetList) {
				list.add(kanalModellSet.getIdModellSet());
			}
		}

		return list;
	}

	private List<BCiCommonLongAndStringOTO> getModellSetListForYear(List<BCcModellSetEO> aModellSetEOList) {
		List<BCiCommonLongAndStringOTO> list = new ArrayList<>();

		if (aModellSetEOList != null && aModellSetEOList.size() > 0) {
			for (BCcModellSetEO modellSetEO : aModellSetEOList) {
				BCcgdCommonLongAndStringOTO item = new BCcgdCommonLongAndStringOTO();
				item.setId(modellSetEO.getId());
				item.setText(modellSetEO.getName());
				list.add(item);
			}
		}

		return list;
	}

	private BCcVertriebKanalEO fillVertriebKanalEOFromITO(
			BCiVertriebKanalITO aData,
			BCcVertriebKanalEO aVertriebKanalEO,
			BCiVertriebKanalItemITO aVertriebKanal) {
		if (aVertriebKanalEO == null) {
			throw new IllegalStateException("Unknown Vertrieb kanal.");
		}

		aVertriebKanalEO.setJahr(aData.getJahr());
		aVertriebKanalEO.setMonat(aData.getMonat().getIdMonat());
		aVertriebKanalEO.setName(aVertriebKanal.getName());
		aVertriebKanalEO.setBeschreibung(aVertriebKanal.getBeschreibung());
		aVertriebKanalEO.setSortierungIndex(aVertriebKanal.getSortierungIndex());
		aVertriebKanalEO.setTyp(aVertriebKanal.getTyp());

		return aVertriebKanalEO;
	}

	private void updateVertriebKanalModellSetList(BCcVertriebKanalEO aVertriebKanalEO, List<Long> aModellSetList) {
		List<BCcVertriebKanalModellSetEO> savedVertriebKanalModellSetList = retailForecastDAO.getVertriebKanalModellSetList(aVertriebKanalEO.getIdVertriebKanal());
		var forecastWertList = retailForecastDAO.getRFForecastWertForVertriebKanal(aVertriebKanalEO.getIdVertriebKanal());
		var vertriebKanalModellSetList = retailForecastDAO.getVertriebKanalModellSetsExistsForRfLimits(aVertriebKanalEO.getIdVertriebKanal());

		// delete all deleted VertriebKanalModellSet
		for (BCcVertriebKanalModellSetEO savedVKMS : savedVertriebKanalModellSetList) {
			if (aModellSetList.stream().noneMatch(ms -> ms.equals(savedVKMS.getIdModellSet()))) {
				if (forecastWertList.stream().anyMatch(fw -> fw.getIdModellSet().equals(savedVKMS.getIdModellSet()))
						|| vertriebKanalModellSetList.stream().anyMatch(fw -> fw.getIdModellSet().equals(savedVKMS.getIdModellSet()))
				) {
					throw new BCxLocalizableException(
							BCsLocalizator.getText(BCrgHDSMBundle.THE_MODELLSET_CANNOT_BE_DELETED_FROM_VETRIEB_CANNEL_BECAUSE),
							null);
				}

				retailForecastDAO.deleteVertriebKanalModellSet(savedVKMS);
			}
		}

		// insert new VertriebKanalModellSet
		for (Long newVKMSId : aModellSetList) {
			if (savedVertriebKanalModellSetList.stream().noneMatch(ms -> ms.getIdModellSet().equals(newVKMSId))) {
				BCcVertriebKanalModellSetEO insertedVertriebKanalModellSetEO = new BCcVertriebKanalModellSetEO();
				BCcModellSetEO modellSetEO = commonPlanerDAO.getModellSetEO(newVKMSId);
				insertedVertriebKanalModellSetEO.setModellSet(modellSetEO);
				insertedVertriebKanalModellSetEO.setVertriebKanal(aVertriebKanalEO);
				retailForecastDAO.insertVertriebKanalModellSet(insertedVertriebKanalModellSetEO);
			}
		}
	}

	private BCcgdVertriebKanalItemITO fillVertriebKanalITOFromOTO(BCiVertriebKanalItemOTO oto) {
		BCcgdVertriebKanalItemITO ito = new BCcgdVertriebKanalItemITO();
		ito.setBeschreibung(oto.getBeschreibung());
		ito.setIdVertriebKanal(oto.getIdVertriebKanal());
		ito.setName(oto.getName());
		ito.setSortierungIndex(oto.getSortierungIndex());
		ito.setTyp(oto.getTyp());
		ito.setObjectState(BCnListItemState.INSERTED);

		List<Long> modellList = new ArrayList<>();
		for (var modelItemId : oto.getModellSetIdList()) {
			modellList.add(modelItemId);
		}
		ito.setModellSetIdList(modellList);

		return ito;
	}

	private BCiFilterDataOTO getDefaultFilterData(Boolean aAddPlusMonth) {
		var plusOne = aAddPlusMonth ? 1 : 0;
		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());

		BCcgdFilterDataOTO defaultData = new BCcgdFilterDataOTO();

		var monthId = cal.get(Calendar.MONTH) + 1;
		defaultData.setMonat(BCnMonat.findItemByMonatId(monthId + plusOne));
		defaultData.setYear(cal.get(Calendar.MONTH) == Calendar.DECEMBER ? cal.get(Calendar.YEAR) + plusOne : cal.get(Calendar.YEAR));
		defaultData.setIdRFStichtag(null);

		var kanaleYyearList = retailForecastDAO.getVertribKanalYearList();
		List<BCiStichtagYearOTO> yearList = new ArrayList<>();
		var currentYear = cal.get(Calendar.YEAR);
		var currentMonth = cal.get(Calendar.MONTH) + 1;
		if (kanaleYyearList.size() == 0) {
			BCcgdStichtagYearOTO yearOTO = new BCcgdStichtagYearOTO();
			yearOTO.setJahr(currentYear);
			yearOTO.setMaxMonat(currentMonth);
			yearList.add(yearOTO);

			if (currentYear != defaultData.getYear()) {
				BCcgdStichtagYearOTO defaultOTO = new BCcgdStichtagYearOTO();
				defaultOTO.setJahr(defaultData.getYear());
				defaultOTO.setMaxMonat(defaultData.getMonat().getIdMonat());
				yearList.add(yearOTO);
			}

		}
		else {
			for (Integer year : kanaleYyearList) {
				//int plusMonth = aAddPlusMonth ? 1 : 0;
				BCcgdStichtagYearOTO yearOTO = new BCcgdStichtagYearOTO();
				yearOTO.setJahr(year);
				// if previous year max monat will be 12, if currentyear monat will be current monat (+1), if next year monat will be january
				yearOTO.setMaxMonat((year < currentYear || (year == currentYear && currentMonth == 12))
						? 12
						: year == currentYear
								? currentMonth + plusOne
								: 1);
				yearList.add(yearOTO);
			}

			var existNextYear = yearList.stream().filter(y -> y.getJahr() == (currentYear + 1)).count();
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
