package com.bcpraha.prj.psafs.bl.facade.admin.report;

import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportItemOTO;

/**
 * <p>
 * Title: {@link BCcAffectedLcdvCodesReportService}
 * </p>
 * <p>
 * Description: Affected lcdv codes report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 14:21
 */
@Service
public class BCcAffectedLcdvCodesReportService extends BCcAbstractPsafsPoiReportService<BCiAffectedLcdvCodesReportDataOTO>
		implements BCiAffectedLcdvCodesReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook, BCiAffectedLcdvCodesReportDataOTO aReportData) {

		Font headerFont = aWorkbook.createFont();
		headerFont.setBold(true);

		CellStyle headerStyle = aWorkbook.createCellStyle();
		headerStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setFont(headerFont);

		Sheet sheet = aWorkbook.createSheet();

		createHeader(sheet, headerStyle);

		int rowIndex = 1;
		int columnIndex = 15;

		List<BCiAffectedLcdvCodesReportItemOTO> reportItemList = aReportData.getReportItemList();
		for (BCiAffectedLcdvCodesReportItemOTO afffectedLcdvCodesReportItemOTO : reportItemList) {
			columnIndex = 0;
			Row row = sheet.createRow(rowIndex++);

			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarModelVersionName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getState(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getLcdvCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarLineCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarBodyCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarDesignCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarEngineCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarGearBoxCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarCountryCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarCustomerSegmentCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarModelYearCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarModelYearVersionCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarUtilizationCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarFuelCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, afffectedLcdvCodesReportItemOTO.getCarTaxCode(), null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnIndex);

		return aWorkbook;
	}

	private void createHeader(Sheet aSheet, CellStyle aHeaderStyle) {

		Row row = aSheet.createRow(0);

		int columnIndex = 0;

		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Modellbezeichnung", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Status", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "LCDV Code", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Auswahl Modellfamilie", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Karrosserieform", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Ausstattungs-Niveau", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Motor", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Getriebe", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Base de Conception", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Clienteles de Conception", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Modeljahr", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Model variante", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Kategorie", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex++, "Energie", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnIndex, "Tax", aHeaderStyle);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiAffectedLcdvCodesReportDataOTO> aDataCommand) {

		BCiAffectedLcdvCodesReportDataOTO affectedLcdvCodesReportDataOTO = aDataCommand.getData();

		return "LCDV_Codes"
				+ BCsCommonUtils.concatenateValues(
				" - ",
				affectedLcdvCodesReportDataOTO.getCarModelCode(),
				affectedLcdvCodesReportDataOTO.getCarModelName())
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

	}
}
