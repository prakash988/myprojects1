package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcCommonLocalizedJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryCustomerReportService}
 * </p>
 * <p>
 * Description: subsidiary customer report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.12.2022 12:44
 */
@Service("customerSubsidiaryCustomerReportService")
public class BCcCustomerSubsidiaryCustomerReportService extends BCcCommonLocalizedJasperReportService<BCiCustomerSubsidiaryReportDataOTO>
		implements BCiCustomerSubsidiaryReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "subsidiary.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerSubsidiaryReportDataOTO> aDataCommand) {
		return "customer_subsidiary_report";
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/subsidiary/customer/";
	}

	@Override
	protected Map<String, Object> initializeReportParameters(BCiReportDataCommand<BCiCustomerSubsidiaryReportDataOTO> aReportDataCommand) {
		Map<String, Object> parameters = super.initializeReportParameters(aReportDataCommand);
		parameters.put("SUBSIDIARY_MAIN_DIR", this.getSubreportDirectory() + "common/");
		parameters.put("MAIN_DIR", "com/bcpraha/prj/psafs/bl/facade/jasperreport/common/");
		return parameters;
	}
}
