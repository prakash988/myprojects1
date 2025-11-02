package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnPortletGraphCheckmark;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdDistriktListOfRFStichtagDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForeCastHaendlerMvzOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdRfForecastWertIdValueOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdStichtagPortletOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagPortletOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcDistriktMVZEO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFStichtagEO;

/**
 * <p>
 * Title: {@link BCcRFPortletCore}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.01.2021 12:58
 */

@Service
public class BCcRFPortletCore implements BCiRFPortletCore {

	@Autowired
	private BCiRetailForecastDAO retailForecastDAO;

	@Autowired
	private BCiRegionDistrictDAO regionDistrictDAO;

	@Autowired
	private BCiRetailForecastCore retailForecastCore;

	@Autowired
	private BCiSession session;

	public List<BCiStichtagPortletOTO> getAlleStichtageList() {
		var stichtagList = retailForecastDAO.getAllStichtageList();

		List<BCiStichtagPortletOTO> list = new ArrayList<>();

		if (stichtagList != null && stichtagList.size() > 0) {
			for (BCcRFStichtagEO stichtag : stichtagList) {
				var item = new BCcgdStichtagPortletOTO();
				item.setIdStichtag(stichtag.getIdRFStichtag());
				item.setStichtagText(stichtag.getMonatStichtag());
				item.setJahr(stichtag.getJahr());
				list.add(item);
			}
		}

		return list;
	}

	@Override
	public List<BCnForecastGeoTyp> getGeoTypeList() {

		var enumValues = new ArrayList<BCnForecastGeoTyp>(EnumSet.allOf(BCnForecastGeoTyp.class));

		return enumValues;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getRegionList() {
		var regionEOList = regionDistrictDAO.getAvailableRegionList();
		List<BCiCommonLongAndStringOTO> list = new ArrayList<>();

		regionEOList.sort(Comparator.comparing(BCcRegionEO::getName));

		if (regionEOList != null && regionEOList.size() > 0) {
			for (var region : regionEOList) {
				var item = new BCcgdCommonLongAndStringOTO();
				item.setId(region.getIdRegion());
				item.setText(region.getName());
				list.add(item);
			}
		}

		return list;
	}

	/*
	@Override
	public List<BCiCommonLongAndStringOTO> getDistriktList() {
		var distriktEOList = regionDistrictDAO.getAvailableDistriktList();
		List<BCiCommonLongAndStringOTO> list = new ArrayList<>();

		distriktEOList.sort(Comparator.comparing(BCcDistriktEO::getCodeName));

		if (distriktEOList != null && distriktEOList.size() > 0) {
			for (var region : distriktEOList)
			{
				var item = new BCcgdCommonLongAndStringOTO();
				item.setId(region.getIdRegion());
				item.setText(region.getItemCode());
				list.add(item);
			}
		}

		return list;
	}
	*/

	private String getCheckmarkTooltip(String aCheckmarkUsername, Date aCheckmarkConfirmedDate) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

		String tooltip = null;

		if (aCheckmarkUsername != null && aCheckmarkConfirmedDate != null) {
			tooltip = BCsLocalizator.getText(BCrgHDSMBundle.__ABGEGEBEN_VON__0__AM__1_);
			tooltip = tooltip.replace("{0}",aCheckmarkUsername);
			tooltip = tooltip.replace("{1}",formatter.format(aCheckmarkConfirmedDate));
		}
		else if (aCheckmarkConfirmedDate != null) {
			tooltip = BCsLocalizator.getText(BCrgHDSMBundle.__ABGEGEBEN_AM__0_);
			tooltip = tooltip.replace("{0}",formatter.format(aCheckmarkConfirmedDate));
		}

		return tooltip;
	}

