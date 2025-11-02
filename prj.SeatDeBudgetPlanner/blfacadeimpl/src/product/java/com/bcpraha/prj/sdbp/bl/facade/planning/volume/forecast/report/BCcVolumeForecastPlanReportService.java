package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanReportDataOTO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanReportService}
 * </p>
 * <p>
 * Description: Volume forecast plan report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2022 16:30
 */
@Service
public class BCcVolumeForecastPlanReportService extends BCcAbstractSeatdebpPoiReportService<BCiVolumeForecastPlanReportDataOTO>
		implements BCiVolumeForecastPlanReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook, BCiVolumeForecastPlanReportDataOTO aReportData) {

		BCcVolumeForecastPlanReportFiller reportFiller = new BCcVolumeForecastPlanReportFiller((XSSFWorkbook) aWorkbook);
		Workbook workbook = reportFiller.fill(aReportData);

		return workbook;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiVolumeForecastPlanReportDataOTO> aDataCommand) {
		return "VolumeForecastReport_" + BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
