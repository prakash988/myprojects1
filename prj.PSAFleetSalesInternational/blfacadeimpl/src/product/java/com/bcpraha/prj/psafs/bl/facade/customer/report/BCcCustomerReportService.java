package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcCommonLocalizedJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerReportService}
 * </p>
 * <p>
 * Description: customer report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/21/2022 2:48 PM
 */
@Service
public class BCcCustomerReportService extends BCcCommonLocalizedJasperReportService<BCiCustomerReportDataOTO>
		implements BCiCustomerReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "customer.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerReportDataOTO> aDataCommand) {
		return "Customer_report";
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/customer/";
	}

	@Override
	protected Map<String, Object> initializeReportParameters(BCiReportDataCommand<BCiCustomerReportDataOTO> aReportDataCommand) {
		Map<String, Object> parameters = super.initializeReportParameters(aReportDataCommand);
		parameters.put("CUSTOMER_MAIN_DIR", this.getSubreportDirectory() + "common/");
		parameters.put("MAIN_DIR", "com/bcpraha/prj/psafs/bl/facade/jasperreport/common/");
		return parameters;
	}
}
