package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnProcessState;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerCommons;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiAbstractLwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiAbstractVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiAbstractVfwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivCore;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.core.system.BCiYearSpecificCoreManager;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdPlanerJahresReportItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdPlanerJahresReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerJahresReportItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCigdPlanerJahresReportItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCigdPlanerJahresReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcPlanerJahresReportFacade}
 * </p>
 * <p>
 * Description: BCcPlanerJahresReportFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:58 PM
 */
@Service
public class BCcPlanerJahresReportFacade extends BCcCommonFacade implements BCiPlanerJahresReportFacade {

	@Autowired
	private BCiYearSpecificCoreManager yearSpecificCoreManager;

	@Autowired
	protected BCiPlanerCommons planerCommons;

	@Autowired
	protected BCiDaoManager daoManager;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Autowired
	private BCcPlanerJahresReportService reportService;

	@Autowired
	private BCiDocumentCore documentCore;

	@Autowired
	private BCiReportArchivCore reportArchivCore;

	@Autowired
	private BCiAbstractVfwFillialenPlanerCore vfwFillialenPlanerCore;

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createJahresPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createReportDocument(
				aJahr,
				aProcessTask));
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public Long createJahresPlanerReportSync(Integer aJahr) {

		// Currently we call this method only from test class

		// Setting of the process state is usually done by the aspect of the asynchronous methods. But in this
		// case this is not an asynchronous method and the aspect doesn't work for such methods. From
		// this reason we set the process state manually to have the information about the start time in
		// the process task. This is useful for estimated time reading when the report is archived.
		BCcProcessTask<Long> processTask = BCcProcessTask.createInstance();
		processTask.setProcessState(BCnProcessState.RUNNING);
		return createReportDocument(aJahr, processTask);
	}

	private Long createReportDocument(Integer aJahr, BCcProcessTask<Long> aProcessTask) {
		long startTime = System.currentTimeMillis();

		Long docId = getDataReportExecutor().generateReport(
				reportService,
				aProcessTask,
				() -> getData(aJahr));

		/*
		// get data
		BCigdPlanerJahresReportOTO reportData = getData(aJahr);
		// get report
		BCiDocumentOTO document = reportService.generate(reportData);
		// save document
		final BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(document);
		Long docId = documentCore.insertDocument(documentForInsert);
		*/

		// create report archiv
		long dauer = System.currentTimeMillis() - startTime;
		// Datenstand (last import end datum) for Report data
		Date datenstand = yearSpecificCoreManager.getLwPlanerCore(aJahr).getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(
				docId,
				BCnReportTyp.JAHR_REPORT,
				datenstand,
				dauer,
				aJahr,
				documentCore.getTemporalDocHandlingCommand());

		return docId;
	}

	private BCigdPlanerJahresReportOTO getData(Integer aJahr) {
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(aJahr);
		BCiHaendlerDAO haendlerDAO = daoManager.getHaendlerDAO();

		BCiAbstractLwPlanerCore lwPlanerCore = yearSpecificCoreManager.getLwPlanerCore(aJahr);
		BCiAbstractVfwPlanerCore vfwPlanerCore = yearSpecificCoreManager.getVfwPlanerCore(aJahr);

		BCiAbstractFbcVfwPlanerCore fbcVfwPlanerCore = aJahr == 2021
				? yearSpecificCoreManager.getFbcVfwPlanerCore(aJahr)
				: null;

		BCigdPlanerJahresReportOTO reportData = new BCcgdPlanerJahresReportOTO();
		List<BCiPlanerJahresReportItemOTO> reportItems = new ArrayList<>();

		reportData.setJahr(aJahr);
		reportData.setReportErstelltAm(BCsHMDDateUtils.getCurrentDateWithTime());
		reportData.setDatenstand(lwPlanerCore.getLastDatenverarbeitungForImportDwhDatenPrgCode());

		/* HPTASK vinkler tomas create new method for getList of haenders for this report union LW+VFW */
		List<BCcHaendlerEO> haendlerList = haendlerDAO.getNeuwagenAktivAndJvzDefinedHaendlerEOList(calculationDate, BCnJvzType.LW, null);
		//.stream().limit(20L).collect(Collectors.toList());

		for (BCcHaendlerEO haendlerEO : haendlerList) {
			Long idHaendler = haendlerEO.getIdHaendler();
			BCigdPlanerJahresReportItemOTO reportItem = new BCcgdPlanerJahresReportItemOTO();

			BCiPlanerCache lwDataCache = lwPlanerCore.getPlanerInputData(aJahr, calculationDate, idHaendler);
			List<BCiPlanerEventOTO> lwEvent = lwDataCache.getConsolidatedGesamtEventList();

			BCiPlanerCache vfwDataCache = vfwPlanerCore.getPlanerInputData(aJahr, calculationDate, idHaendler);
			List<BCiPlanerEventOTO> vfwEvent = vfwDataCache.getConsolidatedGesamtEventList();

			BCiPlanerCache fbcVfwDataCache = fbcVfwPlanerCore != null
					? fbcVfwPlanerCore.getPlanerInputData(aJahr, calculationDate, idHaendler)
					: null;
			List<BCiPlanerEventOTO> fbcVfwEvent = fbcVfwDataCache != null
					? fbcVfwDataCache.getConsolidatedGesamtEventList()
					: null;

			// haendler gruppe
			boolean isPartOfHaendlerGruppe = haendlerCore.getIsPartOfHaendlerGruppe(aJahr, haendlerEO.getIdHaendler());

			// Find region
			String region = getHaendlerRegion(haendlerDAO, haendlerEO);

			// set haendlerOTO
			reportItem.setHaendler(fillHaendlerData(haendlerEO, isPartOfHaendlerGruppe, region, calculationDate, aJahr));
			reportItem.setLwDataResult(getReportHaendlerResultData(aJahr, lwEvent));
			reportItem.setVfwDataResult(getReportHaendlerResultData(aJahr, vfwEvent));
			//check if VfwFillialen supperted for selected year
			if (reportService.getIstVfwFillialenSuportedForReportYear(aJahr)) {
				BCiPlanerCache vfwFillialenDataCache = vfwFillialenPlanerCore.getPlanerInputData(aJahr, calculationDate, idHaendler);
				List<BCiPlanerEventOTO> vfwFillialenEvent = vfwFillialenDataCache.getConsolidatedGesamtEventList();
				reportItem.setVfwFillialenDataResult(getReportHaendlerResultData(aJahr, vfwFillialenEvent));
			}
			reportItem.setFbcDataResult(fbcVfwEvent != null
					? getReportHaendlerResultData(aJahr, fbcVfwEvent)
					: null);

			// set item to list
			reportItems.add(reportItem);
		}

		reportData.setReportItems(reportItems);

		return reportData;
	}

	private BCiReportHaendlerOTO fillHaendlerData(
			BCcHaendlerEO aHaendlerEO,
			boolean aIsPartOfHaendlerGruppe,
			String aRegion,
			Date aCalculationDate,
			Integer aJahr) {
		// set haendlerOTO
		BCcgdReportHaendlerOTO aHaendlerOTO = new BCcgdReportHaendlerOTO();
		aHaendlerOTO.setHaendlerName(aHaendlerEO.getName1());
		aHaendlerOTO.setHaendlerNummer(aHaendlerEO.getNummer());
		aHaendlerOTO.setDistrikt(aHaendlerEO.getDistrikt().getCodeName());
		aHaendlerOTO.setHaendlerGruppe(aIsPartOfHaendlerGruppe);
		aHaendlerOTO.setOrt(aHaendlerEO.getOrt());
		aHaendlerOTO.setRegion(aRegion);
		var haendlerGruppeEO = aHaendlerEO.getHaendlerGruppeForYear(aJahr);
		var hauptHaendler = haendlerGruppeEO.getHaendlerHauptStatistik();
		aHaendlerOTO.setHauptHaendlerNummer(hauptHaendler != null ? hauptHaendler.getNummer() : "");
		aHaendlerOTO.setHauptHaendlerName(
				hauptHaendler != null ? (hauptHaendler.getName1() + " " + hauptHaendler.getName2() + " " + hauptHaendler.getName3()).trim() : "");
		aHaendlerOTO.setExistVertragOfTypeBusinessCenter(this.haendlerCore.getExistVertragOfTypeBusinessCenter(aHaendlerEO, aCalculationDate));

		return aHaendlerOTO;
	}

	private String getHaendlerRegion(BCiHaendlerDAO aHaendlerDAO, BCcHaendlerEO aHaendlerEO) {
		BCcDistriktEO haendlerDistrikt = aHaendlerEO.getDistrikt();
		String region = null;
		if (haendlerDistrikt != null && haendlerDistrikt.getRegion() != null) {
			region = haendlerDistrikt.getRegion().getName();
		}

		return region;
	}

	private byte[] getReportHaendlerResultData(Integer aJahr, List<BCiPlanerEventOTO> eventDataList) {
		byte[] result = new byte[366]; /* max. count of days in year (in case of leap year) */

		Calendar c = Calendar.getInstance();
		c.setTime(BCsHMDDateUtils.getFirstDateOfYear(aJahr));

		for (int i = 0; i < 366; i++) {
			byte resultDay = reportService.REPORT_RESULT_TEST_STOP;

			// index is on result for day 29.2. (59)  and year is not leap year - result is -1
			if (i == 59 && !BCsHMDDateUtils.isLeapYear(aJahr)) {
				result[i] = resultDay;
			}
			else {
				// add day
				if (i != 0) {
					c.add(Calendar.DATE, 1);
				}

				Date reportDay = c.getTime();

				Optional<BCiPlanerEventOTO> event = eventDataList.stream()
						.filter(e -> BCsHMDDateUtils.isDateInDateIntervalSafe(reportDay, e.getDatumVon(), e.getDatumBis())).findFirst();

				resultDay = event.isPresent()
						? event.get().getPlanerEventTyp() == BCnPlanerEventTyp.TEST_STOP
						? resultDay
						: event.get().getPlanerEventTyp() == BCnPlanerEventTyp.UNGUELTIG
								? reportService.REPORT_RESULT_UNGUELTIG
								: reportService.REPORT_RESULT_GUELTIG_KARENZZEIT_OR_AUSNAHMEGENHMIGUNG
						: resultDay;

				result[i] = resultDay;
			}
		}

		return result;
	}
}
