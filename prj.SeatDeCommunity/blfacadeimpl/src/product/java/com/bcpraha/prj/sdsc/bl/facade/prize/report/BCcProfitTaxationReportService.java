package com.bcpraha.prj.sdsc.bl.facade.prize.report;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Map;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractSeatdescJasperReportService;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportDataOTO;

/**
 * <p>
 * Title: {@link BCcProfitTaxationReportService}
 * </p>
 * <p>
 * Description: The profit taxation report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.11.2018 11:30
 */
@Service
public class BCcProfitTaxationReportService extends BCcAbstractSeatdescJasperReportService<BCiProfitTaxationReportDataOTO>
		implements BCiProfitTaxationReportService {

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/sdsc/bl/facade/jasperreport/competition/profittaxation/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "profitTaxation.jasper";
	}

	@Override
	protected Map<String, Object> initializeReportParameters() {
		Map<String, Object> parameters = super.initializeReportParameters();

		DecimalFormat df = ((DecimalFormat) NumberFormat.getNumberInstance(LocaleContextHolder.getLocale()));
		df.applyPattern("#,##0.00");

		parameters.put("PRICE_FORMATTER", df);

		return parameters;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProfitTaxationReportDataOTO> aDataCommand) {

		BCiProfitTaxationReportDataOTO profitTaxationReportDataOTO = aDataCommand.getData();
		String reportName = "Aufstellung_Gewinne_" + profitTaxationReportDataOTO.getYear() + "_";

		return reportName
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
	}
}
