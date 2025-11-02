package com.bcpraha.prj.psafs.bl.facade.contact.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContactReportService}
 * </p>
 * <p>
 * Description: Customer contact report service implementation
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
 * @date Jun 24, 2014 9:53:53 AM
 */
@Service
public class BCcCustomerContactReportService extends BCcAbstractPsafsJasperReportService<BCiCustomerContactReportDataOTO> implements
		BCiCustomerContactReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "customerContact.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContactReportDataOTO> aDataCommand) {
		return "KAM-Kundenbetreuung_"
				+ BCsCommonUtils.formatDateTime(
				aDataCommand.getData().getExportDate(),
				"yyyyMMdd-HHmmss",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/customercontact/";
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
