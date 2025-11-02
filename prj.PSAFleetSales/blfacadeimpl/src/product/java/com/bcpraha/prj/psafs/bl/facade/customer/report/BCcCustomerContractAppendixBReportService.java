package com.bcpraha.prj.psafs.bl.facade.customer.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendixBReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractAppendixBReportService}
 * </p>
 * <p>
 * Description: Customer contract Appendix B report service implementation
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
 * @date 20. 10. 2015 14:46:34
 */
@Service
public class BCcCustomerContractAppendixBReportService extends
		BCcAbstractPsafsJasperReportService<BCiCustomerContractAppendixBReportDataOTO> implements BCiCustomerContractAppendixBReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/appendixb/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "appendixb.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractAppendixBReportDataOTO> aDataCommand) {

		BCiCustomerContractAppendixBReportDataOTO data = aDataCommand.getData();

		return data.getBusinessCustomerNumber()
				+ "_"
				+ BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_REPORT_APENDIXBREPORTNAME)
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
