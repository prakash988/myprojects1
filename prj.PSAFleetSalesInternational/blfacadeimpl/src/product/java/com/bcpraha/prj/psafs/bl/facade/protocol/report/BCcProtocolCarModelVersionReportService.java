package com.bcpraha.prj.psafs.bl.facade.protocol.report;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelVersionReportService}
 * </p>
 * <p>
 * Description: customer leaser protocol car model version report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/25/2022 2:21 PM
 */
@Service
public class BCcProtocolCarModelVersionReportService
		extends BCcAbstractPsafsPoiReportService<BCiProtocolCarModelVersionReportDataOTO>
		implements BCiProtocolCarModelVersionReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiProtocolCarModelVersionReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet("Tabelle1");

		CellStyle dateCellStyle = aTemplateWorkbook.createCellStyle();
		dateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));

		CellStyle bigDecimalCellStyle = aTemplateWorkbook.createCellStyle();
		bigDecimalCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("#,##0"));

		CellStyle percentCellStyle = aTemplateWorkbook.createCellStyle();
		percentCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("0.00%"));

		CellStyle headerCellStyle = aTemplateWorkbook.createCellStyle();
		headerCellStyle.setBorderRight(BorderStyle.MEDIUM);
		headerCellStyle.setBorderLeft(BorderStyle.MEDIUM);
		headerCellStyle.setBorderTop(BorderStyle.MEDIUM);
		headerCellStyle.setBorderBottom(BorderStyle.MEDIUM);

		headerCellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		headerCellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		headerCellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		headerCellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());

		Font font = aTemplateWorkbook.createFont();
		font.setColor(HSSFColor.HSSFColorPredefined.BLUE_GREY.getIndex());
		font.setItalic(true);
		font.setBold(true);
		headerCellStyle.setFont(font);
		headerCellStyle.setAlignment(HorizontalAlignment.LEFT);
		headerCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		fillHead(sheet, headerCellStyle, aReportData);

		fillDataRows(sheet, dateCellStyle, bigDecimalCellStyle, percentCellStyle, aReportData);

		for (int i = 0; i <= BCsProtocolCarModelVersionReportConsts.IS_MANUAL_CAR_MODEL_OPTION_DISCOUNT_EXIST_COLUMN_INDEX; i++) {
			sheet.setColumnWidth(i, 6000);
		}

		return aTemplateWorkbook;
	}

	private void fillHead(
			Sheet aSheet,
			CellStyle aHeaderCellStyle,
			BCiProtocolCarModelVersionReportDataOTO aReportDataOTO) {

		Row row = aSheet.createRow(0);

		row.setHeight((short) 800);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.PROTOCOL_CODE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.PROTOCOL_CODE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CUSTOMER_CODE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CUSTOMER_CODE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CUSTOMER_LEGAL_NAME_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CUSTOMER_LEGAL_NAME),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_NAME_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_NAME),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_CODE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_CODE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAR_MODEL_CODE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAR_MODEL_CODE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAR_MODEL_NAME_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAR_MODEL_NAME),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.VALID_SINCE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.VALID_SINCE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.VALID_UNTIL_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.VALID_UNTIL),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAP_REFERENCE_EFFECTIVE_DATE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAP_REFERENCE_EFFECTIVE_DATE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAP_IDENT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAP_IDENT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAP_CODE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAP_CODE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.MANDANT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.MANDANT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAP_MODEL_DESCRIPTION_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAP_MODEL_DESCRIPTION),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.DERIVATIVE_DESCRIPTION_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.DERIVATIVE_DESCRIPTION),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.LATEST_CAR_MODEL_YEAR_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.LATEST_CAR_MODEL_YEAR),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_SINCE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_SINCE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_UNTIL_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_UNTIL),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.DISCOUNT_AMOUNT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.DISCOUNT_AMOUNT, aReportDataOTO.getCurrencySymbol()),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.DISCOUNT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.DISCOUNT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.SUPPLY_TYPE_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.SUPPLY_TYPE),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT_AMOUNT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT_AMOUNT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.CAR_MODEL_OPTION_DISCOUNT_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.CAR_MODEL_OPTION_DISCOUNT),
				aHeaderCellStyle);

		createValueCell(
				row,
				BCsProtocolCarModelVersionReportConsts.IS_MANUAL_CAR_MODEL_OPTION_DISCOUNT_EXIST_COLUMN_INDEX,
				BCsLocalizator.getText(BCsProtocolCarModelVersionReportConsts.IS_MANUAL_CAR_MODEL_OPTION_DISCOUNT_EXIST),
				aHeaderCellStyle);
	}

	private void fillDataRows(
			Sheet aSheet,
			CellStyle aDateCellStyle,
			CellStyle aBigDecimalCellStyle,
			CellStyle aPercentCellStyle,
			BCiProtocolCarModelVersionReportDataOTO aReportData) {

		int i = 1;
		for (BCiProtocolCarModelVersionReportItemOTO protocolCarModelVersionReportItemOTO : aReportData.getProtocolCarModelVersionList()) {
			Row row = aSheet.createRow(i);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CUSTOMER_CODE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCustomerCode(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CUSTOMER_LEGAL_NAME_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCustomerLegalName(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.PROTOCOL_CODE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getProtocolCode(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.MANDANT_COLUMN_INDEX,
					BCsLocalizator.getText(protocolCarModelVersionReportItemOTO.getMandant().getLocalizationKey()),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_SINCE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getProtocolValidSince(),
					aDateCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.PROTOCOL_VALID_UNTIL_COLUMN_INDEX,
					BCsPoiReportUtils.normalizeValidUntil(protocolCarModelVersionReportItemOTO.getProtocolValidUntil()),
					aDateCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.SUPPLY_TYPE_COLUMN_INDEX,
					resolveSupplyType(protocolCarModelVersionReportItemOTO.getProtocolLevel(), protocolCarModelVersionReportItemOTO.getSalesType()),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAR_MODEL_CODE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCarModelCode(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAR_MODEL_NAME_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCarModelName(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.VALID_SINCE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getValidSince(),
					aDateCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.VALID_UNTIL_COLUMN_INDEX,
					BCsPoiReportUtils.normalizeValidUntil(protocolCarModelVersionReportItemOTO.getValidUntil()),
					aDateCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.DISCOUNT_AMOUNT_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getDiscountAmount(),
					aBigDecimalCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.DISCOUNT_COLUMN_INDEX,
					BCsCommonUtils.convertPercentageToNumber(protocolCarModelVersionReportItemOTO.getDiscount()),
					aPercentCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_NAME_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCarModelVersionName(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAR_MODEL_VERSION_CODE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCarModelVersionCode(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT_COLUMN_INDEX,
					BCsCommonUtils.convertPercentageToNumber(protocolCarModelVersionReportItemOTO.getMetallicPaintDiscount()),
					aPercentCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.METALLIC_PAINT_DISCOUNT_AMOUNT_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getMetallicPaintDiscountAmount(),
					aBigDecimalCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAR_MODEL_OPTION_DISCOUNT_COLUMN_INDEX,
					BCsCommonUtils.convertPercentageToNumber(protocolCarModelVersionReportItemOTO.getCarModelOptionDiscount()),
					aPercentCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.IS_MANUAL_CAR_MODEL_OPTION_DISCOUNT_EXIST_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getManualCarModelOptionDiscountExist() ? "Y" : "N",
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAP_IDENT_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCapIdent(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAP_CODE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCapCode(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAP_REFERENCE_EFFECTIVE_DATE_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCapReferenceEffectiveDate(),
					aDateCellStyle);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.CAP_MODEL_DESCRIPTION_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getCapModelDescription(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.DERIVATIVE_DESCRIPTION_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getDerivativeDescription(),
					null);

			createValueCell(
					row,
					BCsProtocolCarModelVersionReportConsts.LATEST_CAR_MODEL_YEAR_COLUMN_INDEX,
					protocolCarModelVersionReportItemOTO.getLatestCarModelYear(),
					null);
			i++;
		}
	}

	private String resolveSupplyType(BCnProtocolLevel aProtocolLevel, BCnProtocolSalesType aSalesType) {
		if (BCnProtocolLevel.LOCAL.equals(aProtocolLevel)) {
			if (BCnProtocolSalesType.INDIRECT.equals(aSalesType)) {
				return "Indirect supply (via retailer)";
			}
		}
		else if (BCnProtocolLevel.NATIONAL.equals(aProtocolLevel)) {
			if (BCnProtocolSalesType.INDIRECT.equals(aSalesType)) {
				return "Indirect supply (via retailer)";
			}
			if (BCnProtocolSalesType.DIRECT.equals(aSalesType)) {
				return "Direct supply (manufacturer invoice)";
			}
			if (BCnProtocolSalesType.CENTRALIZED.equals(aSalesType)) {
				return "•Indirect supply (via retailer)";
			}
		}
		return null;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolCarModelVersionReportDataOTO> aDataCommand) {

		BCiProtocolCarModelVersionReportDataOTO data = aDataCommand.getData();
		return data.getCustomerCode() + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"dd_MM_yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
	}
}
