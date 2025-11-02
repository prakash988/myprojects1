package com.bcpraha.prj.psafs.bl.core.customer;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetCitroenDsDataReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetCitroenDsTemplateReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetPeugeot2DataReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetPeugeot2TemplateReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetPeugeotDataReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCcCustomerContractConditionCarModelSetPeugeotTemplateReportFiller;
import com.bcpraha.prj.psafs.bl.core.customer.contract.template.BCiCustomerContractConditionCarModelSetTemplateReportFiller;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionTemplateReportService}
 * </p>
 * <p>
 * Description: Car model set condition template report service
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
public class BCcCustomerContractConditionTemplateReportService
		extends BCcAbstractPsafsPoiReportService<BCiCustomerContractConditionTemplateReportDataOTO>
		implements BCiCustomerContractConditionTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiCustomerContractConditionTemplateReportDataOTO aReportData) {

		if (!(aTemplateWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		BCnCustomerContractConditionTemplateType templateType = aReportData.getTemplateType();
		boolean dataIncluded = aReportData.isDataIncluded();

		BCiCustomerContractConditionCarModelSetTemplateReportFiller reportFiller = createReportFiller(
				(XSSFWorkbook) aTemplateWorkbook,
				templateType,
				dataIncluded);
		Workbook workbook = reportFiller.fill(aReportData);

		return workbook;
	}

	private BCiCustomerContractConditionCarModelSetTemplateReportFiller createReportFiller(
			XSSFWorkbook aWorkbook,
			BCnCustomerContractConditionTemplateType aTemplateType,
			boolean aDataIncluded) {

		BCiCustomerContractConditionCarModelSetTemplateReportFiller reportFiller;
		if (BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_CIT.equals(aTemplateType)
				|| BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_DS.equals(aTemplateType)) {
			if (aDataIncluded) {
				reportFiller = new BCcCustomerContractConditionCarModelSetCitroenDsDataReportFiller(aWorkbook);
			}
			else {
				reportFiller = new BCcCustomerContractConditionCarModelSetCitroenDsTemplateReportFiller(aWorkbook);
			}
		}
		else if (BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1.equals(aTemplateType)) {
			if (aDataIncluded) {
				reportFiller = new BCcCustomerContractConditionCarModelSetPeugeotDataReportFiller(aWorkbook);
			}
			else {
				reportFiller = new BCcCustomerContractConditionCarModelSetPeugeotTemplateReportFiller(aWorkbook);
			}
		}
		else if (BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_2.equals(aTemplateType)) {
			if (aDataIncluded) {
				reportFiller = new BCcCustomerContractConditionCarModelSetPeugeot2DataReportFiller(aWorkbook);
			}
			else {
				reportFiller = new BCcCustomerContractConditionCarModelSetPeugeot2TemplateReportFiller(aWorkbook);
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
	protected String getReportName(BCiReportDataCommand<BCiCustomerContractConditionTemplateReportDataOTO> aDataCommand) {

		BCiCustomerContractConditionTemplateReportDataOTO carModelSetConditionTemplateReportDataOTO = aDataCommand.getData();
		String carModelSetCode = carModelSetConditionTemplateReportDataOTO.getCarModelSetCode();

		return "ConditionTemplate"
				+ carModelSetCode + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
