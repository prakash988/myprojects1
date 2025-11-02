package com.bcpraha.prj.psafs.bl.facade.bonus.report;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcCommonLocalizedJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportDataOTO;

/**
 * <p>
 * Title: {@link BCcBonusReportService}
 * </p>
 * <p>
 * Description: bonus report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/24/2022 4:26 PM
 */
@Service
public class BCcBonusReportService extends BCcCommonLocalizedJasperReportService<BCiBonusReportDataOTO>
		implements BCiBonusReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "bonus.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiBonusReportDataOTO> aDataCommand) {
		return "Bonus_report";
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/bonus/";
	}

	@Override
	protected Map<String, Object> initializeReportParameters(BCiReportDataCommand<BCiBonusReportDataOTO> aReportDataCommand) {
		Map<String, Object> parameters = super.initializeReportParameters(aReportDataCommand);
		parameters.put("BONUS_MAIN_DIR", this.getSubreportDirectory() + "common/");
		parameters.put("MAIN_DIR", "com/bcpraha/prj/psafs/bl/facade/jasperreport/common/");
		return parameters;
	}
}
