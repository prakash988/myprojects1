package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.vbmonitor.BCnVbMonitorColor;
import com.bcpraha.prj.hdsm.bl.common.vbmonitor.BCnVbMonitorPeriodType;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorErreichungStufeColumnOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorErreichungStufeOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorJvzStufeOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorJvzStufeRowOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorPeriodOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorZieleErreichungOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorErreichungStufeColumnOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorJvzStufeRowOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorPeriodOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorZieleErreichungOTO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbBonusDefinitionEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbErreichungStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJvzStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbPeriodeEO;

/**
 * <p>
 * Title: {@link BCcVbMonitorTOHelper}
 * </p>
 * <p>
 * Description: VB-Monitor TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 4:15 PM
 */
@Service
public class BCcVbMonitorTOHelper extends BCcCommonTOHelper {

	/**
	 * Fill VB-Monitor Browse OTO object
	 *
	 * @param aBCcgdVbMonitorBrowseOTO VB-Monitor Browse OTO object
	 * @param aBrowseItemList List of VB-Monitor haendler
	 * @param aBrowseItemsCount count of all items
	 * @param aVbMonitorBrowseListExportPermission VB-MonitorBrowseList export permission level
	 * @return filled {@link BCiVbMonitorBrowseOTO}
	 */
	public BCiVbMonitorBrowseOTO fillVbMonitorBrowseData(
			BCcgdVbMonitorBrowseOTO aBCcgdVbMonitorBrowseOTO,
			List<BCiVbMonitorBrowseItemOTO> aBrowseItemList,
			Long aBrowseItemsCount, BCnPermissionLevel aVbMonitorBrowseListExportPermission) {
		fillBaseDataList(aBCcgdVbMonitorBrowseOTO, aBrowseItemList, aBrowseItemsCount);
		aBCcgdVbMonitorBrowseOTO.setVbMonitorListExportPermissionLevel(aVbMonitorBrowseListExportPermission);
		return aBCcgdVbMonitorBrowseOTO;
	}

