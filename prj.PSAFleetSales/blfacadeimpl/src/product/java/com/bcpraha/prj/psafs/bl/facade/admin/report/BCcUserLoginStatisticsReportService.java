package com.bcpraha.prj.psafs.bl.facade.admin.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportDataOTO;

/**
 * <p>
 * Title: {@link BCcUserLoginStatisticsReportService}
 * </p>
 * <p>
 * Description: User login statistics report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date May 20, 2014 2:38:22 PM
 */
@Service
public class BCcUserLoginStatisticsReportService extends BCcAbstractPsafsJasperReportService<BCiUserLoginStatisticsReportDataOTO> implements
		BCiUserLoginStatisticsReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "userLoginStatistics.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiUserLoginStatisticsReportDataOTO> aDataCommand) {
		return "Zugriffsstatistik_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/userloginstatistics/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected BCnReportExporterDescriptor getExporterDescriptor() {
		return BCnReportExporterDescriptor.XLS;
	}

}
