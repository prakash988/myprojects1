package com.bcpraha.prj.psafs.bl.facade.protocol.report;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcCommonLocalizedJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCustomerReportService}
 * </p>
 * <p>
 * Description: Protocol report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 13:40
 */
@Service("protocolCustomerReportService")
public class BCcProtocolCustomerReportService extends BCcCommonLocalizedJasperReportService<BCiProtocolReportDataOTO>
		implements BCiProtocolReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "protocol.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolReportDataOTO> aDataCommand) {
		return "Protocol_report";
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/protocol/customer/";
	}

	@Override
	protected Map<String, Object> initializeReportParameters(BCiReportDataCommand<BCiProtocolReportDataOTO> aReportDataCommand) {
		Map<String, Object> parameters = super.initializeReportParameters(aReportDataCommand);
		parameters.put("PROTOCOL_MAIN_DIR", this.getSubreportDirectory() + "common/");
		parameters.put("MAIN_DIR", "com/bcpraha/prj/psafs/bl/facade/jasperreport/common/");
		return parameters;
	}

}
