package com.bcpraha.prj.psafs.bl.core.protocol;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.core.protocol.template.BCcProtocolBaseConditionCarModelSetDataReportFiller;
import com.bcpraha.prj.psafs.bl.core.protocol.template.BCcProtocolBaseConditionCarModelSetTemplateReportFiller;
import com.bcpraha.prj.psafs.bl.core.protocol.template.BCiProtocolBaseConditionCarModelSetTemplateReportFiller;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTemplateReportService}
 * </p>
 * <p>
 * Description: Protocol base condition template report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 11:52
 */
@Service
public class BCcProtocolBaseConditionTemplateReportService
		extends BCcAbstractPsafsPoiReportService<BCiProtocolBaseConditionTemplateReportDataOTO>
		implements BCiProtocolBaseConditionTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiProtocolBaseConditionTemplateReportDataOTO aReportData) {

		if (!(aTemplateWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		BCnProtocolBaseConditionTemplateType templateType = aReportData.getTemplateType();
		boolean dataIncluded = aReportData.isDataIncluded();
		String currencySymbol = aReportData.getCurrencySymbol();

		BCiProtocolBaseConditionCarModelSetTemplateReportFiller reportFiller = createReportFiller(
				(XSSFWorkbook) aTemplateWorkbook,
				templateType,
				dataIncluded,
				currencySymbol);
		Workbook workbook = reportFiller.fill(aReportData);

		return workbook;
	}

	private BCiProtocolBaseConditionCarModelSetTemplateReportFiller createReportFiller(
			XSSFWorkbook aWorkbook,
			BCnProtocolBaseConditionTemplateType aTemplateType,
			boolean aDataIncluded,
			String aCurrencySymbol) {

		BCiProtocolBaseConditionCarModelSetTemplateReportFiller reportFiller;
		if (BCnProtocolBaseConditionTemplateType.CAR_MODEL_SET.equals(aTemplateType)) {
			if (aDataIncluded) {
				reportFiller = new BCcProtocolBaseConditionCarModelSetDataReportFiller(aWorkbook, aCurrencySymbol);
			}
			else {
				reportFiller = new BCcProtocolBaseConditionCarModelSetTemplateReportFiller(aWorkbook, aCurrencySymbol);
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported template type [" + aTemplateType + "]");
		}

		return reportFiller;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSX;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolBaseConditionTemplateReportDataOTO> aDataCommand) {

		BCiProtocolBaseConditionTemplateReportDataOTO protocolBaseConditionTemplateReportDataOTO = aDataCommand.getData();
		String carModelSetCode = protocolBaseConditionTemplateReportDataOTO.getCarModelSetCode();

		return BCsCommonUtils.concatenateValues(
				"_",
				"ConditionTemplate",
				carModelSetCode,
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
	}
}
