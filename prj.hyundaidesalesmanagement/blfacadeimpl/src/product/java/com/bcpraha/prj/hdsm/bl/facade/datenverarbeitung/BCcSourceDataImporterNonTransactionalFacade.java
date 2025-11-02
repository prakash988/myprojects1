package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCsProcessUtils;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.BCxFatalException;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.bl.core.datenverarbeitung.BCiDatenverarbeitungCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerJahresReportFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCcVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcVExtImpModellMatrixEO;

/**
 * <p>
 * Title: {@link BCcSourceDataImporterNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Implementation of Hyundai data - Import facade (Importing data provided by Hyundai to HDMS database).
 * The Data-Import imports each source data (Bestellung, Haendler, MVZ) in a new transaction.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04.2019 7:18 AM
 */
@Service
public class BCcSourceDataImporterNonTransactionalFacade extends BCcNoTransactionalFacade implements
		BCiSourceDataImporterNonTransactionalFacade {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiSourceDataImporterTransactionalService sourceDataImporterTransactionalService;

	@Autowired
	private BCiBenachrichtigungEmailService benachrichtigungEmailService;

	@Autowired
	private BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade berechnungLwPlanerAktuellesErgebnisNonTransactionalFacade;

	@Autowired
	private BCiBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade berechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade;

	@Autowired
	private BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade berechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade;

	@Autowired
	private BCiBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade berechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade;


	@Autowired
	private BCiPlanerJahresReportFacade planerJahresReportFacade;

	@Autowired
	private BCiDatenverarbeitungCore datenverarbeitungCore;

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		/* HPTASK Stefan Felber 09.04 17:09:20  IMPLEMENT */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Import Source Data";
	}

	@Override
	protected BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {

		BCigdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();
		BCsDatenverarbeitungFacadeHelper.reinitDatenverarbeitungProgressInfoOto(progressInfo);

		aProcessTask.setData(progressInfo);
		aProcessTask.setPhase("Import source data");
		aProcessTask.setProgress(0);

		log.info("SDI Start");

		// check if exist some import with date after last begin date data import run
		if (datenverarbeitungCore.existNewerSourceDataForSMPDataImport() == false) {
			log.info("SDI Skiped");
			return progressInfo;
		}

		Long idDatenverarbeitung = sourceDataImporterTransactionalService.createAndSaveDatenverarbeitung(BCnDatenverarbeitungTyp.IMPORT_DWH_DATEN);

		var icount = 1;

		log.info("SDI "+icount);
		icount++;

		// Calculate count of data to process
		List<Integer> haendlerList = sourceDataImporterTransactionalService.getHaendlerNummerListToImport();
		int haendlerToProcess = haendlerList.size();

		HashSet<BCiHaendlerVertragToImportTO> haendlerVertrageToImport = sourceDataImporterTransactionalService.getHaendlerVertragToImport();
		HashSet<BCiHaendlerVertragToImportTO> haendlerVertrageFromDB = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
		HashSet<BCiHaendlerVertragToImportTO> updateSet = new HashSet<>(haendlerVertrageToImport);
		updateSet.retainAll(haendlerVertrageFromDB);
		HashSet<BCiHaendlerVertragToImportTO> importSet = new HashSet<>(haendlerVertrageToImport);
		importSet.removeAll(haendlerVertrageFromDB);
		HashSet<BCiHaendlerVertragToImportTO> deleteSet = new HashSet<>(haendlerVertrageFromDB);
		deleteSet.removeAll(haendlerVertrageToImport);
		// take all changes
		int haendlerVertraegeToProcess = updateSet.size() + importSet.size() + deleteSet.size();
		importSet.addAll(updateSet); // unify into one set for a single pass import/update since the transactional service allows for it
		Map<String, List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>>> haendlerVertragMap = new HashMap<>();
		fillHaendlerVertragMapForImportProcess(importSet, false, haendlerVertragMap);
		fillHaendlerVertragMapForImportProcess(deleteSet, true, haendlerVertragMap);

		List<String> bestellungen = sourceDataImporterTransactionalService.getBestellungNummerListToImport(null); // 'null' takes all Bestellungen
		int bestellungenToProcess = bestellungen.size();

		List<BCcVExtImpModellMatrixEO> modellMatrixList = sourceDataImporterTransactionalService.getModellMatrixToImport();

		int modellMatrixToProcess = modellMatrixList.size();
		int allRecordsToProcess = haendlerToProcess + bestellungenToProcess + modellMatrixToProcess + haendlerVertraegeToProcess;

		progressInfo.setCountOfAllWaitingToProcess(allRecordsToProcess);
		progressInfo.setIdDatenverarbeitung(idDatenverarbeitung);

		log.info("SDI "+icount);
		icount++;

		///////////////////////////////////////
		// Process haendler list
		///////////////////////////////////////

		int index = 0;
		int jahr = Calendar.getInstance().get(Calendar.YEAR);

		for (Integer haendlerNummerAsInteger : haendlerList) {
			String haendlerNummer = haendlerNummerAsInteger.toString();
			index++;

			/* LPTASK Stefan Felber 11.04 01:22:12 this message has to me localized  */
			aProcessTask.setMessage(index + " von " + haendlerToProcess);
			aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, allRecordsToProcess));

			// If the import of the given car fails, the called method rollbacks DB changes and returns false.
			// In such a case we call another transactonal method updating counts in the Datenverarbeitung.
			try {
				sourceDataImporterTransactionalService.importHaendler(progressInfo, haendlerNummer, jahr);
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);

				if (index % 100 == 0) { // Just update state in Datenverarbeitung tables after each 100 processed records
					sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				}
			}
			catch (BCxFatalException e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				// Such exception should lead to import interruption.
				// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
				// The import ends up with a state FAILED.
				throw (e);
			}
			catch (Exception e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
			}
		}

		log.info("SDI "+icount);
		icount++;

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung for Haendler import finished");

		///////////////////////////////////////
		// Process haendler mvz/jvz import
		///////////////////////////////////////

		Map<String, List<BCcVExtImpHaendlerMvzEO>> haendlerMvzToImport = createHaendlerMvzMapToImport();
		int haendlerMvzToProcess = haendlerMvzToImport.size();

		// Update count of all records to import
		allRecordsToProcess += haendlerMvzToProcess;
		progressInfo.setCountOfAllWaitingToProcess(allRecordsToProcess);

		log.info("SDI "+icount);
		icount++;

		for (Map.Entry<String, List<BCcVExtImpHaendlerMvzEO>> haendlerMvzKeyValue : haendlerMvzToImport.entrySet()) {

			index++;

			/* LPTASK Stefan Felber 11.04 01:22:12 this message has to me localized  */
			aProcessTask.setMessage(index + " von " + haendlerMvzToProcess);
			aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, allRecordsToProcess));

			// If the import of the given car fails, the called method rollbacks DB changes and returns false.
			// In such a case we call another transactional method updating counts in the Datenverarbeitung.
			try {
				sourceDataImporterTransactionalService.importHaendlerMvz(
						progressInfo,
						haendlerMvzKeyValue.getKey(),
						haendlerMvzKeyValue.getValue());
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);

				if (index % 100 == 0) {  // Just update state in Datenverarbeitung tables after each 100 processed records
					sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				}
			}
			catch (BCxFatalException e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				// Such exception should lead to import interruption.
				// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
				// The import ends up with a state FAILED.
				throw (e);
			}
			catch (Exception e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
			}

		}

		log.info("SDI "+icount);
		icount++;

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung for MVZ/JVZ import finished");

		///////////////////////////////////////
		// Process haendler vertraege
		///////////////////////////////////////

		int subIndex = 0;
		for (String sapNr : haendlerVertragMap.keySet()) {
			List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> haendlerVertragList = haendlerVertragMap.get(sapNr);
			subIndex++;
			try {
				sourceDataImporterTransactionalService.importHaendlerVertragList(progressInfo, haendlerVertragList);
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + haendlerVertragList.size());
				if (subIndex == 8) {
					sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
					subIndex = 0;
				}
			}
			catch (BCxFatalException e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				throw e;
			}
			catch (Exception e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
			}
		}
		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung for Haendler Vertrag import finished");

		///////////////////////////////////////
		// Process bestellungen
		///////////////////////////////////////

		log.info("SDI "+icount);
		icount++;

		for (String bestellung : bestellungen) {
			index++;

			/* LPTASK Stefan Felber 11.04 01:22:12 this message has to me localized  */
			aProcessTask.setMessage(index + " von " + bestellungenToProcess);
			aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, allRecordsToProcess));

			// If the import of the given car fails, the called method rollbacks DB changes and returns false.
			// In such a case we call another transactional method updating counts in the Datenverarbeitung.
			try {
				sourceDataImporterTransactionalService.importBestellung(progressInfo, bestellung);
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);

				if (index % 100 == 0) { // Just update state in Datenverarbeitung tables after each 100 processed records
					sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				}
			}
			catch (BCxFatalException e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				// Such exception should lead to import interruption.
				// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
				// The import ends up with a state FAILED.
				throw (e);
			}
			catch (Exception e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
			}
		}
		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung for Bestellung import finished");

		log.info("SDI "+icount);
		icount++;

		///////////////////////////////////////
		// Process modell matrix
		///////////////////////////////////////

		for (BCcVExtImpModellMatrixEO bCcModellMatrixImpEO : modellMatrixList) {

			index++;

			/* LPTASK Stefan Felber 11.04 01:22:12 this message has to me localized  */
			aProcessTask.setMessage(index + " von " + modellMatrixToProcess);
			aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, allRecordsToProcess));

			// If the import of the given car fails, the called method rollbacks DB changes and returns false.
			// In such a case we call another transactional method updating counts in the Datenverarbeitung.
			try {
				sourceDataImporterTransactionalService.importModellMatrix(progressInfo, bCcModellMatrixImpEO);
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);

				if (index % 100 == 0) {  // Just update state in Datenverarbeitung tables after each 100 processed records
					sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				}
			}
			catch (BCxFatalException e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
				// Such exception should lead to import interruption.
				// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
				// The import ends up with a state FAILED.
				throw (e);
			}
			catch (Exception e) {
				sourceDataImporterTransactionalService.updateDatenverarbeitung(aProcessTask.getData());
			}
		}

		log.info("SDI "+icount);
		icount++;

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung for Modell Matrix import finished");

		// send benachrichtigung emails
		benachrichtigungEmailService.executeJob();

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"Emilbenachrichtigung finished");

		if (BCsCommonConsts.LW_PLANNER_ENABLED) {
			// run lwPlanerAktuellesErgebnisBerechnungJob
			berechnungLwPlanerAktuellesErgebnisNonTransactionalFacade.doDatenverarbeitung(aProcessTask, aConfiguration);

			log.info("SDI " + icount);
			icount++;

			sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
					progressInfo,
					BCnDatenverarbeitungMeldungTyp.INFO,
					"LwPlanerAktuellesErgebnis finished");
		}

		// run vfwPlanerAktuellesErgebnisBerechnungJob
		berechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade.doDatenverarbeitung(aProcessTask, aConfiguration);

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"VfwPlanerAktuellesErgebnis finished");

		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		// run fbcVfwPlanerAktuellesErgebnisBerechnungJob
		berechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade.doDatenverarbeitung(aProcessTask, aConfiguration);

		log.info("SDI "+icount);
		icount++;

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"FbcVfwPlanerAktuellesErgebnis finished");

		log.info("SDI "+icount);
		icount++;

		if (!BCcVfwFillialenPlanerFacade.DisableFilialenPlanner) {
			berechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade.doDatenverarbeitung(aProcessTask, aConfiguration);

			sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
					progressInfo,
					BCnDatenverarbeitungMeldungTyp.INFO,
					"VfwFilialenPlanerAktuellesErgebnis finished");

		}

		// run jahresreport
		int currentJahr = Calendar.getInstance().get(Calendar.YEAR);
		planerJahresReportFacade.createJahresPlanerReportSync(currentJahr);

		log.info("SDI "+icount);
		icount++;

		sourceDataImporterTransactionalService.addDatenverarbeitungMeldungAndActualizeCounters(
				progressInfo,
				BCnDatenverarbeitungMeldungTyp.INFO,
				"JahresReport finished");

		// Update latest state in Datenverarbeitung tables
		sourceDataImporterTransactionalService.finishDatenverarbeitung(aProcessTask.getData());

		log.info("SDI END");

		aProcessTask.setProgress(BCsProcessUtils.PROCESS_COMPLETE_CONST);
		return progressInfo;
	}

	/**
	 * Create haendler MVZ map to import map.
	 *
	 * @return haendlerNummer, {@link BCcVExtImpHaendlerMvzEO} map
	 */
	private Map<String, List<BCcVExtImpHaendlerMvzEO>> createHaendlerMvzMapToImport() {
		Map<String, List<BCcVExtImpHaendlerMvzEO>> map = new HashMap<>();
		List<BCcVExtImpHaendlerMvzEO> haendlerMvzEOList = sourceDataImporterTransactionalService.getHaendlerMvzKeyListToImport();
		// Get all haendler nummer from mvz
		List<String> haendlerNummerList = haendlerMvzEOList.stream().filter(BCsCommonUtils.distinctByKey(haendlerMvzEO -> haendlerMvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer())).map(
				hmvzi -> hmvzi.getExtImpHaendlerMvzPK().getHaendlerNummer()).collect(Collectors.toList());

		// Fill all haendler with haendler mvz EO to import
		haendlerNummerList.forEach(haendlerNummer ->
				map.put(
						haendlerNummer,
						haendlerMvzEOList.stream().filter(aHaendlerMvzEO -> haendlerNummer.equals(aHaendlerMvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer())).collect(
								Collectors.toList())));
		return map;
	}

	private void fillHaendlerVertragMapForImportProcess(
			HashSet<BCiHaendlerVertragToImportTO> aChangeSet, boolean aToDelete,
			Map<String, List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>>> aHaendlerVertragMap) {
		for (BCiHaendlerVertragToImportTO entry : aChangeSet) {
			List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> valuePairList = aHaendlerVertragMap.get(entry.getSapNummer());
			if (valuePairList == null) {
				valuePairList = new ArrayList<>();
				aHaendlerVertragMap.put(entry.getSapNummer(), valuePairList);
			}
			valuePairList.add(new BCcKeyValuePair<>(entry, aToDelete));
		}
	}

}