	@Override
	public List<BCiPortletGraphBarItemOTO> getGraphBarList(BCiPortletForecastGraphParamsITO aParams) {
		List<BCcgdPortletGraphBarItemOTO> list = new ArrayList<>();
		var stichtag = retailForecastDAO.getStichtag(aParams.getIdRFStichtag());

		List<BCcgdRfForecastWertIdValueOTO> rfForecastWertList = null;
		List<BCcDistriktMVZEO> rd = null;
		List<BCcgdDistriktListOfRFStichtagDistriktOTO> d = null;

		if (aParams.getIdDistrikt() != null) {
			rfForecastWertList = retailForecastDAO.getRFForecastWertList(aParams.getIdRFStichtag(), BCnForecastGeoTyp.DISTRIKT, aParams.getIdDistrikt());
			
			var ra = retailForecastDAO.getHdlMvzListForStichtag(stichtag, aParams.getIdDistrikt(), null);
			var h = retailForecastDAO.getAllActiveHaendlerForForecast(stichtag.getJahr(), stichtag.getMonat(), aParams.getIdDistrikt(), true, (stichtag.getDatumAbgeschlossen()!=null ? stichtag.getIdRFStichtag() : null));

			if (h != null) {

				var rhdzList = retailForecastCore.postProcessHaendlerEOList(h, false,null, stichtag.getJahr(), aParams.getIdDistrikt());

				for (var o : h) {

					var forecast = rfForecastWertList.stream().filter(w -> w.getId().equals(o.getIdHaendler())).collect(
							Collectors.toList());

					var mvz = ra.stream().filter(w -> w.getIdHaendler().equals(o.getIdHaendler())).findAny().orElse(null);
					if (mvz==null)
					{
						var mvzIdH = retailForecastDAO.getHdlMvzListForStichtag(stichtag, null, o.getIdHaendler());
						if (!CollectionUtils.isEmpty(mvzIdH))
						{
							mvz = mvzIdH.get(0);
						}
					}

					var mvzValue = retailForecastCore.postProcessRhdzValue(rhdzList, o, (mvz!=null ? mvz.getMvz().longValue() : null));

					var item = new BCcgdPortletGraphBarItemOTO();
					item.setTitle(o.getNummer() + " " + o.getName1().substring(0, 3));
					item.setForecast(forecast.size() > 0 ? forecast.get(0).getSum() : 0);
					if (mvzValue == null)
						item.setZiel(null);
					else
						item.setZiel(mvzValue.intValue());
					item.setCheckmark(BCnPortletGraphCheckmark.NONE);
					item.setCheckmarkTooltip(null);
					item.setBarTooltip(o.getNummer() + ", " + o.getName1() + ", " + o.getOrt());
					list.add(item);
				}
			}
		}
		else if (aParams.getIdRegion() != null) {
			rfForecastWertList = retailForecastDAO.getRFForecastWertList(aParams.getIdRFStichtag(), BCnForecastGeoTyp.REGION, aParams.getIdRegion());
			rd = retailForecastDAO.getDistriktMVZForYearMonat(stichtag.getJahr(), stichtag.getMonat(), aParams.getIdDistrikt());
			d = retailForecastDAO.getDistriktListOfRFStichtagDistrikt(aParams.getIdRFStichtag(), aParams.getIdRegion());

			if (d != null) {
				for (var o : d) {

					var forecast = rfForecastWertList.stream().filter(w -> w.getId().equals(o.getIdDistrikt())).collect(
							Collectors.toList());

					var ziel = rd.stream().filter(w -> w.getIdDistrikt().equals(o.getIdDistrikt())).collect(
							Collectors.toList());

					var item = new BCcgdPortletGraphBarItemOTO();
					item.setTitle(o.getCode());
					item.setForecast(forecast.size() > 0 ? forecast.get(0).getSum() : 0);
					item.setZiel(ziel.size() > 0 ? ziel.get(0).getMvz() : 0);

					var checkmark = o.getStatus().equals(BCnRFStichtagDistriktStatus.DL_ABGEGEBEN) ? BCnPortletGraphCheckmark.SINGLE :
							(o.getStatus().equals(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN)
									? BCnPortletGraphCheckmark.DOUBLE
									: BCnPortletGraphCheckmark.NONE);

					item.setCheckmark(checkmark);
					item.setCheckmarkTooltip(!checkmark.equals(BCnPortletGraphCheckmark.NONE) ? getCheckmarkTooltip(
							o.getUsername(),
							o.getConfirmationDate()) : null);
					item.setBarTooltip(null);
					list.add(item);
				}
			}
		}
		else {
			var regionList = regionDistrictDAO.getAvailableRegionList();
			rfForecastWertList = retailForecastDAO.getRFForecastWertList(aParams.getIdRFStichtag(), BCnForecastGeoTyp.HAENDLERNETZ_GESAMT, null);
			var rmvz = retailForecastDAO.getRegionMVZForYearMonat(stichtag.getJahr(), stichtag.getMonat());
			d = retailForecastDAO.getDistriktListOfRFStichtagDistrikt(aParams.getIdRFStichtag(), null);

			for (var o : regionList) {

				var forecast = rfForecastWertList.stream().filter(w -> w.getId().equals(o.getIdRegion())).collect(
						Collectors.toList());

				var ziel = rmvz.stream().filter(w -> w.getId().equals(o.getIdRegion())).collect(
						Collectors.toList());

				var item = new BCcgdPortletGraphBarItemOTO();
				item.setTitle(o.getName());
				item.setForecast(forecast.size() > 0 ? forecast.get(0).getSum() : 0);
				item.setZiel(ziel.size() > 0 ? ziel.get(0).getSum() : 0);

				var statusList = d.stream().filter(w -> w.getIdRegion().equals(o.getIdRegion())).collect(
						Collectors.toList());

				var checkmark = BCnPortletGraphCheckmark.NONE;
				item.setCheckmarkTooltip(null);

				if (statusList != null && statusList.size() > 1) {
					var statusR = statusList.stream()
							.filter(w -> w.getStatus().equals(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN))
							.sorted(Comparator.comparing(BCcgdDistriktListOfRFStichtagDistriktOTO::getConfirmationDate).reversed())
							.collect(
									Collectors.toList());

					var statusA = statusList.stream()
							.filter(w -> w.getStatus().equals(BCnRFStichtagDistriktStatus.ABGESCHLOSSEN))
							.sorted(Comparator.comparing(BCcgdDistriktListOfRFStichtagDistriktOTO::getConfirmationDate).reversed())
							.collect(
									Collectors.toList());

					Date confirmedDate = null;
					if (statusList.size() == statusR.size()) {
						checkmark = BCnPortletGraphCheckmark.SINGLE;
						confirmedDate = statusR.get(0).getConfirmationDate();
					}
					else if (statusList.size() == statusA.size()) {
						checkmark = BCnPortletGraphCheckmark.DOUBLE;
						confirmedDate = statusA.get(0).getConfirmationDate();
					}

					item.setCheckmarkTooltip(!checkmark.equals(BCnPortletGraphCheckmark.NONE) ? getCheckmarkTooltip(
							null,
							confirmedDate) : null);
				}

				item.setCheckmark(checkmark);

				item.setBarTooltip(null);
				list.add(item);
			}
		}

		List<BCiPortletGraphBarItemOTO> result = new ArrayList<BCiPortletGraphBarItemOTO>(list);

		return result;
	}

