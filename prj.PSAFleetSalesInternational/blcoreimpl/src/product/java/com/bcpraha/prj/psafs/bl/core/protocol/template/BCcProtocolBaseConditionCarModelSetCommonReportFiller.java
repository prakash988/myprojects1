package com.bcpraha.prj.psafs.bl.core.protocol.template;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelSetCommonReportFiller}
 * </p>
 * <p>
 * Description: Protocol base condition car model set peugeot 2 common report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 4:36 PM
 */
public abstract class BCcProtocolBaseConditionCarModelSetCommonReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiProtocolBaseConditionTemplateReportDataOTO, XSSFWorkbook>
		implements BCiProtocolBaseConditionCarModelSetTemplateReportFiller {

	private final XSSFCellStyle headerStyle;
	private final XSSFCellStyle protocolTypeNameStyle;
	private final XSSFCellStyle lockedStyle;
	private final XSSFCellStyle centerValueStyle;
	private final XSSFCellStyle monetaryAmountStyle;

	protected BCcProtocolBaseConditionCarModelSetCommonReportFiller(XSSFWorkbook aWorkbook, String aCurrencySymbol) {
		super(aWorkbook);

		DefaultIndexedColorMap indexedColorMap = new DefaultIndexedColorMap();

		XSSFColor darkBlue = new XSSFColor(new Color(22, 54, 92), indexedColorMap);
		XSSFColor lighterBlue = new XSSFColor(new Color(54, 96, 145), indexedColorMap);
		XSSFColor yellow = new XSSFColor(new Color(253, 253, 1), indexedColorMap);

		Font font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());

		headerStyle = aWorkbook.createCellStyle();
		headerStyle.setFont(font);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setFillForegroundColor(darkBlue);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());

		protocolTypeNameStyle = aWorkbook.createCellStyle();
		protocolTypeNameStyle.setFont(font);
		protocolTypeNameStyle.setBorderLeft(BorderStyle.THIN);
		protocolTypeNameStyle.setBorderTop(BorderStyle.THIN);
		protocolTypeNameStyle.setBorderBottom(BorderStyle.THIN);
		protocolTypeNameStyle.setBorderRight(BorderStyle.THIN);
		protocolTypeNameStyle.setFillForegroundColor(lighterBlue);
		protocolTypeNameStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		protocolTypeNameStyle.setAlignment(HorizontalAlignment.CENTER);
		protocolTypeNameStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		XSSFCellStyle valueStyle = aWorkbook.createCellStyle();
		valueStyle.setBorderLeft(BorderStyle.THIN);
		valueStyle.setBorderTop(BorderStyle.THIN);
		valueStyle.setBorderBottom(BorderStyle.THIN);
		valueStyle.setBorderRight(BorderStyle.THIN);
		valueStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		centerValueStyle = aWorkbook.createCellStyle();
		centerValueStyle.cloneStyleFrom(valueStyle);
		centerValueStyle.setAlignment(HorizontalAlignment.CENTER);
		centerValueStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("0.00%"));

		monetaryAmountStyle = aWorkbook.createCellStyle();
		monetaryAmountStyle.cloneStyleFrom(valueStyle);
		monetaryAmountStyle.setAlignment(HorizontalAlignment.CENTER);
		if (aCurrencySymbol != null) {
			monetaryAmountStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("#,##0.00_)\"" + aCurrencySymbol + "\""));
		}

		lockedStyle = aWorkbook.createCellStyle();
		lockedStyle.cloneStyleFrom(valueStyle);
		lockedStyle.setFillForegroundColor(yellow);
		lockedStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	}

	@Override
	public Workbook fill(BCiProtocolBaseConditionTemplateReportDataOTO aProtocolBaseConditionTemplateReportDataOTO) {

		Workbook workbook = getWorkbook();

		String mandantName = BCsLocalizator.getText(aProtocolBaseConditionTemplateReportDataOTO.getMandant().getLocalizationKey());
		Sheet sheet = workbook.createSheet(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_SHEETNAME) + " (" + mandantName + ")");
		int rowIndex = createHeader(sheet, aProtocolBaseConditionTemplateReportDataOTO);

		List<String> protocolTypeNameList = aProtocolBaseConditionTemplateReportDataOTO.getProtocolTypeNameList();
		List<BCiProtocolBaseConditionTemplateReportItemOTO> reportItemList = aProtocolBaseConditionTemplateReportDataOTO.getReportItemList();

		for (BCiProtocolBaseConditionTemplateReportItemOTO protocolBaseConditionTemplateReportItemOTO : reportItemList) {
			Row row = sheet.createRow(rowIndex++);
			int columnIndex = 0;

			BCsPoiUtils.createValueCell(row, columnIndex++, protocolBaseConditionTemplateReportItemOTO.getCarModelCode(), lockedStyle);
			BCsPoiUtils.createValueCell(row, columnIndex++, protocolBaseConditionTemplateReportItemOTO.getCarModelName(), lockedStyle);
			columnIndex++;

			BCcBonusData bonusData = resolveBonusData(protocolBaseConditionTemplateReportItemOTO);

			BigDecimal discount = BCsCommonUtils.convertPercentageToNumber(bonusData.getDiscount());
			BigDecimal dealerRestMargin = BCsCommonUtils.convertPercentageToNumber(bonusData.getDealerRestMargin());
			BigDecimal dealerRestMarginAmount = bonusData.getDealerRestMarginAmount();

			for (int i = 0; i < protocolTypeNameList.size(); i++) {

				BCsPoiUtils.createValueCell(row, columnIndex++, discount == null ? StringUtils.EMPTY : discount, centerValueStyle);
				BCsPoiUtils.createValueCell(
						row,
						columnIndex++,
						dealerRestMargin == null ? StringUtils.EMPTY : dealerRestMargin,
						centerValueStyle);
				BCsPoiUtils.createValueCell(
						row,
						columnIndex++,
						dealerRestMarginAmount == null ? StringUtils.EMPTY : dealerRestMarginAmount,
						monetaryAmountStyle);
				columnIndex++;
			}
		}

		BCsPoiUtils.autoSizeAllColumns(sheet, 2);

		return workbook;
	}

	private int createHeader(
			Sheet aSheet,
			BCiProtocolBaseConditionTemplateReportDataOTO aProtocolBaseConditionTemplateReportDataOTO) {

		BCnProtocolBaseConditionTemplateType templateType = aProtocolBaseConditionTemplateReportDataOTO.getTemplateType();

		int i = 0;

		Row row = aSheet.createRow(i++);
		BCsPoiUtils.createValueCell(row, 0, templateType.getTemplateCode(), lockedStyle);

		row = aSheet.createRow(i++);
		row.setHeightInPoints(35);
		BCsPoiUtils.createValueCell(row, 0, BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_CARMODELSETCODE), headerStyle);
		BCsPoiUtils.createValueCell(row, 1, aProtocolBaseConditionTemplateReportDataOTO.getCarModelSetCode(), lockedStyle);

		Row subHeaderRow = aSheet.createRow(i++);
		subHeaderRow.setHeightInPoints(25);
		BCsPoiUtils.createValueCell(subHeaderRow, 0, BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_CARMODELCODE), headerStyle);
		BCsPoiUtils.createValueCell(subHeaderRow, 1, BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_CARMODELNAME), headerStyle);

		createSpacer(row, 2);
		createSpacer(subHeaderRow, 2);

		List<String> protocolTypeNameList = aProtocolBaseConditionTemplateReportDataOTO.getProtocolTypeNameList();

		int columnNumber = 3;
		for (String protocolTypeName : protocolTypeNameList) {
			BCsPoiUtils.createValueCell(row, columnNumber, protocolTypeName, protocolTypeNameStyle, 1, 3);

			BCsPoiUtils.createValueCell(
					subHeaderRow, columnNumber, BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_DISCOUNT), headerStyle);
			aSheet.setColumnWidth(columnNumber++, 5100);

			BCsPoiUtils.createValueCell(
					subHeaderRow,
					columnNumber,
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_DEALERRESTMARGIN),
					headerStyle);
			aSheet.setColumnWidth(columnNumber++, 7100);

			BCsPoiUtils.createValueCell(
					subHeaderRow,
					columnNumber,
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_TEMPLATE_DEALERRESTMARGINAMOUNT),
					headerStyle);
			aSheet.setColumnWidth(columnNumber++, 8100);

			createSpacer(subHeaderRow, columnNumber++);
		}

		return i;
	}

	private void createSpacer(Row aRow, int aColumnIndex) {
		Cell cell = BCsPoiUtils.createValueCell(aRow, aColumnIndex, StringUtils.EMPTY, null);

		cell.getSheet().setColumnWidth(aColumnIndex, 600);
	}

	protected abstract BCcBonusData resolveBonusData(BCiProtocolBaseConditionTemplateReportItemOTO aProtocolBaseConditionTemplateReportItemOTO);

	protected static class BCcBonusData {

		protected static final BCcBonusData NULL_BONUS_DATA = new BCcBonusData(null, null, null);

		private final BigDecimal discount;
		private final BigDecimal dealerRestMargin;
		private final BigDecimal dealerRestMarginAmount;

		public BCcBonusData(BigDecimal aDiscount, BigDecimal aDealerRestMargin, BigDecimal aDealerRestMarginAmount) {
			discount = aDiscount;
			dealerRestMargin = aDealerRestMargin;
			dealerRestMarginAmount = aDealerRestMarginAmount;
		}

		public BigDecimal getDiscount() {
			return discount;
		}

		public BigDecimal getDealerRestMargin() {
			return dealerRestMargin;
		}

		public BigDecimal getDealerRestMarginAmount() {
			return dealerRestMarginAmount;
		}
	}

}