package com.bcpraha.prj.psafs.bl.facade.finance.approval.report;

import java.awt.Color;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.IndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportItemOTO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalReportService}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Report Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2022 10:23
 */
@Service
public class BCcFinancialApprovalReportService
		extends BCcAbstractPsafsPoiReportService<BCiFinancialApprovalReportDataOTO>
		implements BCiFinancialApprovalReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiFinancialApprovalReportDataOTO aReportData) {

		Sheet sheet = aWorkbook.createSheet();

		Map<BCnCellType, CellStyle> cellStyleMap = createCellStyleMap(aWorkbook);

		int maxAuthorizationCount = aReportData.getFinancialApprovalReportItemList().stream()
				.map(BCiFinancialApprovalReportItemOTO::getFinancialApprovalReportAuthorizationItemList)
				.mapToInt(List::size)
				.max()
				.orElse(0);

		fillHeader(sheet, maxAuthorizationCount, cellStyleMap);
		fillData(sheet, aReportData, cellStyleMap);

		return aWorkbook;
	}

	private void fillHeader(
			Sheet aSheet,
			int aMaxAuthorizationCount,
			Map<BCnCellType, CellStyle> aCellStyleMap) {

		for (int i = 0; i < 50 + aMaxAuthorizationCount * 10; i++) {
			aSheet.setColumnWidth(i, 4500);
		}

		CellStyle headerCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CELL);

		Row firstRow = aSheet.createRow(0);
		Row headerDescriptionRow = aSheet.createRow(3);
		Row headerRow = aSheet.createRow(4);
		headerRow.setHeight((short) 1450);

		BCsPoiUtils.createValueCell(
				firstRow,
				0,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_SHEETNAME),
				aCellStyleMap.get(BCnCellType.SHEET_NAME_CELL),
				1,
				6);

		BCsPoiUtils.createValueCell(
				headerDescriptionRow,
				0,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_DESCRIPTION),
				aCellStyleMap.get(BCnCellType.HEADER_DESCRIPTION_CELL),
				1,
				60);

		int colIdx = 0;
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FINANCIALAPPROVALCODE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CUSTOMERCODE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CUSTOMERNATIONALIDENT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CREATEDAT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_MARKETNAME),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_MANDANTNAME),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FINANCIALAPPROVALSTATE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROTOCOLCODE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROFITABILITYSTUDYCRE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROTOCOLOWNERNAME),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_REQUESTERNAME),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CARUTILIZATIONTYPE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FINANCIALAPPROVALTYPE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FINANCIALAPPROVALAUTH),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_REQUESTERCOMPANYDEPAR),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_REQUESTERTELEPHONE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_REQUESTERSITE),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROFITABILITYSTUDYCODE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_TOTALCARCOUNT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFIELD_REQUESTEDTOTALCARCOUNT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ICECARCOUNT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_BEVPERCENTAGE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_BEVCARCOUNT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PHEVPERCENTAGE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PHEVCARCOUNT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_GROSSPROFITPERCAR),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROFITRATIO),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_GROSSPROFITGAP),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CO2ICE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_EXCHANGERATE),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_MARKETTYPE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_SALESTYPE),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CUSTOMERNAME),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ZIPCITY),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CUSTOMERCATEGORYNAME),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISF2M),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ADDITIONALF2MLMARGIN),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISBUYBACK),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_MAXIMALMILAGE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_MINIMALRETENTION),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_SCHEDULEDDELIVERYSINCE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_SCHEDULEDDELIVERYUNTIL),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ENVISAGEDRETURNSINCE),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ENVISAGEDRETURNUNTIL),
				headerCellStyle);

		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_AVERAGEMONTHLYHOLDING),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISLATEPAYMENTPENALTY),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISPAYMENTTERMS),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PAYMENTTERMSINDAYS),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PRICEGUARANTEEINMONTHS),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_DISCOUNTGUARANTEEINMO),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISFORCEDINTERNATIONAL),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISINTERNATIONALVALIDA),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISINTERNATIONALCORPOR),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISINTERNATIONALLTRACC),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_PROPOSEDSEGMENTS),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISDELIVEREDFROMINVENT),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_ISDECREASEOFCARS),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_TOTALCUSTOMERINVENTORY),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_BRANDSHARERATIO),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_CONFIDENTIAL),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerRow,
				colIdx++,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_COMMENTS),
				headerCellStyle);

		for (int i = 0; i < aMaxAuthorizationCount; i++) {

			BCsPoiUtils.createValueCell(
					headerDescriptionRow,
					colIdx,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FAWDESCRIPTION),
					aCellStyleMap.get(BCnCellType.HEADER_FAW_DESCRIPTION_CELL),
					1,
					10);

			CellStyle headerFawCellStyle = i % 2 == 0
					? aCellStyleMap.get(BCnCellType.HEADER_FAW_DARK_CELL)
					: aCellStyleMap.get(BCnCellType.HEADER_FAW_LIGHT_CELL);

			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_AUTHORIZATIONGROUPNAME) + (i + 1),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_FIRSTNAME),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_LASTNAME),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_USERCODE),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_AUTHORIZATIONLEVEL),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_AUTHORIZATIONTYPE),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_VALIDATIONSTARTDATE),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_TIMETOCONFIRM),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_AUTHORIZATIONSTATE),
					headerFawCellStyle);
			BCsPoiUtils.createValueCell(
					headerRow,
					colIdx++,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_HEADER_COMMENT),
					headerFawCellStyle);
		}
	}

	private void fillData(
			Sheet aSheet,
			BCiFinancialApprovalReportDataOTO aReportDataOTO,
			Map<BCnCellType, CellStyle> aCellStyleMap) {
		int rowNum = 5;
		Row row;
		for (BCiFinancialApprovalReportItemOTO reportItemOTO : aReportDataOTO.getFinancialApprovalReportItemList()) {
			row = aSheet.createRow(rowNum++);
			fillDataRow(row, reportItemOTO, aCellStyleMap);
		}
	}

	private void fillDataRow(
			Row aRow,
			BCiFinancialApprovalReportItemOTO aReportItemOTO,
			Map<BCnCellType, CellStyle> aCellStyleMap) {

		String currencySymbol = aReportItemOTO.getCurrencySymbol();
		BCnDistanceUnitType distanceUnitType = aReportItemOTO.getDistanceUnitType();

		CellStyle percentageCellStyle = aCellStyleMap.get(BCnCellType.PERCENTAGE_CELL);
		CellStyle dateCellStyle = aCellStyleMap.get(BCnCellType.DATE_CELL);
		CellStyle hyperlinkCellStyle = aCellStyleMap.get(BCnCellType.HYPERLINK_CELL);

		int colIdx = 0;
		if (StringUtils.isNotEmpty(aReportItemOTO.getFinancialApprovalUrl())) {
			BCsPoiUtils.createFormulaCell(
					aRow,
					colIdx++,
					"HYPERLINK(\"" + aReportItemOTO.getFinancialApprovalUrl() + "\", \"" + aReportItemOTO.getFinancialApprovalCode() + "\")",
					hyperlinkCellStyle);
		}
		else {
			BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancialApprovalCode(), null);
		}

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCustomerCode(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCustomerNationalIdent(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCreatedAt(), dateCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getMarketName(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getMandantName(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancialApprovalState(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getProtocolCode(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getProfitabilityStudyCreateAt(), dateCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getProtocolOwnerName(), null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getRequesterName(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCarUtilizationType(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancialApprovalTypeName(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancialApprovalAuthorizationRuleNames(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getRequesterCompanyDepartment(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getRequesterTelephone(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getRequesterSite(), null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getProfitabilityStudyCode(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getTotalCarCount(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getRequestedTotalCarCount(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getIceCarCount(), null);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				BCsCommonUtils.convertPercentageToNumber(aReportItemOTO.getBevPercentage()),
				percentageCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getBevCarCount(), null);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				BCsCommonUtils.convertPercentageToNumber(aReportItemOTO.getPhevPercentage()),
				percentageCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getPhevCarCount(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveCurrencyCellValue(aReportItemOTO.getGrossProfitPerCar(), currencySymbol), null);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				BCsCommonUtils.convertPercentageToNumber(aReportItemOTO.getProfitRatio()),
				percentageCellStyle);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				resolveCurrencyCellValue(aReportItemOTO.getGrossProfitGap(), currencySymbol),
				null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCo2Ice(), null);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				resolveCurrencyCellValue(aReportItemOTO.getExchangeRate(), currencySymbol),
				null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getMarketType(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getSalesType(), null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getCustomerName(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getZipAndCity(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancialApprovalCustomerCategoryName(), null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getFinancingType(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolvePerUnitCellValue(aReportItemOTO.getAdditionalF2mMargin(), currencySymbol), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getBuybackType(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveDistanceCellValue(aReportItemOTO.getMaximalMileage(), distanceUnitType), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getMinimalRetention(), null);

		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getScheduledDeliverySince(), dateCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getScheduledDeliveryUntil(), dateCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getEnvisagedReturnSince(), dateCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getEnvisagedReturnUntil(), dateCellStyle);

		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				resolveCurrencyCellValue(aReportItemOTO.getAverageMonthlyHoldingCost(), currencySymbol),
				null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsLatePaymentPenalty()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsPaymentTerms()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getPaymentTermLeadTimeInDays(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getPriceGuaranteeInMonths(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getDiscountGuaranteeInMonths(), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsForcedInternationalValidation()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsInternationalValidation()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsInternationalCorporateAccount()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsInternationalLtrAccount()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, String.join(", ", aReportItemOTO.getFinancialApprovalCarSegmentNameList()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsDeliveredFromInventory()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.getIsDecreaseOfCars()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveCarsCellValue(aReportItemOTO.getTotalCustomerInventory()), null);
		BCsPoiUtils.createValueCell(
				aRow,
				colIdx++,
				BCsCommonUtils.convertPercentageToNumber(aReportItemOTO.getBrandShareRatio()),
				percentageCellStyle);
		BCsPoiUtils.createValueCell(aRow, colIdx++, resolveBooleanCellValue(aReportItemOTO.isConfidential()), null);
		BCsPoiUtils.createValueCell(aRow, colIdx++, aReportItemOTO.getComments(), null);

		for (BCiFinancialApprovalReportAuthorizationItemOTO authorizationItemOTO : aReportItemOTO.getFinancialApprovalReportAuthorizationItemList()) {

			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getAuthorizationGroupName(), null);
			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getFirstName(), null);
			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getLastName(), null);
			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getUserCode(), null);
			BCsPoiUtils.createValueCell(
					aRow,
					colIdx++,
					authorizationItemOTO.getAuthorizationLevel(),
					null);
			BCsPoiUtils.createValueCell(
					aRow,
					colIdx++,
					authorizationItemOTO.getAuthorizationType(),
					null);
			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getValidationStartDate(), dateCellStyle);

			BCsPoiUtils.createValueCell(aRow, colIdx++, resolveDurationCellValue(authorizationItemOTO.getTimeToConfirm()), null);
			BCsPoiUtils.createValueCell(
					aRow,
					colIdx++,
					authorizationItemOTO.getAuthorizationState(),
					null);
			BCsPoiUtils.createValueCell(aRow, colIdx++, authorizationItemOTO.getComment(), null);
		}

	}

	private String resolveDurationCellValue(Duration aValue) {
		if (aValue == null) {
			return null;
		}
		return String.format(
				"%d:%02d:%02d",
				aValue.toHours(),
				aValue.toMinutesPart(),
				aValue.toSecondsPart());
	}

	private String resolvePerUnitCellValue(BigDecimal aValue, String aCurrencySymbol) {
		if (aValue == null) {
			return null;
		}
		return aValue + aCurrencySymbol + "/" + BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_UNIT);
	}

	private String resolveCurrencyCellValue(BigDecimal aValue, String aCurrencySymbol) {
		if (aValue == null) {
			return null;
		}
		return aValue + " " + aCurrencySymbol;
	}

	private String resolveDistanceCellValue(Integer aValue, BCnDistanceUnitType aDistanceUnitType) {
		if (aValue == null) {
			return null;
		}
		return aValue + " " + aDistanceUnitType.getText();
	}

	private String resolveCarsCellValue(Integer aValue) {
		if (aValue == null) {
			return null;
		}
		return aValue + " " + BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_CARS);
	}

	private String resolveBooleanCellValue(Boolean aValue) {
		if (aValue == null) {
			return null;
		}
		return aValue
				? BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_YES)
				: BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCE_APPROVAL_REPORT_NO);
	}

	private Map<BCnCellType, CellStyle> createCellStyleMap(Workbook aWorkbook) {

		Font boldFont = aWorkbook.createFont();
		boldFont.setBold(true);

		Font bigBoldFont = aWorkbook.createFont();
		bigBoldFont.setBold(true);
		bigBoldFont.setFontHeight((short) 360);

		IndexedColorMap indexedColorMap = new DefaultIndexedColorMap();

		XSSFColor lightGray = new XSSFColor(new Color(242, 242, 242), indexedColorMap);
		XSSFColor darkGray = new XSSFColor(new Color(217, 217, 217), indexedColorMap);
		XSSFColor green = new XSSFColor(new Color(146, 208, 80), indexedColorMap);
		XSSFColor blue = new XSSFColor(new Color(0, 176, 240), indexedColorMap);

		CellStyle sheetNameCellStyle = createCellStyle(aWorkbook, bigBoldFont, null, false);
		CellStyle headerDescriptionCellStyle = createCellStyle(aWorkbook, null, green, true);
		CellStyle headerFawDescriptionCellStyle = createCellStyle(aWorkbook, null, blue, true);
		CellStyle headerCellStyle = createCellStyle(aWorkbook, boldFont, null, false);
		headerCellStyle.setWrapText(true);
		CellStyle headerFawLightCellStyle = createCellStyle(aWorkbook, boldFont, lightGray, false);
		CellStyle headerFawDarkCellStyle = createCellStyle(aWorkbook, boldFont, darkGray, false);
		CellStyle percentageCellStyle = createCellStyle(aWorkbook, null, null, false);
		percentageCellStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("0%"));
		CellStyle dateCellStyle = createCellStyle(aWorkbook, null, null, false);
		dateCellStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));

		Font hyperlinkFont = aWorkbook.createFont();
		hyperlinkFont.setUnderline(XSSFFont.U_SINGLE);
		hyperlinkFont.setColor(IndexedColors.BLUE.getIndex());
		CellStyle hyperlinkCellStyle = createCellStyle(aWorkbook, hyperlinkFont, null, false);

		return Map.of(
				BCnCellType.SHEET_NAME_CELL, sheetNameCellStyle,
				BCnCellType.HEADER_DESCRIPTION_CELL, headerDescriptionCellStyle,
				BCnCellType.HEADER_FAW_DESCRIPTION_CELL, headerFawDescriptionCellStyle,
				BCnCellType.HEADER_CELL, headerCellStyle,
				BCnCellType.HEADER_FAW_LIGHT_CELL, headerFawLightCellStyle,
				BCnCellType.HEADER_FAW_DARK_CELL, headerFawDarkCellStyle,
				BCnCellType.PERCENTAGE_CELL, percentageCellStyle,
				BCnCellType.DATE_CELL, dateCellStyle,
				BCnCellType.HYPERLINK_CELL, hyperlinkCellStyle);
	}

	private CellStyle createCellStyle(Workbook aWorkbook, Font aFont, XSSFColor aBackgroundColor, boolean aCenter) {
		XSSFCellStyle cellStyle = (XSSFCellStyle) aWorkbook.createCellStyle();

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}

		if (aBackgroundColor != null) {
			cellStyle.setFillForegroundColor(aBackgroundColor);
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}

		if (aCenter) {
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
		}

		return cellStyle;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiFinancialApprovalReportDataOTO> aDataCommand) {

		return "FinancialApprovalWorkflow_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"dd_MM_yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
	}

	private enum BCnCellType {
		SHEET_NAME_CELL,
		HEADER_DESCRIPTION_CELL,
		HEADER_FAW_DESCRIPTION_CELL,
		HEADER_CELL,
		HEADER_FAW_LIGHT_CELL,
		HEADER_FAW_DARK_CELL,
		PERCENTAGE_CELL,
		DATE_CELL,
		HYPERLINK_CELL
	}

	@Override
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSX_WINDOW_BIG_DATA;
	}
}