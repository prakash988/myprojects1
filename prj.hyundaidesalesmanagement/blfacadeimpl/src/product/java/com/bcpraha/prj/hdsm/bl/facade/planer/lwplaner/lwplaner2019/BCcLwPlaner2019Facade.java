
package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019;

import java.util.Date;
import java.util.List;

import javax.security.auth.login.LoginException;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.core.planer.report.BCiLwPlanerReportService;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCcAbstractLwPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtResourceOTO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerFacade}
 * </p>
 * <p>
 * Description: Haendler facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/1/19 3:36 PM
 */
@Service
public class BCcLwPlaner2019Facade extends BCcAbstractLwPlanerFacade implements BCiLwPlaner2019Facade {

	private static final int SUPPORTED_YEAR = 2019;

	@Autowired
	private BCiLwPlaner2019Core lwPlaner2019Core;

	@Autowired
	private BCiLwPlanerReportService lwPlanerReportService;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return lwPlaner2019Core;
	}

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() { return BCnModellSetGruppe.LW; }

	@Override
	protected int getSupportedYear() {return SUPPORTED_YEAR; }

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPlanerResultOTO getPlanerData(@Valid @ValidTO BCiPlanerRequestITO aRequest) {
		Integer requestJahr = aRequest.getJahr();
		Long requestIdHaendler = aRequest.getIdHaendler();

		// Check if data should be evaluated
		Date calculationDate = planerCommons.resolveCalculationDateWithTime(requestJahr);
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.LW)) {
			BCiPlanerCache inputData = lwPlaner2019Core.getPlanerInputData(requestJahr, calculationDate, requestIdHaendler);

			// "Messung gesamt" is special line only on Uebersicht tab (in the past it was called "Aktuelle Messung gesamt")
			List<BCiEventOTO> aktuelleGesamt = lwPlaner2019Core.getDataForGesamt(
					requestJahr,
					calculationDate,
					inputData.getObsoletePlanerSubTabData(),
					inputData.getObsoleteAktuelleMessungMinAnzahl());
			BCigdPlanerUebersichtResourceOTO aktuelleGesamtOTO = lwPlanerTOHelper.fillAktuelleMessungGesamt(
					aktuelleGesamt,
					BCsLocalizator.getText(BCrgHDSMBundle.MESSUNG_GESAMT),
					inputData.getObsoleteAktuelleMessungMinAnzahl(),
					inputData.getObsoleteAktuelleMessungAktuelleAnzahl());
			aktuelleGesamtOTO.setLevel(0);

			BCnPermissionLevel permissionLevel = this.getPlanerModifyAusnahmegenehmigungPermissionLevel(aRequest.getIdHaendler(), aRequest.getJahr(), getModellSetGruppeTyp());

			// Get session Benutzer
			BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
			BCnPermissionLevel ausnahmegenehmigungCreatePermissionLevel = permissionLevel;
			BCnPermissionLevel ausnahmegenehmigungModificationPermissionLevel = permissionLevel;
			BCnPermissionLevel ausnahmegenehmigungViewPermissionLevel = planerSecurityResolver.resolvePlanerViewAusnahmegenehmigungPermissionLevel(
					sessionBenutzer);

			return lwPlanerTOHelper.fillLwFullSchedulerData2019(
					new BCcgdPlanerDataOTO(),
					calculationDate,
					inputData.getObsoletePlanerSubTabData(),
					aktuelleGesamtOTO,
					inputData.getStichtagPeriodeErgebnis(),
					inputData.geStichtagAusnahmegenehmigungMap(),
					ausnahmegenehmigungCreatePermissionLevel,
					ausnahmegenehmigungModificationPermissionLevel,
					ausnahmegenehmigungViewPermissionLevel
			);
		}
		else {
			return getNoPlanerDataMessage();
		}
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(
			Long aIdHaendler, Integer aJahr, Long aIdStichtagmessungToInclude) {

		BCnPermissionLevel permissionLevel = getPlanerModifyAusnahmegenehmigungPermissionLevel(aIdHaendler, this.getSupportedYear(), this.getModellSetGruppeTyp());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel))
		{
			//Access denies = Zugriff verweigert
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
		}

		BCigdPlanerAusnahmegenehmigungStichtagmessungOTO ausnahmegenehmigungStichtagmessungOTO = new BCcgdPlanerAusnahmegenehmigungStichtagmessungOTO();

		List<BCiPlanerStichtagmessungOTO> allowedStichtagPeriods = computeAllowedStichtagPeriodListForAusnahmegenehmigung(
				BCnModellSetGruppe.LW,
				aJahr,
				aIdHaendler,
				aIdStichtagmessungToInclude);

		ausnahmegenehmigungStichtagmessungOTO.setDefaultIdStichtagmessung(null);
		ausnahmegenehmigungStichtagmessungOTO.setStichtagmessung(allowedStichtagPeriods);

		return ausnahmegenehmigungStichtagmessungOTO;
	}

