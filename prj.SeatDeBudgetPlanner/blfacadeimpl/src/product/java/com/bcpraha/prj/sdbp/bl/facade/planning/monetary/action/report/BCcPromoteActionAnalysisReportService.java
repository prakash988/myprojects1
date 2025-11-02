package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionAnalysisReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisReportService}
 * </p>
 * <p>
 * Description: Promote action analysis report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2023 12:38
 */
@Service
public class BCcPromoteActionAnalysisReportService extends BCcAbstractSeatdebpPoiReportService<BCiPromoteActionAnalysisReportDataOTO>
		implements BCiPromoteActionAnalysisReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiPromoteActionAnalysisReportDataOTO aReportData) {
		return new BCcPromoteActionAnalysisReportFiller(aTemplateWorkbook).fill(aReportData);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiPromoteActionAnalysisReportDataOTO> aDataCommand) {
		return "Analysis";
	}

}
