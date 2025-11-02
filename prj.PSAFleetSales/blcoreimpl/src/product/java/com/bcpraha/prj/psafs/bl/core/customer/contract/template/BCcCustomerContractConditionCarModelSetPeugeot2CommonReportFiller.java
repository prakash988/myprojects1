package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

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
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetPeugeot2CommonReportFiller}
 * </p>
 * <p>
 * Description: customer contract condition car model set peugeot 2 common report filler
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
public abstract class BCcCustomerContractConditionCarModelSetPeugeot2CommonReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiCustomerContractConditionTemplateReportDataOTO, XSSFWorkbook>
		implements BCiCustomerContractConditionCarModelSetTemplateReportFiller {

	private final XSSFCellStyle headerStyle;
	private final XSSFCellStyle contractTypeNameStyle;
	private final XSSFCellStyle lockedStyle;
	private final XSSFCellStyle centerValueStyle;

	protected BCcCustomerContractConditionCarModelSetPeugeot2CommonReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

		XSSFColor darkBlue = new XSSFColor(new Color(22, 54, 92));
		XSSFColor lighterBlue = new XSSFColor(new Color(54, 96, 145));
		XSSFColor yellow = new XSSFColor(new Color(253, 253, 1));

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

		contractTypeNameStyle = aWorkbook.createCellStyle();
		contractTypeNameStyle.setFont(font);
		contractTypeNameStyle.setBorderLeft(BorderStyle.THIN);
		contractTypeNameStyle.setBorderTop(BorderStyle.THIN);
		contractTypeNameStyle.setBorderBottom(BorderStyle.THIN);
		contractTypeNameStyle.setBorderRight(BorderStyle.THIN);
		contractTypeNameStyle.setFillForegroundColor(lighterBlue);
		contractTypeNameStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		contractTypeNameStyle.setAlignment(HorizontalAlignment.CENTER);
		contractTypeNameStyle.setVerticalAlignment(VerticalAlignment.CENTER);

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

		lockedStyle = aWorkbook.createCellStyle();
		lockedStyle.cloneStyleFrom(valueStyle);
		lockedStyle.setFillForegroundColor(yellow);
		lockedStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	}

	@Override
	public Workbook fill(BCiCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO) {

		Workbook workbook = getWorkbook();

		Sheet sheet = workbook.createSheet("Konditionen");
		int rowIndex = createHeader(sheet, aCustomerContractConditionTemplateReportDataOTO);

		List<String> customerContractTypeNameList = aCustomerContractConditionTemplateReportDataOTO.getCustomerContractTypeNameList();
		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = aCustomerContractConditionTemplateReportDataOTO.getReportItemList();

		for (BCiCustomerContractConditionTemplateReportItemOTO carModelSetConditionTemplateReportItemOTO : reportItemList) {
			Row row = sheet.createRow(rowIndex++);
			int columnIndex = 0;

			BCsPoiReportUtils.createValueCell(row, columnIndex++, carModelSetConditionTemplateReportItemOTO.getCarModelCode(), lockedStyle);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carModelSetConditionTemplateReportItemOTO.getCarModelName(), lockedStyle);
			columnIndex++;

			BCcBonusData bonusData = computeBonusList(carModelSetConditionTemplateReportItemOTO);
			BigDecimal discount = BCsCommonUtils.convertPercentageToNumber(bonusData.discount);
			BigDecimal bonus = BCsCommonUtils.convertPercentageToNumber(bonusData.bonus);

			for (int i = 0; i < customerContractTypeNameList.size(); i++) {

				BCsPoiReportUtils.createValueCell(row, columnIndex++, discount == null ? StringUtils.EMPTY : discount, centerValueStyle);
				BCsPoiReportUtils.createValueCell(row, columnIndex++, bonus == null ? StringUtils.EMPTY : bonus, centerValueStyle);
				columnIndex++;
			}
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, 2);

		return workbook;
	}

	private int createHeader(
			Sheet aSheet,
			BCiCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO) {

		BCnCustomerContractConditionTemplateType templateType = aCustomerContractConditionTemplateReportDataOTO.getTemplateType();

		int i = 0;

		Row row = aSheet.createRow(i++);
		BCsPoiReportUtils.createValueCell(row, 0, templateType.getTemplateCode(), lockedStyle);

		row = aSheet.createRow(i++);
		row.setHeightInPoints(35);
		BCsPoiReportUtils.createValueCell(row, 0, "Modellset-ID", headerStyle);
		BCsPoiReportUtils.createValueCell(row, 1, aCustomerContractConditionTemplateReportDataOTO.getCarModelSetCode(), lockedStyle);

		Row subHeaderRow = aSheet.createRow(i++);
		subHeaderRow.setHeightInPoints(25);
		BCsPoiReportUtils.createValueCell(subHeaderRow, 0, "Modell-ID", headerStyle);
		BCsPoiReportUtils.createValueCell(subHeaderRow, 1, "Modellbezeichnung", headerStyle);

		createSpacer(row, 2);
		createSpacer(subHeaderRow, 2);

		List<String> customerContractTypeNameList = aCustomerContractConditionTemplateReportDataOTO.getCustomerContractTypeNameList();

		int columnNumber = 3;
		for (String contractTypeName : customerContractTypeNameList) {
			BCsPoiReportUtils.createValueCell(row, columnNumber, contractTypeName, contractTypeNameStyle, 1, 2);

			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber, "Nachlass", headerStyle);
			aSheet.setColumnWidth(columnNumber++, 5100);

			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber, "BK-Prämie", headerStyle);
			aSheet.setColumnWidth(columnNumber++, 5100);

			createSpacer(subHeaderRow, columnNumber++);
		}

		return i;
	}

	private void createSpacer(Row aRow, int aColumnIndex) {
		Cell cell = BCsPoiReportUtils.createValueCell(aRow, aColumnIndex, StringUtils.EMPTY, null);

		cell.getSheet().setColumnWidth(aColumnIndex, 600);
	}

	protected abstract BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO);

	protected static class BCcBonusData {

		protected static final BCcBonusData NULL_BONUS_DATA = new BCcBonusData(null, null);

		private final BigDecimal discount;
		private final BigDecimal bonus;

		public BCcBonusData(BigDecimal aDiscount, BigDecimal aBonus) {
			discount = aDiscount;
			bonus = aBonus;
		}

		public BigDecimal getDiscount() {
			return discount;
		}

		public BigDecimal getBonus() {
			return bonus;
		}
	}

}