//	@Override
//	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
//	public BCiPortletBasicInfoOTO getPortletBasicInfo() {
//		BCnPermissionLevel searchHaendlerInPortletPermissionLevel = planerSecurityResolver.resolvePortletSearchHaendlerPermissionLevel(
//				getSessionBenutzer());
//
//		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.LW);
//
//		return lwPlanerTOHelper.fillPortletBasicInfo(
//				new BCcgdPortletBasicInfoOTO(),
//				calculationDate,
//				planerCommons.getSupportedJahre(BCnModellSetGruppe.LW),
//				searchHaendlerInPortletPermissionLevel);
//	}

//	@Override
//	@Transactional(readOnly = true)
//	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
//	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
//		Long requestIdHaendler = aRequestITO.getIdHaendler();
//		int jahr = SUPPORTED_YEAR;
//		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.LW);
//
//		// Check if data should be evaluated
//		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.LW)) {
//			BCiPlanerCache inputData = lwPlaner2019Core.getPlanerInputData(jahr, calculationDate, requestIdHaendler);
//			return resolvePortletData(inputData);
//		}
//		else {
//			return fillAndGetNoPlanerDataMessage(new BCcgdMessageOTO());
//		}
//	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public Long createLwPlanerReportSync(Integer aJahr) {
		return createLwReportDocument(aJahr, null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createLwPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createLwReportDocument(
				aJahr,
				aProcessTask));
	}

	private Long createLwReportDocument(
			Integer aJahr,
			BCcProcessTask<Long> aProcessTask) {
		long startTime = System.currentTimeMillis();
		Date calculationDate = planerCommons.resolveCalculationDateWithTime(aJahr);
		Long docId = getDataReportExecutor().generateReport(
				lwPlanerReportService,
				aProcessTask,
				() -> lwPlaner2019Core.calculateLwReportData(aJahr, calculationDate));

		long dauer = System.currentTimeMillis() - startTime;

		// Datenstand (last import end datum) for Report data
		Date datenstand = lwPlaner2019Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(docId, BCnReportTyp.LW_REPORT, datenstand, dauer, aJahr, documentCore.getTemporalDocHandlingCommand());
		return docId;
	}

	@Override
	protected boolean getIsAsfPlanner() {
		return false;
	}

//	private BCiOutputDataObject resolvePortletData(BCiPlanerCache aInputData) {
//		BCiPortletDataOTO dataWithoutMinAnzahl = lwPlaner2019Core.calculatePlanerErgebnis(
//				aInputData.getJahr(),
//				aInputData.getCalculationForDate(),
//				aInputData.getObsoleteBestellungenList(),
//				aInputData.getObsoleteModellSetsList(),
//				aInputData.getHauptHaendlerEO(),
//				aInputData.getObsoleteModellSetsMinAnzahlMap(),
//				aInputData.getStichtagPeriodeErgebnis());
//		return lwPlaner2019Core.calculatePortletDataWithMinAnzahl(dataWithoutMinAnzahl, aInputData, BCnModellSetGruppe.LW);
//
//	}

}
