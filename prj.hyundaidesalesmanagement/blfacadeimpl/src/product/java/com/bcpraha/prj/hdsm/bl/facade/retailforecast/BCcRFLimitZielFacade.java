package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;

import org.aspectj.weaver.ast.Var;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRFLimitZieleCore;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRetailForecastCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonIntAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.BCcRFLimitEO;

/**
 * <p>
 * Title: {@link BCcRFLimitZielFacade}
 * </p>
 * <p>
 * Description: BCcRFLimitZielFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/24/2020 12:17 PM
 */
@Service
public class BCcRFLimitZielFacade extends BCcCommonFacade implements BCiRFLimitZielFacade {
	@Autowired
	private BCiRetailForecastCore retailForecastCore;
	@Autowired
	private BCcLimilZielReportService limitZielReportService;
	@Autowired
	private BCiRFLimitZieleCore rfLimitZieleCore;

	/*
	 * RFLimitZiel
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_RF_LIMIT_ZIEL_LIST)
	public BCiRFLimitAndZielOTO getRFLimitAndZiel( BCiRFLimitAndZielParamsITO aParams) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		return rfLimitZieleCore.getRFLimitAndZiel(aParams,sessionBenutzer);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.MODIFY_RF_LIMIT_ZIEL_LIST)
	public void modifyRFLimitZielList( BCiRFLimitAndZielITO aItemToProcess) {
		rfLimitZieleCore.modifyRFLimitZielList(aItemToProcess);
	}
	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_RF_LIMIT_ZIEL_LIST)
	public BCiRFLimitAndZielParamsOTO getDefaultRFLimitAndZielParams(){
  	return rfLimitZieleCore.getDefaultRFLimitAndZielParams();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_RF_LIMIT_ZIEL_LIST)
	public List<Integer> getLimitZielFilterDataYearList4Combo() {
		return rfLimitZieleCore.getLimitZielFilterDataYearList4Combo();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_RF_LIMIT_ZIEL_LIST)
	public List<BCnMonat> getLimitZielFilterDataMonthList4Combo(@NotNull int aJahr) {
		return rfLimitZieleCore.getLimitZielFilterDataMonthList4Combo(aJahr);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_RF_LIMIT_ZIEL_LIST)
	public String createRFLimitZielReportAsync(Integer aJahr, BCnMonat aMonat){
		var dataForReport = getDataForLimitZielReport(BCnRFExportTyp.LIMIT,aJahr,aMonat);
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createLimitZielReportAsync(dataForReport,
				aProcessTask));
	}


	private Long createLimitZielReportAsync(BCcgdRFReportOTO dataForReport,
			BCcProcessTask<Long> aProcessTask) {

		Long  docId = getDataReportExecutor().generateReport(
				limitZielReportService,
				aProcessTask,
				() -> dataForReport);

		return docId;
	}

	private BCcgdRFReportOTO getDataForLimitZielReport(BCnRFExportTyp aExportTyp, Integer aJahr, BCnMonat aMonat) {


		BCcgdRFLimitAndZielParamsITO aParams = new BCcgdRFLimitAndZielParamsITO();
		aParams.setJahr(aJahr);
		aParams.setMonat(aMonat);
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiRFLimitAndZielOTO limitZile = rfLimitZieleCore.getRFLimitAndZiel(aParams,sessionBenutzer);

		BCcgdRFReportOTO reportData = new BCcgdRFReportOTO();
		//var stichTag = retailForecastCore.getStichtagById(4L);
		reportData.setMonat(aMonat);
		reportData.setRFExportTyp(aExportTyp);
		reportData.setJahr(aJahr);
		reportData.setMonatStchtag(aMonat.getName());
		reportData.setReportErstellt(BCsHMDDateUtils.getCurrentDateWithTime());
		reportData.setModellSetNameList(limitZile.getModellSetList().stream().map(m-> m.getModellSetName()).collect(Collectors.toList()));


		List<Object[]> reportArray = new ArrayList<>();
		BCiLimitZielItemOTO gesamtItem = limitZile.getData().get(0);
		Object[] gesamtData = formReportData(gesamtItem,limitZile.getModellSetList() );
		reportArray.add(gesamtData);
		if(gesamtItem.getChildren().size() > 0){
			var regionChildren = gesamtItem.getChildren().stream()
					.sorted((v1, v2)->v1.getIdItem().compareTo(v2.getIdItem()))
					.filter(x-> x.getLimitZielMark().getItemCode() == BCnForecastWertNodeTyp.REGION.getItemCode()).collect(
							Collectors.toList());
			if(regionChildren.size() > 0)
			for(BCiLimitZielItemOTO regionItem: regionChildren){

				Object regionDataItem [] = formReportData(regionItem,limitZile.getModellSetList() );
				reportArray.add(regionDataItem);
				if(regionItem.getChildren().size() > 0) {
					var distriktChildren = regionItem.getChildren().stream()
							.sorted((v1, v2) -> v1.getIdItem().compareTo(v2.getIdItem()))
							.filter(x -> x.getLimitZielMark().getItemCode() == BCnForecastWertNodeTyp.DISTRIKT.getItemCode()).collect(
									Collectors.toList());
					if(distriktChildren.size() > 0)
					for(BCiLimitZielItemOTO distriktItem: distriktChildren){

						Object distriktDataItem [] = formReportData(distriktItem,limitZile.getModellSetList() );
						reportArray.add(distriktDataItem);
					}
				}

			}
			//dataItem = setChildern(dataItem,vetribKanalChildren,modelSetList,colIndex);
		}
		reportData.setUebersichtReportData(reportArray);
		return reportData;
	}

	private  Object[] formReportData( BCiLimitZielItemOTO item,List<BCiLimitZielModellSetOTO> modelSetList){
Integer InitialColCount = 5;
		Object dataItem [] = new Object[InitialColCount + modelSetList.size()];
		Integer colIndex = 0;
		String space = "";
			if (item.getLimitZielMark() == BCnForecastWertNodeTyp.GESAMT)
				dataItem[colIndex++] = 1;
			else if (item.getLimitZielMark() == BCnForecastWertNodeTyp.REGION)
				dataItem[colIndex++] = 2;
			else if (item.getLimitZielMark() == BCnForecastWertNodeTyp.DISTRIKT) {
				dataItem[colIndex++] = 3;
				space = "  ";
			}
		dataItem[colIndex++] = space + item.getName();
		dataItem[colIndex++] = item.getDistriktZiel();
		dataItem[colIndex++] = item.getHaendlerZiel();
		//dataItem[colIndex++] = 0;//total column colindex

		if(item.getChildren().size() > 0){
			var vetribKanalChildren = item.getChildren().stream()
					.sorted((v1, v2)->v1.getIdItem().compareTo(v2.getIdItem()))
					.filter(x-> x.getLimitZielMark().getItemCode() == BCnForecastWertNodeTyp.VERTRIEB_KANAL.getItemCode()).collect(
							Collectors.toList());
			dataItem = setChildern(dataItem,vetribKanalChildren,modelSetList,colIndex);
		}

		//result.add(dataItem);
		return  dataItem;


	}
	
	private Object[] setChildern( Object[] dataItem,List<BCiLimitZielItemOTO> children,List<BCiLimitZielModellSetOTO> modelSetList,Integer colIndex){

		for(BCiLimitZielModellSetOTO modelItem: modelSetList){
			Integer value = 0;
			for(BCiLimitZielItemOTO item: children){
				var modelSet = item.getModelSetList().entrySet().stream().filter(m-> m.getKey().equals(modelItem.getIdModellSet())).collect(Collectors.toList());
				Integer wert = modelSet.get(0).getValue().getWert() == null? 0 : modelSet.get(0).getValue().getWert();
				value = value + wert;
			}
			dataItem[colIndex++] = value == 0 ? null : value;

		}

		return dataItem;
	}

}
