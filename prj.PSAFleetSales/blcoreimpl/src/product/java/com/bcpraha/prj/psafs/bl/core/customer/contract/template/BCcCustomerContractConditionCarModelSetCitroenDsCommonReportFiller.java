package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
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
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetCitroenDsCommonReportFiller}
 * </p>
 * <p>
 * Description: customer contract condition car model set citroen ds common report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 4:34 PM
 */
public abstract class BCcCustomerContractConditionCarModelSetCitroenDsCommonReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiCustomerContractConditionTemplateReportDataOTO, XSSFWorkbook>
		implements BCiCustomerContractConditionCarModelSetTemplateReportFiller {

	private final XSSFCellStyle headerStyle;
	private final XSSFCellStyle headerWithSeparatorStyle;
	private final XSSFCellStyle contractTypeNameStyle;
	private final XSSFCellStyle lockedValueStyle;
	private final XSSFCellStyle valueStyle;
	private final XSSFCellStyle percentageValueStyle;
	private final XSSFCellStyle lockedValueWithSeparatorStyle;
	private final XSSFCellStyle percentageValueWithSeparatorStyle;

	/**
	 * @param aWorkbook work book
	 */
	protected BCcCustomerContractConditionCarModelSetCitroenDsCommonReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

		XSSFColor lightBlue = new XSSFColor(new Color(182, 221, 231));
		XSSFColor grey = new XSSFColor(new Color(216, 216, 216));
		XSSFColor yellow = new XSSFColor(new Color(253, 253, 1));

		Font font = aWorkbook.createFont();
		font.setBold(true);
		headerStyle = aWorkbook.createCellStyle();
		headerStyle.setFont(font);
		headerStyle.setBorderTop(BorderStyle.MEDIUM);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setFillForegroundColor(grey);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		headerWithSeparatorStyle = aWorkbook.createCellStyle();
		headerWithSeparatorStyle.cloneStyleFrom(headerStyle);
		headerWithSeparatorStyle.setBorderRight(BorderStyle.MEDIUM);

		contractTypeNameStyle = aWorkbook.createCellStyle();
		contractTypeNameStyle.cloneStyleFrom(headerWithSeparatorStyle);
		contractTypeNameStyle.setFillForegroundColor(lightBlue);
		contractTypeNameStyle.setAlignment(HorizontalAlignment.CENTER);

		lockedValueStyle = aWorkbook.createCellStyle();
		lockedValueStyle.setBorderBottom(BorderStyle.THIN);
		lockedValueStyle.setBorderRight(BorderStyle.THIN);
		lockedValueStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		lockedValueStyle.setFillForegroundColor(yellow);

		valueStyle = aWorkbook.createCellStyle();
		valueStyle.cloneStyleFrom(lockedValueStyle);
		valueStyle.setAlignment(HorizontalAlignment.CENTER);
		valueStyle.setFillPattern(FillPatternType.NO_FILL);

		percentageValueStyle = aWorkbook.createCellStyle();
		percentageValueStyle.cloneStyleFrom(valueStyle);
		percentageValueStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("0.00%"));

		lockedValueWithSeparatorStyle = aWorkbook.createCellStyle();
		lockedValueWithSeparatorStyle.cloneStyleFrom(lockedValueStyle);
		lockedValueWithSeparatorStyle.setBorderRight(BorderStyle.MEDIUM);

		percentageValueWithSeparatorStyle = aWorkbook.createCellStyle();
		percentageValueWithSeparatorStyle.cloneStyleFrom(lockedValueWithSeparatorStyle);
		percentageValueWithSeparatorStyle.setAlignment(HorizontalAlignment.CENTER);
		percentageValueWithSeparatorStyle.setFillPattern(FillPatternType.NO_FILL);
		percentageValueWithSeparatorStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("0.00%"));
	}

	@Override
	public Workbook fill(BCiCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO) {

		Workbook workbook = getWorkbook();

		String worksheetName = resolveWorksheetName(aCustomerContractConditionTemplateReportDataOTO.getTemplateType().getMandant());
		Sheet sheet = workbook.createSheet(worksheetName);
		int rowIndex = createHeader(sheet, aCustomerContractConditionTemplateReportDataOTO);

		List<String> customerContractTypeNameList = aCustomerContractConditionTemplateReportDataOTO.getCustomerContractTypeNameList();
		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = aCustomerContractConditionTemplateReportDataOTO.getReportItemList();

		int columnIndex = 0;

		for (BCiCustomerContractConditionTemplateReportItemOTO carModelSetConditionTemplateReportItemOTO : reportItemList) {
			Row row = sheet.createRow(rowIndex++);

			columnIndex = 0;

			BCsPoiReportUtils.createValueCell(row, columnIndex++, carModelSetConditionTemplateReportItemOTO.getCarModelCode(), lockedValueStyle);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carModelSetConditionTemplateReportItemOTO.getCarModelName(),
					lockedValueWithSeparatorStyle);

			BCcBonusData bonusData = computeBonusList(carModelSetConditionTemplateReportItemOTO);
			BigDecimal discount = BCsCommonUtils.convertPercentageToNumber(bonusData.discount);
			BigDecimal bonus = BCsCommonUtils.convertPercentageToNumber(bonusData.bonus);
			String actionCode = bonusData.actionCode;
			BigDecimal actionBonus = BCsCommonUtils.convertPercentageToNumber(bonusData.actionBonus);

			for (int i = 0; i < customerContractTypeNameList.size(); i++) {

				BCsPoiReportUtils.createValueCell(row, columnIndex++, discount == null ? StringUtils.EMPTY : discount, percentageValueStyle);
				BCsPoiReportUtils.createValueCell(row, columnIndex++, bonus == null ? StringUtils.EMPTY : bonus, percentageValueStyle);
				BCsPoiReportUtils.createValueCell(row, columnIndex++, actionCode == null ? StringUtils.EMPTY : actionCode, valueStyle);
				BCsPoiReportUtils.createValueCell(
						row,
						columnIndex++,
						actionBonus == null ? StringUtils.EMPTY : actionBonus,
						percentageValueWithSeparatorStyle);
			}
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnIndex);

		return workbook;
	}

	private String resolveWorksheetName(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return "FKP (CITROËN)";
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return "FKP (DS)";
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant");
		}

	}

	private int createHeader(
			Sheet aSheet,
			BCiCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO) {

		BCnCustomerContractConditionTemplateType templateType = aCustomerContractConditionTemplateReportDataOTO.getTemplateType();

		int i = 0;

		Row row = aSheet.createRow(i++);
		int columnNumber = 0;
		BCsPoiReportUtils.createValueCell(row, columnNumber++, templateType.getTemplateCode(), lockedValueStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber, StringUtils.EMPTY, lockedValueWithSeparatorStyle);

		row = aSheet.createRow(i++);
		columnNumber = 0;
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Modellset-ID", lockedValueStyle);
		BCsPoiReportUtils.createValueCell(
				row,
				columnNumber,
				aCustomerContractConditionTemplateReportDataOTO.getCarModelSetCode(),
				lockedValueWithSeparatorStyle);

		row = aSheet.createRow(i++);
		Row subHeaderRow = aSheet.createRow(i++);
		columnNumber = 0;
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Modell-ID", headerStyle, 2, 1);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Modellbezeichnung", headerWithSeparatorStyle, 2, 1);

		List<String> customerContractTypeNameList = aCustomerContractConditionTemplateReportDataOTO.getCustomerContractTypeNameList();

		for (String contractTypeName : customerContractTypeNameList) {
			BCsPoiReportUtils.createValueCell(row, columnNumber, contractTypeName, contractTypeNameStyle, 1, 4);

			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber++, "Nachlass", headerStyle);
			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber++, "FK-Prämie", headerStyle);
			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber++, "Aktionscode", headerStyle);
			BCsPoiReportUtils.createValueCell(subHeaderRow, columnNumber++, "Abschluss - Prämie", headerWithSeparatorStyle);
		}

		return i;
	}

	protected abstract BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO);

	protected static class BCcBonusData {

		public static final BCcBonusData NULL_BONUS_DATA = new BCcBonusData(null, null, null, null);

		private final BigDecimal discount;
		private final BigDecimal bonus;
		private final BigDecimal actionBonus;
		private final String actionCode;

		public BCcBonusData(BigDecimal aDiscount, BigDecimal aBonus, BigDecimal aActionBonus, String aActionCode) {
			discount = aDiscount;
			bonus = aBonus;
			actionBonus = aActionBonus;
			actionCode = aActionCode;
		}

		public BigDecimal getDiscount() {
			return discount;
		}

		public BigDecimal getBonus() {
			return bonus;
		}

		public BigDecimal getActionBonus() {
			return actionBonus;
		}

		public String getActionCode() {
			return actionCode;
		}
	}

}
