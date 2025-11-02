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
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerReportService}
 * </p>
 * <p>
 * Description: VFW planer report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 9/23/2019 1:42 PM
 */
@Service
public class BCcVfwPlanerReportService extends BCcAbstractHdsmPoiReportService<BCiVfwPlanerReportOTO> implements BCiVfwPlanerReportService {

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Autowired
	private BCiDocumentCore documentCore;

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiVfwPlanerReportOTO aReportData) {
		if (!(aTemplateWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}
		BCiVfwPlanerTemplateReportFiller reportFiller =  new BCcVfwPlanerTemplateReportFiller((XSSFWorkbook) aTemplateWorkbook);
		return reportFiller.fill(aReportData);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected BCiDocumentOTO getReportTemplateDokument(BCiVfwPlanerReportOTO aReportData) {
		BCcModellSetGruppeEO modelSetGruppe = planerDAO.getModellSetGruppeEO(
				BCnModellSetGruppe.VFW,
				aReportData.getJahr());
		return modelSetGruppe != null ? documentCore.resolveDocumentOto(modelSetGruppe.getDokumentAlsReportSchablone()) : null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiVfwPlanerReportOTO> aDataCommand) {
		// LW-Report_YYYYMMDD_HHMMSS.xlsx
		return "VFW-Report_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				FILE_NAME_DATE_FORMAT,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
	}

}
