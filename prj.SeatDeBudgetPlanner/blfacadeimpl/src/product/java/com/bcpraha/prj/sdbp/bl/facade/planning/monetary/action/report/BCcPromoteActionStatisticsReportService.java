package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsReportService}
 * </p>
 * <p>
 * Description: Promote action statistics report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.08.2019 12:35
 */
@Service
public class BCcPromoteActionStatisticsReportService extends BCcAbstractSeatdebpPoiReportService<BCiPromoteActionStatisticsReportDataOTO>
		implements BCiPromoteActionStatisticsReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiPromoteActionStatisticsReportDataOTO aReportData) {
		return new BCcPromoteActionStatisticsReportFiller(aTemplateWorkbook).fill(aReportData);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiPromoteActionStatisticsReportDataOTO> aDataCommand) {
		BCiPromoteActionStatisticsReportDataOTO promoteActionStatisticsReportDataOTO = aDataCommand.getData();
		return promoteActionStatisticsReportDataOTO.getPromoteActionName() + "_" + "Plan-Ist-Vergleich";
	}

}
