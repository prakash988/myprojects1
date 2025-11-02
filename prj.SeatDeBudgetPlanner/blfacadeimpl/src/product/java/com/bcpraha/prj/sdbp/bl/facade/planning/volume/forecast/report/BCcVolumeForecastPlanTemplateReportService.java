package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanTemplateReportService}
 * </p>
 * <p>
 * Description: Volume forecast plan template report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 13:54
 */
@Service
public class BCcVolumeForecastPlanTemplateReportService
		extends BCcAbstractSeatdebpPoiReportService<BCiVolumeForecastPlanTemplateReportDataOTO>
		implements BCiVolumeForecastPlanTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiVolumeForecastPlanTemplateReportDataOTO aReportData) {

		BCcVolumeForecastPlanTemplateReportFiller reportFiller = new BCcVolumeForecastPlanTemplateReportFiller((XSSFWorkbook) aWorkbook);
		Workbook workbook = reportFiller.fill(aReportData);

		return workbook;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiVolumeForecastPlanTemplateReportDataOTO> aDataCommand) {
		return "VolumeForecastImportTemplate_" + BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
