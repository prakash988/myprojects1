package com.bcpraha.prj.hdsm.bl.core.planer.report;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.report.BCcAbstractHdsmPoiReportService;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwFillialenPlanerReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanersReportService}
 * </p>
 * <p>
 * Description: Service for Vfw FillialenP laners Report
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 23-02-2022 11:51
 */
@Service
public class BCcVfwFillialenPlanersReportService extends BCcAbstractHdsmPoiReportService<BCiVfwFillialenPlanerReportOTO> implements
		BCiVfwFillialenPlanersReportService {

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Autowired
	private BCiDocumentCore documentCore;

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiVfwFillialenPlanerReportOTO aReportData) {
		if (!(aTemplateWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}
		BCiVfwFillialenPlanerTemplateReportFiller reportFiller = new BCcVfwFillialenPlanerTemplateReportFiller((XSSFWorkbook) aTemplateWorkbook);
		return reportFiller.fill(aReportData);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected BCiDocumentOTO getReportTemplateDokument(BCiVfwFillialenPlanerReportOTO aReportData) {
		BCcModellSetGruppeEO modelSetGruppe = planerDAO.getModellSetGruppeEO(
				BCnModellSetGruppe.VFW_FILLIALEN,
				aReportData.getJahr());
		return modelSetGruppe != null ? documentCore.resolveDocumentOto(modelSetGruppe.getDokumentAlsReportSchablone()) : null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiVfwFillialenPlanerReportOTO> aDataCommand) {
		// LW-Report_YYYYMMDD_HHMMSS.xlsx
		return "VFW-Filialen-Report_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				FILE_NAME_DATE_FORMAT,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
	}

}