	/**
	 * Fill {@link BCiVbMonitorOTO} OTO
	 *
	 * @param aVbMonitorOTO OTO object to fill
	 * @param aJahr jahr
	 * @param aJvzVorschlag JVZ Vorschlag
	 * @param aJvzVereinbart JVZ Vereinbart
	 * @param aRowIndexToSelect row index to select
	 * @param aSicherheitsstufeStatus Sicherheitsstufe status
	 * @param aVbMonitorFilledOTOList VB periode key, value List
	 * @param aJvzStufeList JVZ stufe list
	 * @param aVbErreichungStufeList VB erreichung stufe list
	 * @return Filled OTO object
	 */
	public BCiVbMonitorOTO fillVbMonitorData(
			BCcgdVbMonitorOTO aVbMonitorOTO,
			long aJahr,
			Integer aJvzVorschlag,
			Integer aJvzVereinbart,
			Integer aRowIndexToSelect,
			boolean aSicherheitsstufeStatus,
			List<BCiVbMonitorPeriodOTO> aVbMonitorFilledOTOList,
			List<BCcVbJvzStufeEO> aJvzStufeList,
			List<BCcVbErreichungStufeEO> aVbErreichungStufeList) {

		aVbMonitorOTO.setRowIndexToSelect(aRowIndexToSelect);

		aVbMonitorOTO.setSicherheitsstufeStatus(aSicherheitsstufeStatus);
		aVbMonitorOTO.setJvzVereinbart(aJvzVereinbart);
		aVbMonitorOTO.setJvzVorschlag(aJvzVorschlag);
		aVbMonitorOTO.setVbMonitorPeriods(aVbMonitorFilledOTOList);

		// Fill VB Monitor JVZ Stufe table
		BCcgdVbMonitorJvzStufeOTO vbMonitorJvStufeOTO = new BCcgdVbMonitorJvzStufeOTO();
		List<BCiVbMonitorJvzStufeRowOTO> vbMonitorJvzStufeListOTO = new ArrayList<>();
		aJvzStufeList.forEach(aJvzStufe -> {
			BCcgdVbMonitorJvzStufeRowOTO vbMonitorJvzStufeRowOTO = new BCcgdVbMonitorJvzStufeRowOTO();
			vbMonitorJvzStufeRowOTO.setJvzBis(aJvzStufe.getJvzBis());
			vbMonitorJvzStufeRowOTO.setJvzVon(aJvzStufe.getJvzVon());
			vbMonitorJvzStufeRowOTO.setName(aJvzStufe.getName());
			vbMonitorJvzStufeListOTO.add(vbMonitorJvzStufeRowOTO);
		});

		vbMonitorJvStufeOTO.setVbMonitorJvzStufe(vbMonitorJvzStufeListOTO);
		aVbMonitorOTO.setVbMonitorJvzStufe(vbMonitorJvStufeOTO);

		// Fill VB Monitor Erreichung Stufe table
		BCcgdVbMonitorErreichungStufeOTO vbMonitorErreichungStufeOTO = new BCcgdVbMonitorErreichungStufeOTO();
		List<BCiVbMonitorErreichungStufeColumnOTO> vbMonitorErreichungStufeColumnOTOList = new ArrayList<>();

		aVbErreichungStufeList.forEach(aVbErreichungStufe -> {

			BCcgdVbMonitorErreichungStufeColumnOTO vbMonitorErreichungStufeColumnOTO = new BCcgdVbMonitorErreichungStufeColumnOTO();

			if ((aVbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.SICHERHEITSSTUFE && aSicherheitsstufeStatus) || aVbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.NORMAL) {
				vbMonitorErreichungStufeColumnOTO.setColor(BCnVbMonitorColor.BLUE.getName());
			} else {
				vbMonitorErreichungStufeColumnOTO.setColor(BCnVbMonitorColor.ORANGE.getName());
			}

			String erreichngStufeColumnName;

			if (aVbErreichungStufe.getProzentVonInklusive() != null) {
				erreichngStufeColumnName = "&#x2265 " + aVbErreichungStufe.getProzentVonInklusive();
			} else {
				erreichngStufeColumnName = "< " + aVbErreichungStufe.getProzentBisExklusive();
			}

			vbMonitorErreichungStufeColumnOTO.setName(erreichngStufeColumnName);
			List<BCcVbBonusDefinitionEO> bonusDefinitionList = aVbErreichungStufe.getBonusDefinitionList();

			List<BigDecimal> bonusDefinitionListOTO = new ArrayList<>();
			bonusDefinitionList.forEach(bonusDefinition -> bonusDefinitionListOTO.add(bonusDefinition.getBonusProzent()));
			vbMonitorErreichungStufeColumnOTO.setValues(bonusDefinitionListOTO);

			vbMonitorErreichungStufeColumnOTOList.add(vbMonitorErreichungStufeColumnOTO);
		});

		vbMonitorErreichungStufeOTO.setVbMonitorErreichungStufeColumnList(vbMonitorErreichungStufeColumnOTOList);
		aVbMonitorOTO.setVbMonitorErreichungStufe(vbMonitorErreichungStufeOTO);

		return aVbMonitorOTO;
	}

