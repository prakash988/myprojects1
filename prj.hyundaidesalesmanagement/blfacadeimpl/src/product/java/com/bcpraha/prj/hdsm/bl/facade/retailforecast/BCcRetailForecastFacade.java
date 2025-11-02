package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRetailForecastCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFStichtagEO;

/**
 * <p>
 * Title: {@link BCcRetailForecastFacade}
 * </p>
 * <p>
 * Description: BCcRetailForecastFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 05.05.2020 0:29
 */
@Service
public class BCcRetailForecastFacade extends BCcCommonFacade implements BCiRetailForecastFacade {

	@Autowired
	private BCiRetailForecastCore retailForecastCore;
	@Autowired
	private BCcUebersichtReportService ubersichtReportService;
	@Autowired
	private BCcRFErfasssungReportService erfasssungReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public List<BCiCommonLongAndStringOTO> getStichtagForYearList4Combo(int aJahr) {
		return retailForecastCore.getStichtagForYearList4Combo(aJahr);
	}

	/*
	 * Forecast Uebersicht
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public BCiForecastFilterDataOTO getDefaultForecastFilterData() {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();

		return retailForecastCore.getForecastFilterData(sessionBenutzer);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public List<Integer> getStichtagYearsList4Combo() {
		return retailForecastCore.getFilterDataYearList4Combo(false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public BCiForecastOTO getForecastUebersicht(BCiForecastUebersichtParamsITO aParams) {
		return retailForecastCore.getForecastUebersicht(aParams);
	}

	/*
	 * RF_STICHTAG
	 */
	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABSCHLIESSEN)
	public void createStichtag(BCiCreateStichtagITO aStichtag) {
		retailForecastCore.createStichtag(aStichtag);
	}


	/*
	 * ForecastErfassung
	 */
	// for default year and month values use: BCiForecastFilterDataOTO getUebersichtFilterData();
	// for list of year use: List<BCiCommonIntAndStringOTO> getStichtagYears4Combo();

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public List<BCiCommonLongAndStringOTO> getDistriktForStichtagList4Combo(Long aIdStichtag) {
		return retailForecastCore.getDistriktForStichtagList4Combo(aIdStichtag);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public BCiForecastErfassungOTO getForecastErfassung(BCiForecastErfassungParamsITO aParams) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();

		return retailForecastCore.getForecastErfassung(aParams, sessionBenutzer);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.MODIFY_FORECAST_LIST)
	public void modifyForecastErfassung(BCiForecastErfassungITO aData) {
		retailForecastCore.modifyForecastErfassung(aData);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABGABE_DLV)
	public void abgabeDLV(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.abgabeDLV(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ZURUECK_DLV)
	public void zurueckDLV(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.zurueckDLV(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABGABE_RL)
	public void abgabeRL(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.abgabeRL(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABGABE_RL)
	public void abgabeRLRegion(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.abgabeRLRegion(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ZURUECK_RL)
	public void zurueckRL(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.zurueckRL(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABSCHLIESSEN)
	public void abschliessenAll(Long aStichTagId) {
		retailForecastCore.abschliessenAll(aStichTagId);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.ABSCHLIESSEN)
	public void abschliessenDistrikt(BCiForecastChangeStatusParamsITO aParams) {
		retailForecastCore.abschliessenDistrikt(aParams);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public String createRFUebersichtReportAsync(Long aStichTagId) {
		BCcgdRFReportOTO dataForReport = getDataForUebersichtReport(BCnRFExportTyp.UEBERSICHT, aStichTagId);

		var rsdList = retailForecastCore.getRFStichtagDistriktList(aStichTagId);

		List<List<Object[]>> l = new ArrayList<>();
		for (var rsd : rsdList) {
			BCiForecastErfassungOTO erfassung = getErfassungForErfassungReport(aStichTagId, rsd.getIdDistrikt());
			var dataForReportErfasssung = getErfassungReportArray(erfassung, BCnRFExportTyp.ERFASSUNG);
			l.add(dataForReportErfasssung);
		}

		dataForReport.setErfassungListReportData(l);

		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createUebersichtReportAsync(
				dataForReport,
				aProcessTask));
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_FORECAST_LIST)
	public String createRFErfasssungReportAsync(Long aStichTag, Long aDistrikt) {
		var dataForReport = getDataForErfassungReport(BCnRFExportTyp.ERFASSUNG, aStichTag, aDistrikt);
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createErfasssungReportAsync(
				dataForReport,
				aProcessTask));
	}

	//Private methods//
	private Long createErfasssungReportAsync(
			BCcgdRFReportOTO dataForReport,
			BCcProcessTask<Long> aProcessTask) {

		Long docId = getDataReportExecutor().generateReport(
				erfasssungReportService,
				aProcessTask,
				() -> dataForReport);

		return docId;
	}

	private Long createUebersichtReportAsync(
			BCcgdRFReportOTO dataForReport,
			BCcProcessTask<Long> aProcessTask) {

		Long docId = getDataReportExecutor().generateReport(
				ubersichtReportService,
				aProcessTask,
				() -> dataForReport);
		return docId;
	}

	private BCcgdRFReportOTO getDataForUebersichtReport(BCnRFExportTyp aExportTyp, Long aStichTagId) {
		BCcgdForecastUebersichtParamsITO aParams = new BCcgdForecastUebersichtParamsITO();
		aParams.setIdRFStichtag(aStichTagId);
		BCiForecastOTO ubersucht = retailForecastCore.getForecastUebersicht(aParams);
		BCcgdRFReportOTO reportData = new BCcgdRFReportOTO();
		BCcRFStichtagEO stichTag = retailForecastCore.getStichtagById(aStichTagId);
		reportData.setIdStichtag(aStichTagId);
		reportData.setRFExportTyp(aExportTyp);
		reportData.setJahr(stichTag.getJahr());
		reportData.setMonatStchtag(stichTag.getMonatStichtag());
		reportData.setReportErstellt(BCsHMDDateUtils.getCurrentDateWithTime());
		reportData.setModellSetNameList(ubersucht.getModellSetList().stream().map(m -> m.getModellSetName()).collect(Collectors.toList()));
    	reportData.setDistriktName("");
		List<Object[]> reportArray = new ArrayList<>();
		BCiForecastItemOTO gesamtItem = ubersucht.getData().get(0);
		Object[] gesamtData = formReportData(aExportTyp, gesamtItem, ubersucht.getModellSetList());
		reportArray.add(gesamtData);
		if (gesamtItem.getChildren().size() > 0) {
			reportArray = formReportForVertriebKanal(reportArray, aExportTyp, gesamtItem, ubersucht.getModellSetList());

			var regionChildren = gesamtItem.getChildren().stream()
					.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
					.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.REGION.getItemCode()).collect(
							Collectors.toList());
			if (regionChildren.size() > 0)
				for (BCiForecastItemOTO regionItem : regionChildren) {

					Object regionDataItem[] = formReportData(aExportTyp, regionItem, ubersucht.getModellSetList());
					reportArray.add(regionDataItem);
					reportArray = formReportForVertriebKanal(reportArray, aExportTyp, regionItem, ubersucht.getModellSetList());

					if (regionItem.getChildren().size() > 0) {
						var distriktChildren = regionItem.getChildren().stream()
								.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
								.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.DISTRIKT.getItemCode()).collect(
										Collectors.toList());
						if (distriktChildren.size() > 0)
							for (BCiForecastItemOTO distriktItem : distriktChildren) {

								Object distriktDataItem[] = formReportData(aExportTyp, distriktItem, ubersucht.getModellSetList());
								reportArray.add(distriktDataItem);
								reportArray = formReportForVertriebKanal(reportArray, aExportTyp, distriktItem, ubersucht.getModellSetList());
							}
					}

				}
			//dataItem = setChildern(dataItem,vetribKanalChildren,modelSetList,colIndex);
		}
		//var result = rfLimitZieleCore.getRFExportData(aExportTyp,aStichTagId,aDistriktId,null,null);
		reportData.setUebersichtReportData(reportArray);
		return reportData;
	}

	private List<Object[]> formReportForVertriebKanal(
			List<Object[]> reportArray,
			BCnRFExportTyp aExportTyp,
			BCiForecastItemOTO item,
			List<BCiForecastModellSetOTO> modelSetList) {

		Object distDataItem[] = null;
		var vertriebKanalChildren = item.getChildren().stream()
				.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
				.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode()).collect(
						Collectors.toList());
		if (vertriebKanalChildren.size() > 0)
			for (BCiForecastItemOTO vertriebKanalItem : vertriebKanalChildren) {

				distDataItem = formReportData(aExportTyp, vertriebKanalItem, modelSetList);
				reportArray.add(distDataItem);
			}
		return reportArray;
	}

	private Object[] formReportData(BCnRFExportTyp aExportTyp, BCiForecastItemOTO item, List<BCiForecastModellSetOTO> modelSetList) {
		Integer InitialColCount = 15;
		if (aExportTyp.getItemCode() == BCnRFExportTyp.ERFASSUNG.getItemCode()) {
			InitialColCount++;
		}
		Object dataItem[] = new Object[InitialColCount + modelSetList.size()];
		Integer colIndex = 0;
		String space = "";
		if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.GESAMT)
			dataItem[colIndex++] = 1;
		else if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.REGION)
			dataItem[colIndex++] = 2;
		else if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.DISTRIKT) {
			dataItem[colIndex++] = 3;
			space = "  ";
			if (aExportTyp.getItemCode().equals(BCnRFExportTyp.ERFASSUNG.getItemCode()))
				space = "";
		}
		else if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.HAENDLER) {
			dataItem[colIndex++] = 4;
			space = "  ";
		}
		else if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.VERTRIEB_KANAL) {
			dataItem[colIndex++] = 5;
			space = "    ";
		}

		dataItem[colIndex++] = space + item.getName();
		dataItem[colIndex++] = item.getDistriktZiel();

		dataItem[colIndex++] = item.getHaendlerZiel();
		if (aExportTyp.getItemCode() == BCnRFExportTyp.ERFASSUNG.getItemCode()) {
			dataItem[colIndex++] = item.getHaendlerIst();
		}
		var total = item.getTotal();

		dataItem[colIndex++] = total;
		dataItem[colIndex++] = item.getAnteilKanale() == null ? null : (double) item.getAnteilKanale() / 100;

		dataItem[colIndex++] = item.getTotalFCVorig();
		dataItem[colIndex++] = item.getAnteilKanaleFCVorig() == null ? null : (double) item.getAnteilKanaleFCVorig() / 100;
		dataItem[colIndex++] = item.getVeraenderungFCVorigVsFCAktuell();

		var distriktZiel = item.getDistriktZiel();

		if (distriktZiel == null)
			distriktZiel = 0;

		if (total == null)
			total = 0;

		var addMainValues = (item.getZielErreichung() != null);

		if (addMainValues) {
			Double value = null;

			if (item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.DISTRIKT
					|| item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.GESAMT
					|| item.getForecastWertNodeTyp() == BCnForecastWertNodeTyp.REGION
			) {
				value = (distriktZiel == 0 || total == 0) ? null : (double) total / (double) distriktZiel;
				if (value == null)
					value = (double) 0;

				dataItem[colIndex++] = value;
				dataItem[colIndex++] = total - distriktZiel;
			}
			else {
				dataItem[colIndex++] = null;
				dataItem[colIndex++] = null;
			}

			dataItem[colIndex++] = !addMainValues ? null : (double) item.getZielErreichung() / 100;
			dataItem[colIndex++] = item.getDiffHaendlerZiel();

			var haendlerZiel = item.getHaendlerZiel();

			if (haendlerZiel == null)
				haendlerZiel = 0;

			if (haendlerZiel != 0) {

				var haendlerZiel80p = Math.ceil(((double) haendlerZiel / 100) * 80);

				value = (haendlerZiel80p == 0 || total == 0) ? null : total / haendlerZiel80p;
				if (value == null)
					value = (double) 0;

				dataItem[colIndex++] = value;
				dataItem[colIndex++] = total - haendlerZiel80p;
			}
		}
		else {

			dataItem[colIndex++] = null;
			dataItem[colIndex++] = null;
			dataItem[colIndex++] = null;
			dataItem[colIndex++] = null;
			dataItem[colIndex++] = null;
			dataItem[colIndex++] = null;
		}

		if (item.getChildren() != null && item.getChildren().size() > 0) {
			var vetribKanalChildren = item.getChildren().stream()
					.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
					.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode()).collect(
							Collectors.toList());
			dataItem = setChildern(dataItem, vetribKanalChildren, modelSetList, colIndex);
		}
		else if (item.getForecastWertNodeTyp().getItemCode().equals(BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode())) {
			for (BCiForecastModellSetOTO modelItem : modelSetList) {
				var modelSet = item.getModellSetWertValues().entrySet().stream().filter(m -> m.getKey().equals(modelItem.getIdModellSet())).collect(
						Collectors.toList());
				Integer wert = modelSet.get(0).getValue().getWert() == null ? 0 : modelSet.get(0).getValue().getWert();
				dataItem[colIndex++] = wert == 0 ? null : wert;

			}
		}

		return dataItem;

	}

	private Object[] setChildern(
			Object[] dataItem,
			List<BCiForecastItemOTO> children,
			List<BCiForecastModellSetOTO> modelSetList,
			Integer colIndex) {

		for (BCiForecastModellSetOTO modelItem : modelSetList) {
			Integer value = 0;
			for (BCiForecastItemOTO item : children) {
				var modelSet = item.getModellSetWertValues().entrySet().stream().filter(m -> m.getKey().equals(modelItem.getIdModellSet())).collect(
						Collectors.toList());
				Integer wert = modelSet.get(0).getValue().getWert() == null ? 0 : modelSet.get(0).getValue().getWert();
				value = value + wert;
			}
			dataItem[colIndex++] = value == 0 ? null : value;

		}

		return dataItem;
	}

	private BCiForecastErfassungOTO getErfassungForErfassungReport(Long aStichTag, Long aDistrikt) {
		BCcgdForecastErfassungParamsITO aParams = new BCcgdForecastErfassungParamsITO();
		aParams.setIdDistrikt(aDistrikt);
		aParams.setIdRFStichtag(aStichTag);
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		var erfassung = retailForecastCore.getForecastErfassung(aParams, sessionBenutzer);

		return erfassung;
	}

	private BCcgdRFReportOTO getDataForErfassungReport(BCnRFExportTyp aExportTyp, Long aStichTag, Long aDistrikt) {

		BCiForecastErfassungOTO erfassung = getErfassungForErfassungReport(aStichTag, aDistrikt);
		BCcgdRFReportOTO reportData = new BCcgdRFReportOTO();
		var stichTag = retailForecastCore.getStichtagById(aStichTag);
		reportData.setMonat(BCnMonat.findItemByMonatId(stichTag.getMonat()));
		reportData.setRFExportTyp(aExportTyp);
		reportData.setJahr(stichTag.getJahr());
		reportData.setMonatStchtag(stichTag.getMonatStichtag());
		reportData.setReportErstellt(BCsHMDDateUtils.getCurrentDateWithTime());
		reportData.setModellSetNameList(erfassung.getModellSetList().stream().map(m -> m.getModellSetName()).collect(Collectors.toList()));

		var dist = retailForecastCore.getDistriktById(aDistrikt);
		reportData.setDistriktName("Distrikt" + dist.getItemCode());

		var reportArray = getErfassungReportArray(erfassung, aExportTyp);

		reportData.setUebersichtReportData(reportArray);
		return reportData;
	}

	private List<Object[]> getErfassungReportArray(BCiForecastErfassungOTO erfassung, BCnRFExportTyp aExportTyp) {
		{
			List<Object[]> reportArray = new ArrayList<>();
			BCiForecastItemOTO districtItem = erfassung.getDataDistrikt();
			Object[] gesamtData = formReportData(aExportTyp, districtItem, erfassung.getModellSetList());
			reportArray.add(gesamtData);
			if (districtItem.getChildren().size() > 0) {
				var vertriebKanalChildren = districtItem.getChildren().stream()
						.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
						.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode()).collect(
								Collectors.toList());
				if (vertriebKanalChildren.size() > 0)
					for (BCiForecastItemOTO vertriebKanalItem : vertriebKanalChildren) {

						Object distriktDataItem[] = formReportData(aExportTyp, vertriebKanalItem, erfassung.getModellSetList());
						reportArray.add(distriktDataItem);
					}
			}
			if (erfassung.getDataHaendlerItemList().size() > 0) {
				var haendlerChildren = erfassung.getDataHaendlerItemList();
				if (haendlerChildren.size() > 0)
					for (BCiForecastItemOTO haendlerItem : haendlerChildren) {

						Object haendlerDataItem[] = formReportData(aExportTyp, haendlerItem, erfassung.getModellSetList());
						reportArray.add(haendlerDataItem);
						if (haendlerItem.getChildren().size() > 0) {
							var vertriebKanalChildren = haendlerItem.getChildren().stream()
									.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
									.filter(x -> x.getForecastWertNodeTyp().getItemCode() == BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode()).collect(
											Collectors.toList());
							if (vertriebKanalChildren.size() > 0)
								for (BCiForecastItemOTO vertriebKanalItem : vertriebKanalChildren) {

									Object distriktDataItem[] = formReportData(aExportTyp, vertriebKanalItem, erfassung.getModellSetList());
									reportArray.add(distriktDataItem);
								}
						}
					}
			}

			return reportArray;
		}
	}
}
