package com.bcpraha.prj.psafs.bl.facade.admin.report;

import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportItemOTO;

/**
 * <p>
 * Title: {@link BCcAffectedCarModelVersionCodesReportService}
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
public class BCcAffectedCarModelVersionCodesReportService
		extends BCcAbstractPsafsPoiReportService<BCiAffectedCarModelVersionCodesReportDataOTO>
		implements BCiAffectedCarModelVersionCodesReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook, BCiAffectedCarModelVersionCodesReportDataOTO aReportData) {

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

		List<BCiAffectedCarModelVersionCodesReportItemOTO> reportItemList = aReportData.getReportItemList();
		for (BCiAffectedCarModelVersionCodesReportItemOTO affectedcarModelVersionCodesReportItemOTO : reportItemList) {
			columnIndex = 0;
			Row row = sheet.createRow(rowIndex++);

			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarModelVersionName(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getState(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarModelVersionCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarLineCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarBodyCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarDesignCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarEngineCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarGearBoxCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarCountryCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarCustomerSegmentCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarModelYearCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarModelYearVersionCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarUtilizationCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarFuelCode(), null);
			BCsPoiUtils.createValueCell(row, columnIndex++, affectedcarModelVersionCodesReportItemOTO.getCarTaxCode(), null);
		}

		BCsPoiUtils.autoSizeAllColumns(sheet, columnIndex);

		return aWorkbook;
	}

	private void createHeader(Sheet aSheet, CellStyle aHeaderStyle) {

		Row row = aSheet.createRow(0);

		int columnIndex = 0;

		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARMODELVERSIONNAME),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_STATE),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_LCDVCODE),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARLINE),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARBODY),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_TRIMLEVEL),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_ENGINE),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_GEARBOX),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARDESIGNGROUP),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CUSTOMERSEGMENT),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARMODELYEAR),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARMODELYEARVERSION),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_CARUTILIZAITON),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex++,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_ENERGY),
				aHeaderStyle);
		BCsPoiUtils.createValueCell(
				row,
				columnIndex,
				BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_AFFECTEDLCDVCODESREPORT_TAX),
				aHeaderStyle);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiAffectedCarModelVersionCodesReportDataOTO> aDataCommand) {

		BCiAffectedCarModelVersionCodesReportDataOTO affectedcarModelVersionCodesReportDataOTO = aDataCommand.getData();

		return BCsCommonUtils.concatenateValues(
				"_",
				"LCDV_Codes",
				affectedcarModelVersionCodesReportDataOTO.getCarModelCode(),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale())
		);
	}
}