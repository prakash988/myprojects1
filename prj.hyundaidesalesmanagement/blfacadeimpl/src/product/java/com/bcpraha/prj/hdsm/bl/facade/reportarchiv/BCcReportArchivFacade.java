package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnReportArchivGridViewType;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivToHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCcgdReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCcgdReportArchivPortletItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCcgdReportArchivPortletOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.reportarchiv.BCcReportArchivDAO;
import com.bcpraha.prj.hdsm.dal.dao.reportarchiv.BCiReportArchivDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportTypEO;

/**
 * <p>
 * Title: {@link BCcReportArchivFacade}
 * </p>
 * <p>
 * Description: Report archiv facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:23 AM
 */
@Service
public class BCcReportArchivFacade extends BCcCommonFacade implements BCiReportArchivFacade {

	@Autowired
	private BCiReportArchivSecurityResolver reportArchivSecurityResolver;

	@Autowired
	private BCiReportArchivToHelper reportArchivToHelper;

	@Autowired
	private BCiDocumentCore documentCore;

	@Autowired
	private BCcReportArchivService reportArchivService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.VIEW_REPORT_ARCHIV_LIST)
	public BCiReportArchivOTO getReportArchiveBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiDaoManager daoManager = getDaoManager();
		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();

		List<BCiReportArchivItemOTO> reportArchivList = reportArchivDAO.getReportArchivList(
				aDataFilter);
		Long count = reportArchivDAO.getReportArchivItemCount(aDataFilter);

		BCnPermissionLevel exportItemListPermissionLevel = reportArchivSecurityResolver.resolveReportArchivListExportPermissionLevel(
				sessionBenutzer);

		return reportArchivToHelper.fillReportArchivOto(new BCcgdReportArchivOTO(), reportArchivList, count, exportItemListPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.VIEW_REPORT_ARCHIV_LIST)
	public BCiGridConfigurationOTO modifyReportArchivGridConfiguration(
			BCnReportArchivGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.VIEW_REPORT_ARCHIV_LIST)
	public List<BCiKeyValueOTO<String, String>> getReportTyp() {
		BCiDaoManager daoManager = getDaoManager();
		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();
		List<BCcReportTypEO> reportTypList = reportArchivDAO.getReportTypList();
		return reportArchivToHelper.fillReportTypList(reportTypList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.VIEW_REPORT_ARCHIV_LIST)
	public List<BCiKeyValueOTO<String, String>> getRollenList() {
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		List<BCcRolleEO> benutzerRollen = benutzerDAO.getBenutzerRolleDefinition();
		return reportArchivToHelper.fillBenutzerRollenOTO(benutzerRollen);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.EXPORT_REPORT_ARCHIV)
	public String getReportArchivBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createReportArchivBrowseExport(
				aFilter,
				aProcessTask));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.EXPORT_REPORT_ARCHIV)
	public BCiDocumentOTO getReportDocument(Long aIdReportArchiv) {
		BCiDaoManager daoManager = getDaoManager();
		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();
		BCcReportArchivEO reportArchivEO = reportArchivDAO.getReportArchivById(aIdReportArchiv);
		return documentCore.resolveDocumentOto(reportArchivEO.getDokument());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_ARCHIV_SECURITY_ACTION.VIEW_REPORT_ARCHIV_PORTLET)
	public BCiReportArchivPortletOTO getReportArchivPortletData() {
		BCiDaoManager daoManager = getDaoManager();
		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();
		List<BCiReportArchivPortletItemOTO> reportTypOTOList = new ArrayList<>();
		reportArchivDAO.getReportTypList().forEach(reportTyp -> {
			BCnReportTyp reportTypEnum = reportTyp.getReportTyp();
			BCcReportArchivEO lastReportArchiveEO = reportArchivDAO.getLastReportArchiveForSpecificReportType(reportTypEnum);
			if (lastReportArchiveEO != null) {
				reportTypOTOList.add(reportArchivToHelper.fillReportArchivPortletItemOTO(
						new BCcgdReportArchivPortletItemOTO(),
						reportTyp,
						lastReportArchiveEO));
			}
		});
		return reportArchivToHelper.fillReportArchivPortletData(new BCcgdReportArchivPortletOTO(), reportTypOTOList);
	}

	// ----------------------------------------------------------------------------------------------
	// Internal routines
	// ----------------------------------------------------------------------------------------------

	/**
	 * Create Report Archiv browse export
	 *
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createReportArchivBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
		BCiDaoManager daoManager = getDaoManager();
		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();

		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) reportArchivDAO::getReportArchivList);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void updateCreatorGeneratedReport()
	{
		reportArchivService.updateCreatorGeneratedReport();
	}
}
