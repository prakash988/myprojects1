package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019;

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
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiLwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.core.planer.report.BCiVfwPlanerReportService;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiVfwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCcAbstractVfwPlanerFacade;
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
 * Title: {@link BCcVfwPlaner2019Facade}
 * </p>
 * <p>
 * Description: VFW-Planer facade method
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/26/2019 7:24 AM
 */
@Service
public class BCcVfwPlaner2019Facade extends BCcAbstractVfwPlanerFacade implements BCiVfwPlaner2019Facade {

	private static final int SUPPORTED_YEAR = 2019;

	@Autowired
	private BCiVfwPlanerTOHelper vfwPlanerTOHelper;

	/* NPTASK ladislav.nagy 01.04.2020 21:37 Why does VFW-Planer depend on LW-Planer? */
	@Autowired
	private BCiLwPlaner2019Core lwPlaner2019Core;

	@Autowired
	private BCiVfwPlaner2019Core vfwPlaner2019Core;

	/* NPTASK ladislav.nagy 01.04.2020 21:37 Why does VFW-Planer depend on LW-Planer? */
	@Autowired
	private BCiLwPlanerTOHelper lwPlanerTOHelper;

	@Autowired
	private BCiVfwPlanerReportService vfwPlanerReportService;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwPlaner2019Core;
	}

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() { return BCnModellSetGruppe.VFW; }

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
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
			BCiPlanerCache inputData = vfwPlaner2019Core.getPlanerInputData(requestJahr, calculationDate, requestIdHaendler);

			// "Messung gesamt" is special line only on Uebersicht tab (in the past it was called "Aktuelle Messung gesamt")
			List<BCiEventOTO> aktuelleGesamt = vfwPlaner2019Core.getDataForGesamt(
					requestJahr,
					calculationDate,
					inputData.getObsoletePlanerSubTabData(),
					inputData.getObsoleteAktuelleMessungMinAnzahl());
			BCigdPlanerUebersichtResourceOTO aktuelleGesamtOTO = lwPlanerTOHelper.fillAktuelleMessungGesamt(
					aktuelleGesamt,
					BCsLocalizator.getText(BCrgHDSMBundle.MESSUNG_GESAMT),
					inputData.getObsoleteAktuelleMessungMinAnzahl(),
					inputData.getObsoleteAktuelleMessungAktuelleAnzahl());
			/* LPTASK ladislav.nagy 22.06.2020 20:31 Lw 2019 Facade calls here: aktuelleGesamtOTO.setLevel(0);
			*   What does the calling and why iot is not here in VFW Planer as well ? */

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
					ausnahmegenehmigungViewPermissionLevel);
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
				BCnModellSetGruppe.VFW,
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
//		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW);
//
//		return vfwPlanerTOHelper.fillPortletBasicInfo(
//				new BCcgdPortletBasicInfoOTO(),
//				calculationDate,
//				planerCommons.getSupportedJahre(BCnModellSetGruppe.VFW),
//				searchHaendlerInPortletPermissionLevel);
//	}
//
//	@Override
//	@Transactional(readOnly = true)
//	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
//	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
//		Long requestIdHaendler = aRequestITO.getIdHaendler();
//		int jahr = SUPPORTED_YEAR;
//		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW);
//
//		// Check if data should be evaluated
//		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
//			BCiPlanerCache inputData = vfwPlaner2019Core.getPlanerInputData(jahr, calculationDate, requestIdHaendler);
//			return resolvePortletData(inputData);
//		}
//		else {
//			return fillAndGetNoPlanerDataMessage(new BCcgdMessageOTO());
//		}
//	}
//
//	private BCiOutputDataObject resolvePortletData(BCiPlanerCache aInputData) {
//		BCiPortletDataOTO dataWithoutMinAnzahl = vfwPlaner2019Core.calculatePlanerErgebnis(
//				aInputData.getJahr(),
//				aInputData.getCalculationForDate(),
//				aInputData.getObsoleteBestellungenList(),
//				aInputData.getObsoleteModellSetsList(),
//				aInputData.getHauptHaendlerEO(),
//				aInputData.getObsoleteModellSetsMinAnzahlMap(),
//				aInputData.getStichtagPeriodeErgebnis());
//		return lwPlaner2019Core.calculatePortletDataWithMinAnzahl(dataWithoutMinAnzahl, aInputData, BCnModellSetGruppe.VFW);
//	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public Long createVfwPlanerReportSync(Integer aJahr) {
		return createVfwReportDocument(aJahr, null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createVfwPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createVfwReportDocument(
				aJahr,
				aProcessTask));
	}

	/**
	 * Create VFW planer report document
	 *
	 * @param aJahr jahr for which report should be calculated
	 * @param aProcessTask process task
	 * @return document ID
	 */
	private Long createVfwReportDocument(
			Integer aJahr,
			BCcProcessTask<Long> aProcessTask) {
		long startTime = System.currentTimeMillis();
		Date calculationDate = planerCommons.resolveCalculationDateWithTime(aJahr);
		Long docId = getDataReportExecutor().generateReport(
				vfwPlanerReportService,
				aProcessTask,
				() -> vfwPlaner2019Core.calculateVfwReportData(aJahr, calculationDate));

		long dauer = System.currentTimeMillis() - startTime;

		// Datenstand (last import end datum) for Report data
		Date datenstand = lwPlaner2019Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(docId, BCnReportTyp.VFW_REPORT, datenstand, dauer, aJahr, documentCore.getTemporalDocHandlingCommand());
		return docId;
	}

}
