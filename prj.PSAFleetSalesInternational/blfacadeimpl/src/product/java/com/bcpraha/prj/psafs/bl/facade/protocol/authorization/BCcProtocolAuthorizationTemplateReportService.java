package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTemplateReportService}
 * </p>
 * <p>
 * Description: protocol authorization template report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/20/2021 3:27 PM
 */
@Service
public class BCcProtocolAuthorizationTemplateReportService
		extends BCcAbstractPsafsPoiReportService<BCiProtocolAuthorizationTemplateReportDataOTO>
		implements BCiProtocolAuthorizationTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		BCiProtocolAuthorizationTemplateReportFiller reportFiller = new BCcProtocolAuthorizationTemplateReportFiller(
				(XSSFWorkbook) aWorkbook,
				aReportData.getCurrencySymbol());
		Workbook workbook = reportFiller.fill(aReportData);

		return workbook;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return "com/bcpraha/prj/psafs/bl/facade/protocol/authorization/protocol_authorization_report_template.xlsm";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolAuthorizationTemplateReportDataOTO> aDataCommand) {
		BCiProtocolAuthorizationTemplateReportDataOTO protocolAuthorizationTemplateReportDataOTO = aDataCommand.getData();

		return BCsCommonUtils.concatenateValues(
				"_",
				BCsLocalizator.getText(protocolAuthorizationTemplateReportDataOTO.getProtocolAuthorizationLevel().getLocalizationKey())
						.replace("/", "-"),
				BCsLocalizator.getText(protocolAuthorizationTemplateReportDataOTO.getMandant().getLocalizationKey()),
				BCsLocalizator.getText(protocolAuthorizationTemplateReportDataOTO.getProtocolBehavior().getLocalizationKey()),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
	}

	@Override
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSM;
	}
}