	@Override
	public BCiPortletForecastBasicInfoOTO getBasicInfo() {

		var result = new BCcgdPortletForecastBasicInfoOTO();
		result.setRegion(null);
		result.setDistrikt(null);
		result.setGeoType(null);
		result.setStichtag(null);

		var lastStichtag = retailForecastDAO.getLastStichtag();
		if (lastStichtag != null) {
			var item = new BCcgdStichtagPortletOTO();
			item.setIdStichtag(lastStichtag.getIdRFStichtag());
			item.setStichtagText(lastStichtag.getMonatStichtag());
			item.setJahr(lastStichtag.getJahr());
			result.setStichtag(item);

			var rolle = session.getSessionBenutzer().getCurrentBenutzerRole();

			var geotype = BCnForecastGeoTyp.HAENDLERNETZ_GESAMT;

			if (rolle == BCnBenutzerRolle.DISTRICT_DIRECTOR) {
				geotype = BCnForecastGeoTyp.DISTRIKT;

				List<BCiCommonLongAndStringOTO> dList = retailForecastCore.getDistriktForStichtagList4Combo(lastStichtag.getIdRFStichtag());
				if (dList.size() != 0) {
					BCiCommonLongAndStringOTO preselectedUserDistrict = dList.stream().min(Comparator.comparing(BCiCommonLongAndStringOTO::getId)).get();

					var availableUserDistricts = regionDistrictDAO.findAllBenutzerDistrikt(session.getSessionBenutzer().getIdBenutzer());
					if (availableUserDistricts != null) {
						var availableDistrict = new BCcgdCommonLongAndStringOTO();
						availableDistrict.setId(availableUserDistricts.get(0).getIdDistrikt());
						availableDistrict.setText(availableUserDistricts.get(0).getDistrikt().getCodeName());
						preselectedUserDistrict = availableDistrict;
					}
					else {
						preselectedUserDistrict = dList.stream().min(Comparator.comparing(BCiCommonLongAndStringOTO::getId)).get();
					}

					result.setDistrikt(preselectedUserDistrict);
				}
			}
			else if (rolle == BCnBenutzerRolle.REGION_DIRECTOR) {
				var dList = getRegionList();
				if (dList.size() != 0) {
					BCiCommonLongAndStringOTO preselectedRegion = null;

					var availableUserRegions = regionDistrictDAO.findAllBenutzerRegion(session.getSessionBenutzer().getIdBenutzer());
					if (availableUserRegions != null) {
						var availableRegion = new BCcgdCommonLongAndStringOTO();
						availableRegion.setId(availableUserRegions.get(0).getIdRegion());
						availableRegion.setText(availableUserRegions.get(0).getRegion().getName());
						preselectedRegion = availableRegion;
					}
					else {
						preselectedRegion = dList.stream().min(Comparator.comparing(BCiCommonLongAndStringOTO::getText)).get();
					}

					result.setRegion(preselectedRegion);
				}
				geotype = BCnForecastGeoTyp.REGION;
			}
			result.setGeoType(geotype);
		}

		return result;
	}

}
