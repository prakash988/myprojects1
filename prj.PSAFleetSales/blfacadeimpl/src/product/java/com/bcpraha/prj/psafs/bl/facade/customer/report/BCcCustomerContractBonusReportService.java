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
 * Title: {@link BCcCustomerContractBonusReportService}
 * </p>
 * <p>
 * Description: model report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/16/2021 12:40 PM
 */
@Service
public class BCcCustomerContractBonusReportService extends BCcAbstractPsafsJasperReportService<BCiCustomerContractReportDataOTO>
		implements BCiCustomerContractBonusReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/bonus/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "bonus.jasper";
	}

	@Override
	protected Map<String, Object> initializeReportParameters() {
		Map<String, Object> parameters = super.initializeReportParameters();
		parameters.put("MAIN_DIR", "com/bcpraha/prj/psafs/bl/facade/jasperreport/contract/bonus/");
		return parameters;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractReportDataOTO> aDataCommand) {
		BCiCustomerContractReportDataOTO data = aDataCommand.getData();

		return data.getBusinessCustomerNumber()
				+ "_"
				+ BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_REPORT_BONUSREPORTNAME)
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
