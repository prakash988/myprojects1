package com.bcpraha.prj.psafs.bl.facade.customer.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendix1ReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractAppendix1ReportService}
 * </p>
 * <p>
 * Description: Customer contract appendix 1 report service implementation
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
 * @date 7. 4. 2014 13:57:34
 */
@Service
public class BCcCustomerContractAppendix1ReportService extends
		BCcAbstractPsafsJasperReportService<BCiCustomerContractAppendix1ReportDataOTO> implements BCiCustomerContractAppendix1ReportService {

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/appendix1/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "appendix1.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractAppendix1ReportDataOTO> aDataCommand) {

		BCiCustomerContractAppendix1ReportDataOTO data = aDataCommand.getData();

		return data.getBusinessCustomerNumber()
				+ "_Anlage1_Fuhrparkprofil_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
