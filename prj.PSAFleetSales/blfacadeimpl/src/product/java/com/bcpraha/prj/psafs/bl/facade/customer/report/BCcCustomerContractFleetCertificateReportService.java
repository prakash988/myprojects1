package com.bcpraha.prj.psafs.bl.facade.customer.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractFleetCertificateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractFleetCertificateReportService}
 * </p>
 * <p>
 * Description: Customer contract fleet certificate report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 23. 2. 2017 12:05:58
 */
@Service
public class BCcCustomerContractFleetCertificateReportService extends
		BCcAbstractPsafsJasperReportService<BCiCustomerContractFleetCertificateReportDataOTO>
		implements BCiCustomerContractFleetCertificateReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/fleetcertificate/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "fleetCertificate.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractFleetCertificateReportDataOTO> aDataCommand) {
		BCiCustomerContractFleetCertificateReportDataOTO data = aDataCommand.getData();

		return data.getBusinessCustomerNumber()
				+ "_"
				+ "Fuhrparkbescheinigung"
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
