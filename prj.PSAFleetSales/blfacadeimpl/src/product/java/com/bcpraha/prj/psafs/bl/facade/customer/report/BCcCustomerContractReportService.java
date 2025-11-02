package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.util.Map;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractReportService}
 * </p>
 * <p>
 * Description: Customer contract report service implementation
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
public class BCcCustomerContractReportService extends BCcAbstractPsafsJasperReportService<BCiCustomerContractReportDataOTO> implements
		BCiCustomerContractReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/report/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "contract.jasper";
	}

	@Override
	protected Map<String, Object> initializeReportParameters() {
		Map<String, Object> parameters = super.initializeReportParameters();
		parameters.put("COMMON_SUBREPORT_DIR", resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/common/"));
		return parameters;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractReportDataOTO> aDataCommand) {

		BCiCustomerContractReportDataOTO data = aDataCommand.getData();
		String contractTypeAlias = data.getCustomerContractTypeAlias();

		return data.getBusinessCustomerNumber()
				+ "_"
				+ contractTypeAlias
				+ "_inkl."
				+ BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_REPORT_APENDIXAREPORTNAME)
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
