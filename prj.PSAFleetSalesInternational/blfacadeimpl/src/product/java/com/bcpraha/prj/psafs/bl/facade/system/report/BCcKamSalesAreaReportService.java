package com.bcpraha.prj.psafs.bl.facade.system.report;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;

/**
 * <p>
 * Title: {@link BCcKamSalesAreaReportService}
 * </p>
 * <p>
 * Description: Kam sales area report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 1. 2. 2016 14:25:40
 */
@Service
public class BCcKamSalesAreaReportService extends BCcAbstractPsafsJasperReportService<BCiKamSalesAreaReportDataOTO>
		implements BCiKamSalesAreaReportService {

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/kamsalesarea/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "kamSalesArea.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiKamSalesAreaReportDataOTO> aDataCommand) {
		return "Definition KAM Distrikte_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
	}

}