	/**
	 * Fill VB monitor period OTO
	 *
	 * @param aVbMonitorPeriodOTO object to fill
	 * @param aVbMonitorPeriod EO period object
	 * @param aIstPeriodAktiv information if periode ist aktiv
	 * @param aSteigernAufList steigern auf list
	 * @param aTargetSales target sales
	 * @param aReachedSales reached sales
	 * @param aBonussatz bonus in perzent
	 * @param aZielErreichungInPercent ziel in percent
	 * @param aColumnIndexToSelect column index to select for specific period
	 * @return filled object
	 */
	public BCiVbMonitorPeriodOTO fillVbMonitorPeriodOTO(
			BCcgdVbMonitorPeriodOTO aVbMonitorPeriodOTO,
			BCcVbPeriodeEO aVbMonitorPeriod,
			boolean aIstPeriodAktiv, List<BCiVbMonitorZieleErreichungOTO> aSteigernAufList,
			Integer aTargetSales,
			Integer aReachedSales,
			BigDecimal aBonussatz,
			BigDecimal aZielErreichungInPercent,
			Integer aColumnIndexToSelect) {
		aVbMonitorPeriodOTO.setId(aVbMonitorPeriod.getId());
		aVbMonitorPeriodOTO.setName(aVbMonitorPeriod.getName());
		aVbMonitorPeriodOTO.setKurzname(aVbMonitorPeriod.getKurzname());
		aVbMonitorPeriodOTO.setIstAktiv(aIstPeriodAktiv);
		aVbMonitorPeriodOTO.setTargetSales(aTargetSales);
		aVbMonitorPeriodOTO.setReachedSales(aReachedSales);
		aVbMonitorPeriodOTO.setSteigernAufList(aSteigernAufList);
		aVbMonitorPeriodOTO.setZielErreichungInPercent(aZielErreichungInPercent);
		aVbMonitorPeriodOTO.setBonussatz(aBonussatz);
		aVbMonitorPeriodOTO.setColumnIndexToSelect(aColumnIndexToSelect);
		return aVbMonitorPeriodOTO;
	}

	/**
	 * Fill VB periode key, value list for PL layer
	 *
	 * @param aVbPeriodeKeyValueList List to fill
	 * @param aVbPeriodeList List with data from DB
	 * @return filled List
	 */
	public List<BCiKeyValueOTO<Long, String>> fillVbPeriodeList(List<BCiKeyValueOTO<Long, String>> aVbPeriodeKeyValueList, List<BCcVbPeriodeEO> aVbPeriodeList) {

		for (BCcVbPeriodeEO bCcVbPeriodeEO : aVbPeriodeList) {
			BCcgdKeyValueOTO<Long, String> keyValueOTO = new BCcgdKeyValueOTO<>();
			keyValueOTO.setId(bCcVbPeriodeEO.getId());
			keyValueOTO.setText(bCcVbPeriodeEO.getName());
			aVbPeriodeKeyValueList.add(keyValueOTO);
		}

		return aVbPeriodeKeyValueList;
	}

	/**
	 * Fill VB monitor ziele erreichung oto
	 *
	 * @param aBCcgdVbMonitorZieleErreichungOTO object to fill
	 * @param aName aName
	 * @param aBonussatz Bonussatz in percent
	 * @param aZieleErreichungInPercent Ziele erreichung in percent
	 * @param aReachedSales reached sales
	 * @param aTargetSales target sales
	 * @return Filled {@link BCiVbMonitorZieleErreichungOTO}
	 */
	public BCiVbMonitorZieleErreichungOTO fillZieleErreichungOTO(
			BCcgdVbMonitorZieleErreichungOTO aBCcgdVbMonitorZieleErreichungOTO,
			String aName,
			BigDecimal aBonussatz,
			BigDecimal aZieleErreichungInPercent,
			int aReachedSales,
			int aTargetSales) {
		aBCcgdVbMonitorZieleErreichungOTO.setName(null);
		aBCcgdVbMonitorZieleErreichungOTO.setBonussatz(aBonussatz);
		aBCcgdVbMonitorZieleErreichungOTO.setReachedSales(aReachedSales);
		aBCcgdVbMonitorZieleErreichungOTO.setTargetSales(aTargetSales);
		aBCcgdVbMonitorZieleErreichungOTO.setZielErreichungInPercent(aZieleErreichungInPercent);
		return aBCcgdVbMonitorZieleErreichungOTO;
	}

}
