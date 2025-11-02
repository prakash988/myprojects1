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
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;

/**
 * <p>
 * Title: {@link BCcLwPlanerReportService}
 * </p>
 * <p>
 * Description: LW-Planer report service
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 3:32:24 PM
 */
@Service
public class BCcLwPlanerReportService extends BCcAbstractHdsmPoiReportService<BCiLwPlanerReportOTO> implements BCiLwPlanerReportService {

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Autowired
	private BCiDocumentCore documentCore;

	/**
	 * Default constructor
	 */
	public BCcLwPlanerReportService() {
		super();
	}

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiLwPlanerReportOTO aReportData) {
		if (!(aTemplateWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}
		BCiLwPlanerTemplateReportFiller reportFiller =  new BCcLwPlanerTemplateReportFiller((XSSFWorkbook) aTemplateWorkbook);
		return reportFiller.fill(aReportData);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected BCiDocumentOTO getReportTemplateDokument(BCiLwPlanerReportOTO aReportData) {
		BCcModellSetGruppeEO modelSetGruppe = planerDAO.getModellSetGruppeEO(
				BCnModellSetGruppe.LW,
				aReportData.getJahr());
		return modelSetGruppe != null ? documentCore.resolveDocumentOto(modelSetGruppe.getDokumentAlsReportSchablone()) : null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiLwPlanerReportOTO> aDataCommand) {
		// LW-Report_YYYYMMDD_HHMMSS.xlsx
		return "LW-Report_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				FILE_NAME_DATE_FORMAT,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
	}
}
