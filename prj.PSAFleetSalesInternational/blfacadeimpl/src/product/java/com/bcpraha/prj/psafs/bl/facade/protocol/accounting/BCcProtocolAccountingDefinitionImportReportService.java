package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;

import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.apache.poi.xssf.usermodel.XSSFTableStyleInfo;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionImportReportService}
 * </p>
 * <p>
 * Description: Protocol accounting definition import report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 22:35
 */
@Service
public class BCcProtocolAccountingDefinitionImportReportService extends
		BCcAbstractPsafsPoiReportService<BCiProtocolAccountingDefinitionImportReportDataOTO>
		implements BCiProtocolAccountingDefinitionImportReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiProtocolAccountingDefinitionImportReportDataOTO aReportData) {

		XSSFSheet sheet = (XSSFSheet) aTemplateWorkbook.createSheet();
		sheet.protectSheet(
				"damkmfrweot¨,gfůd.ůščščmad.mšklčmlů+š52362š23+ě21č51šř12adsa125ě3čeě+");

		CellStyle lockedDateCellStyle = aTemplateWorkbook.createCellStyle();
		lockedDateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));
		lockedDateCellStyle.setLocked(true);

		CellStyle dateCellStyle = aTemplateWorkbook.createCellStyle();
		dateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));
		dateCellStyle.setLocked(false);

		CellStyle wrapTextCellStyle = aTemplateWorkbook.createCellStyle();
		wrapTextCellStyle.setWrapText(true);
		wrapTextCellStyle.setLocked(false);

		CellStyle lockedBoldCellStyle = aTemplateWorkbook.createCellStyle();
		Font font = aTemplateWorkbook.createFont();
		font.setBold(true);
		lockedBoldCellStyle.setFont(font);
		lockedBoldCellStyle.setLocked(true);

		CellStyle unlockedCellStyle = aTemplateWorkbook.createCellStyle();
		unlockedCellStyle.setLocked(false);

		List<BCiProtocolAccountingDefinitionImportReportItemOTO> reportItemList = aReportData.getReportItemList();
		AreaReference areaReference = aTemplateWorkbook.getCreationHelper().createAreaReference(
				new CellReference(BCsProtocolAccountingDefinitionImportConsts.HEAD_ROW_INDEX, 0),
				new CellReference(
						BCsProtocolAccountingDefinitionImportConsts.HEAD_ROW_INDEX + (reportItemList.isEmpty() ? 1 : reportItemList.size()),
						BCsProtocolAccountingDefinitionImportConsts.TEMPLATE_LAST_COLUMN_INDEX));
		XSSFTable table = sheet.createTable(areaReference);

		table.getCTTable().addNewAutoFilter().setRef(areaReference.formatAsString());

		table.getCTTable().addNewTableStyleInfo();
		table.getCTTable().getTableStyleInfo().setName("TableStyleMedium2");
		XSSFTableStyleInfo style = (XSSFTableStyleInfo) table.getStyle();
		style.setShowRowStripes(true);

		for (int i = BCsProtocolAccountingDefinitionImportConsts.FIRST_HIDDEN_COLUMN_INDEX;
				 i <= BCsProtocolAccountingDefinitionImportConsts.LAST_HIDDEN_COLUMN_INDEX; i++) {
			sheet.setColumnHidden(i, true);
		}

		fillReportInformation(sheet, aReportData, lockedDateCellStyle, lockedBoldCellStyle);
		fillReportDataHeader(sheet, wrapTextCellStyle);
		fillDataRows(sheet, unlockedCellStyle, dateCellStyle, reportItemList);

		return aTemplateWorkbook;
	}

	private void fillReportInformation(
			Sheet aSheet,
			BCiProtocolAccountingDefinitionImportReportDataOTO aReportData,
			CellStyle aDateCellStyle,
			CellStyle aBoldCellStyle) {

		createValueCell(
				aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.REPORT_TITLE_ROW_INDEX),
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_LABEL_COLUMN_INDEX,
				"List Promo code-SSC-Code OPE-EOTP",
				aBoldCellStyle);

		Row marketRow = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.MARKET_NAME_ROW_INDEX);
		createValueCell(
				marketRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_LABEL_COLUMN_INDEX,
				"Market:",
				aBoldCellStyle);
		createValueCell(
				marketRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_VALUE_COLUMN_INDEX,
				aReportData.getMarketName(),
				null);
		createValueCell(
				marketRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX,
				aReportData.getMarketId(),
				null);

		Row importDateRow = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.IMPORT_DATE_ROW_INDEX);
		createValueCell(
				importDateRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_LABEL_COLUMN_INDEX,
				"Date:",
				null);
		createValueCell(
				importDateRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_VALUE_COLUMN_INDEX,
				aReportData.getCurrentDate(),
				aDateCellStyle);

		Row userIDentRow = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.USER_IDENT_ROW_INDEX);
		createValueCell(
				userIDentRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_LABEL_COLUMN_INDEX,
				"User-ID:",
				aBoldCellStyle);
		createValueCell(
				userIDentRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_VALUE_COLUMN_INDEX,
				aReportData.getUserIdent(),
				null);
		createValueCell(
				userIDentRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX,
				aReportData.getUserId(),
				null);

		Row userNameRow = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.USER_NAME_ROW_INDEX);
		createValueCell(
				userNameRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_LABEL_COLUMN_INDEX,
				"User Name:",
				aBoldCellStyle);
		createValueCell(
				userNameRow,
				BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_VALUE_COLUMN_INDEX,
				aReportData.getUserName(),
				null);
	}

	private void fillReportDataHeader(Sheet aSheet, CellStyle aHeaderStyle) {
		Row row = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.HEAD_ROW_INDEX);
		for (int j = 0; j <= BCsProtocolAccountingDefinitionImportConsts.TEMPLATE_LAST_COLUMN_INDEX; j++) {
			aSheet.setColumnWidth(j, BCsProtocolAccountingDefinitionImportConsts.COLUMN_WIDTH_LIST.get(j));
			createValueCell(
					row,
					j,
					BCsProtocolAccountingDefinitionImportConsts.HEAD_NAME_LIST.get(j),
					aHeaderStyle);
		}
	}

	private void fillDataRows(
			Sheet aSheet,
			CellStyle aUnlockedStyle,
			CellStyle aUnlockedDateCellStyle,
			List<BCiProtocolAccountingDefinitionImportReportItemOTO> aReportItemList) {

		int i = 0;
		for (BCiProtocolAccountingDefinitionImportReportItemOTO protocolAccountingDefinitionImportReportItemTO : aReportItemList) {
			Row row = aSheet.createRow(BCsProtocolAccountingDefinitionImportConsts.HEAD_ROW_INDEX + ++i);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.MANDANT_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getMandant(),
					null);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.PROMO_CODE_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getPromoCode(),
					null);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.SUB_SUB_CHANNEL_NAME_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getSubSubChannelName(),
					null);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.OPE_CODE_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getOpeCode(),
					aUnlockedStyle);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.EOTP_CODE_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getEotpCode(),
					aUnlockedStyle);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.VALID_SINCE_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getValidSince(),
					aUnlockedDateCellStyle);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.VALID_UNTIL_COLUMN_INDEX,
					BCsPoiReportUtils.normalizeValidUntil(protocolAccountingDefinitionImportReportItemTO.getValidUntil()),
					aUnlockedDateCellStyle);

			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.PROMO_CODE_ID_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getPromoCodeId(),
					null);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.SUB_SUB_CHANNEL_ID_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getSubSubChannelId(),
					null);
			createValueCell(
					row,
					BCsProtocolAccountingDefinitionImportConsts.PROTOCOL_ACCOUNTING_DEFINITION_ID_COLUMN_INDEX,
					protocolAccountingDefinitionImportReportItemTO.getProtocolAccountingDefinitionId(),
					null);
		}

	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolAccountingDefinitionImportReportDataOTO> aDataCommand) {
		BCiProtocolAccountingDefinitionImportReportDataOTO data = aDataCommand.getData();
		return BCsCommonUtils.concatenateValues(
				"_",
				"Excel-File_For_Promo_code-SSC-Code_OPE-EOTP",
				data.getMarketName(),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
	}
}
