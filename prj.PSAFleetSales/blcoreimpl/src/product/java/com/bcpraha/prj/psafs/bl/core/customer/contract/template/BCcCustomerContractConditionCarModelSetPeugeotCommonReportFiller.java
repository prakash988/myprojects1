package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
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
 * Title: {@link BCcCustomerContractConditionCarModelSetPeugeotCommonReportFiller}
 * </p>
 * <p>
 * Description: Car model set condition common filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 4:35 PM
 */
public abstract class BCcCustomerContractConditionCarModelSetPeugeotCommonReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiCustomerContractConditionTemplateReportDataOTO, XSSFWorkbook>
		implements BCiCustomerContractConditionCarModelSetTemplateReportFiller {

	private final XSSFCellStyle headerStyle;
	private final XSSFCellStyle valueStyle;
	private final XSSFCellStyle lockedStyle;

	/**
	 * @param aWorkbook work book
	 */
	protected BCcCustomerContractConditionCarModelSetPeugeotCommonReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

		XSSFColor darkBlue = new XSSFColor(new Color(22, 54, 92));
		XSSFColor yellow = new XSSFColor(new Color(253, 253, 1));

		org.apache.poi.ss.usermodel.Font font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());
		headerStyle = aWorkbook.createCellStyle();
		headerStyle.setFont(font);
		headerStyle.setBorderTop(BorderStyle.MEDIUM);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setFillForegroundColor(darkBlue);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		valueStyle = aWorkbook.createCellStyle();
		valueStyle.setBorderBottom(BorderStyle.THIN);
		valueStyle.setBorderRight(BorderStyle.THIN);
		valueStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("0.00"));

		lockedStyle = aWorkbook.createCellStyle();
		lockedStyle.setBorderBottom(BorderStyle.THIN);
		lockedStyle.setBorderRight(BorderStyle.THIN);
		lockedStyle.setFillForegroundColor(yellow);
		lockedStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	}

	protected Workbook fillWorkbook(
			BCiCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO,
			List<BigDecimal> aDiscountList) {

		Workbook workbook = getWorkbook();

		List<String> customerContractTypeNameList = aCustomerContractConditionTemplateReportDataOTO.getCustomerContractTypeNameList();
		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = aCustomerContractConditionTemplateReportDataOTO.getReportItemList();

		int expectedSizeOfBonusList = aDiscountList.size();
		for (String contractTypeName : customerContractTypeNameList) {
			Sheet sheet = workbook.createSheet(contractTypeName);

			int rowIndex = createHeader(
					sheet,
					aCustomerContractConditionTemplateReportDataOTO.getTemplateType(),
					aCustomerContractConditionTemplateReportDataOTO.getCarModelSetCode(),
					contractTypeName,
					aDiscountList);

			for (BCiCustomerContractConditionTemplateReportItemOTO carModelSetConditionTemplateReportItemOTO : reportItemList) {
				Row row = sheet.createRow(rowIndex++);
				int columnIndex = 0;

				BCsPoiReportUtils.createValueCell(row, columnIndex++, carModelSetConditionTemplateReportItemOTO.getCarModelCode(), lockedStyle);
				BCsPoiReportUtils.createValueCell(
						row,
						columnIndex++,
						carModelSetConditionTemplateReportItemOTO.getCarModelName(), lockedStyle);

				BCcBonusData bonusData = computeBonusList(carModelSetConditionTemplateReportItemOTO);

				List<BigDecimal> bonusList = bonusData.getBonusList();
				if (bonusList.size() != expectedSizeOfBonusList) {
					throw new IllegalStateException("Bonus list size must be same as discount list size!");
				}

				for (BigDecimal bonus : bonusList) {
					bonus = BCsCommonUtils.convertPercentageToNumber(bonus);
					BCsPoiReportUtils.createValueCell(row, columnIndex++, bonus == null ? StringUtils.EMPTY : bonus, valueStyle);
				}
				BigDecimal defaultDiscount = BCsCommonUtils.convertPercentageToNumber(bonusData.defaultDiscount);
				BCsPoiReportUtils.createValueCell(row, columnIndex, defaultDiscount == null ? StringUtils.EMPTY : defaultDiscount, valueStyle);
			}
			BCsPoiReportUtils.autoSizeAllColumns(sheet, 2);
		}

		return workbook;
	}

	private int createHeader(
			Sheet aSheet,
			BCnCustomerContractConditionTemplateType aTemplateType,
			String aCarModelSetCode,
			String aCustomerContractTypeName,
			List<BigDecimal> aDiscountList) {

		int rowIndex = 0;

		Row row = aSheet.createRow(rowIndex++);
		BCsPoiReportUtils.createValueCell(row, 0, aTemplateType.getTemplateCode(), lockedStyle);
		BCsPoiReportUtils.createValueCell(row, 1, aCustomerContractTypeName, lockedStyle);

		row = aSheet.createRow(rowIndex++);
		BCsPoiReportUtils.createValueCell(row, 0, "Modellset-ID", headerStyle);
		BCsPoiReportUtils.createValueCell(
				row,
				1,
				aCarModelSetCode,
				lockedStyle);

		row = aSheet.createRow(rowIndex++);
		int columnIndex = 0;

		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Modell-ID", headerStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Modellbezeichnung", headerStyle);

		for (BigDecimal discountValue : aDiscountList) {

			Cell cell = BCsPoiReportUtils.createValueCell(row, columnIndex++, discountValue, headerStyle);
			cell.getSheet().setColumnWidth(cell.getColumnIndex(), 2550);

		}

		Cell cell = BCsPoiReportUtils.createValueCell(row, columnIndex, "D", headerStyle);
		cell.getSheet().setColumnWidth(cell.getColumnIndex(), 2550);

		return rowIndex;
	}

	protected abstract BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO);

	protected static class BCcBonusData {

		private final List<BigDecimal> bonusList;
		private final BigDecimal defaultDiscount;

		public BCcBonusData(List<BigDecimal> aBonusList, BigDecimal aDefaultDiscount) {
			bonusList = aBonusList;
			defaultDiscount = aDefaultDiscount;
		}

		public BCcBonusData(int aExpectedAmountOfValues) {
			bonusList = new ArrayList<>();
			for (int i = 0; i < aExpectedAmountOfValues; i++) {
				bonusList.add(null);
			}
			defaultDiscount = null;
		}

		public List<BigDecimal> getBonusList() {
			return bonusList;
		}

		public BigDecimal getDefaultDiscount() {
			return defaultDiscount;
		}
	}

}
