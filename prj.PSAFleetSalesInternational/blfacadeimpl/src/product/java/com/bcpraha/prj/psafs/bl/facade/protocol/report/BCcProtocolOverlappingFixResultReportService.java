package com.bcpraha.prj.psafs.bl.facade.protocol.report;

import java.util.Date;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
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
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportOTO;

/**
 * <p>
 * Title: {@link BCcProtocolOverlappingFixResultReportService}
 * </p>
 * <p>
 * Description: Protocol Overlapping Fix Result Report Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.04.2022 9:14
 */
@Service
public class BCcProtocolOverlappingFixResultReportService extends BCcAbstractPsafsPoiReportService<BCiProtocolOverlappingFixReportOTO>
		implements BCiProtocolOverlappingFixResultReportService {

	private static final int CUSTOMER_CODE_COLUMN_INDEX = 0;
	private static final int CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX = 1;
	private static final int CUSTOMER_LEGAL_NAME_COLUMN_INDEX = 2;
	private static final int PROTOCOL_CODE_COLUMN_INDEX = 3;
	private static final int PROMO_CODES_COLUMN_INDEX = 4;
	private static final int ORIGINAL_STATE_COLUMN_INDEX = 5;
	private static final int NEW_STATE_COLUMN_INDEX = 6;
	private static final int ORIGINAL_VALID_SINCE_COLUMN_INDEX = 7;
	private static final int NEW_VALID_SINCE_COLUMN_INDEX = 8;
	private static final int ORIGINAL_VALID_UNTIL_COLUMN_INDEX = 9;
	private static final int NEW_VALID_UNTIL_COLUMN_INDEX = 10;

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiProtocolOverlappingFixReportOTO aProtocolOverlappingFixResultOTO) {

		CellStyle headerCellStyle = aWorkbook.createCellStyle();
		headerCellStyle.setBorderBottom(BorderStyle.MEDIUM);

		Sheet sheet = aWorkbook.createSheet();

		int rowNum = 0;
		Row row = sheet.createRow(rowNum++);
		BCsPoiUtils.createValueCell(row, CUSTOMER_CODE_COLUMN_INDEX, "Fleet-ID", headerCellStyle);
		BCsPoiUtils.createValueCell(row, CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX, "National ID", headerCellStyle);
		BCsPoiUtils.createValueCell(row, CUSTOMER_LEGAL_NAME_COLUMN_INDEX, "Customer Name", headerCellStyle);
		BCsPoiUtils.createValueCell(row, PROTOCOL_CODE_COLUMN_INDEX, "Protocol ID", headerCellStyle);
		BCsPoiUtils.createValueCell(row, PROMO_CODES_COLUMN_INDEX, "Promo Code", headerCellStyle);
		BCsPoiUtils.createValueCell(row, ORIGINAL_STATE_COLUMN_INDEX, "Original State", headerCellStyle);
		BCsPoiUtils.createValueCell(row, NEW_STATE_COLUMN_INDEX, "New State", headerCellStyle);
		BCsPoiUtils.createValueCell(row, ORIGINAL_VALID_SINCE_COLUMN_INDEX, "Original Valid Since", headerCellStyle);
		BCsPoiUtils.createValueCell(row, NEW_VALID_SINCE_COLUMN_INDEX, "New Valid Since", headerCellStyle);
		BCsPoiUtils.createValueCell(row, ORIGINAL_VALID_UNTIL_COLUMN_INDEX, "Original Valid Until", headerCellStyle);
		BCsPoiUtils.createValueCell(row, NEW_VALID_UNTIL_COLUMN_INDEX, "New Valid Until", headerCellStyle);

		CellStyle dateCellStyle = aWorkbook.createCellStyle();
		dateCellStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));

		for (BCiProtocolOverlappingFixReportItemOTO protocolOverlappingFixResultItemOTO : aProtocolOverlappingFixResultOTO.getResultList()) {

			row = sheet.createRow(rowNum++);
			BCsPoiUtils.createValueCell(row, CUSTOMER_CODE_COLUMN_INDEX, protocolOverlappingFixResultItemOTO.getCustomerCode(), null);
			BCsPoiUtils.createValueCell(
					row,
					CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX,
					protocolOverlappingFixResultItemOTO.getCustomerNationalIdent(),
					null);
			BCsPoiUtils.createValueCell(
					row,
					CUSTOMER_LEGAL_NAME_COLUMN_INDEX,
					protocolOverlappingFixResultItemOTO.getCustomerLegalName(),
					null);
			BCsPoiUtils.createValueCell(row, PROTOCOL_CODE_COLUMN_INDEX, protocolOverlappingFixResultItemOTO.getProtocolCode(), null);
			BCsPoiUtils.createValueCell(row, PROMO_CODES_COLUMN_INDEX, protocolOverlappingFixResultItemOTO.getPromoCodes(), null);
			BCsPoiUtils.createValueCell(
					row,
					ORIGINAL_STATE_COLUMN_INDEX,
					BCsLocalizator.getText(protocolOverlappingFixResultItemOTO.getOriginalProtocolState().getLocalizationKey()),
					null);
			BCsPoiUtils.createValueCell(
					row,
					NEW_STATE_COLUMN_INDEX,
					BCsLocalizator.getText(protocolOverlappingFixResultItemOTO.getProtocolState().getLocalizationKey()),
					null);
			BCsPoiUtils.createValueCell(
					row,
					ORIGINAL_VALID_SINCE_COLUMN_INDEX,
					normalizeDate(protocolOverlappingFixResultItemOTO.getOriginalValidSince()),
					dateCellStyle);
			BCsPoiUtils.createValueCell(
					row,
					NEW_VALID_SINCE_COLUMN_INDEX,
					normalizeDate(protocolOverlappingFixResultItemOTO.getValidSince()),
					dateCellStyle);
			BCsPoiUtils.createValueCell(
					row,
					ORIGINAL_VALID_UNTIL_COLUMN_INDEX,
					normalizeDate(protocolOverlappingFixResultItemOTO.getOriginalValidUntil()),
					dateCellStyle);
			BCsPoiUtils.createValueCell(
					row,
					NEW_VALID_UNTIL_COLUMN_INDEX,
					normalizeDate(protocolOverlappingFixResultItemOTO.getValidUntil()),
					dateCellStyle);

		}
		BCsPoiUtils.autoSizeAllColumns(sheet, NEW_VALID_UNTIL_COLUMN_INDEX + 1);
		return aWorkbook;
	}

	private Date normalizeDate(Date aDate) {
		if (aDate == null) {
			return null;
		}
		return BCsDateTimeUtils.resolveStartOfDay(aDate, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolOverlappingFixReportOTO> aDataCommand) {

		BCiProtocolOverlappingFixReportOTO data = aDataCommand.getData();
		return BCsCommonUtils.concatenateValues(
				"_",
				"Fixed",
				"Protocols",
				BCsLocalizator.getText(data.getMandant().getLocalizationKey()),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale())
		);
	}
}
