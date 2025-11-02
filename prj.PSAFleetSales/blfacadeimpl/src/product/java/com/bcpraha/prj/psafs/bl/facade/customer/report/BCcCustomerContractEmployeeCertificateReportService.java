package com.bcpraha.prj.psafs.bl.facade.customer.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractEmployeeCertificateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateReportService}
 * </p>
 * <p>
 * Description: Customer contract employee certificate report service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 9.12.2015 10:45:34
 */
@Service
public class BCcCustomerContractEmployeeCertificateReportService
		extends BCcAbstractPsafsJasperReportService<BCiCustomerContractEmployeeCertificateReportDataOTO> implements
		BCiCustomerContractEmployeeCertificateReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/employeecertificate/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "employeeCertificate.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractEmployeeCertificateReportDataOTO> aDataCommand) {

		BCiCustomerContractEmployeeCertificateReportDataOTO reportDataOTO = aDataCommand.getData();

		return "Berichtigungsschein_" + reportDataOTO.getEmployeeCerticateNumber()
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}

