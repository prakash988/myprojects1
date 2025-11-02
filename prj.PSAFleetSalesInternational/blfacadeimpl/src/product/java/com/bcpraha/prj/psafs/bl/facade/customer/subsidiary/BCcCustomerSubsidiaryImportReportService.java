package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.apache.poi.xssf.usermodel.XSSFTableStyleInfo;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportErrorTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCnCustomerSubsidiaryImportErrorType;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryImportReportService}
 * </p>
 * <p>
 * Description: Customer subsidiary import report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 12:21
 */
@Service
public class BCcCustomerSubsidiaryImportReportService extends BCcAbstractPsafsPoiReportService<BCiCustomerSubsidiaryImportReportDataOTO>
		implements BCiCustomerSubsidiaryImportReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiCustomerSubsidiaryImportReportDataOTO aReportData) {

		XSSFSheet sheet = (XSSFSheet) aTemplateWorkbook.createSheet("Tabelle1");

		CellStyle dateCellStyle = aTemplateWorkbook.createCellStyle();
		dateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));

		CellStyle dateRedBackgroundCellStyle = aTemplateWorkbook.createCellStyle();
		dateRedBackgroundCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));
		dateRedBackgroundCellStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
		dateRedBackgroundCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle redBackgroundCellStyle = aTemplateWorkbook.createCellStyle();
		redBackgroundCellStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
		redBackgroundCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle wrapTextCellStyle = aTemplateWorkbook.createCellStyle();
		wrapTextCellStyle.setWrapText(true);

		CellStyle boldCellStyle = aTemplateWorkbook.createCellStyle();
		Font font = aTemplateWorkbook.createFont();
		font.setBold(true);
		boldCellStyle.setFont(font);

		fillParentCustomerInformation(sheet, aReportData, dateCellStyle, boldCellStyle);

		List<BCiCustomerSubsidiaryImportItemTO> customerSubsidiaryList = aReportData.getCustomerSubsidiaryList();
		customerSubsidiaryList = customerSubsidiaryList == null ? Collections.emptyList() : customerSubsidiaryList;

		int lastColumnIndex = aReportData.isErrorDataSupported()
				? BCsCustomerSubsidiaryConsts.ERROR_LAST_COLUMN_INDEX
				: BCsCustomerSubsidiaryConsts.TEMPLATE_LAST_COLUMN_INDEX;

		AreaReference areaReference = aTemplateWorkbook.getCreationHelper().createAreaReference(
				new CellReference(BCsCustomerSubsidiaryConsts.HEAD_ROW_INDEX, 0),
				new CellReference(
						BCsCustomerSubsidiaryConsts.HEAD_ROW_INDEX + (customerSubsidiaryList.isEmpty() ? 1 : customerSubsidiaryList.size()),
						lastColumnIndex));

		XSSFTable table = sheet.createTable(areaReference);

		table.getCTTable().addNewAutoFilter().setRef(areaReference.formatAsString());

		table.getCTTable().addNewTableStyleInfo();
		table.getCTTable().getTableStyleInfo().setName("TableStyleMedium2");
		XSSFTableStyleInfo style = (XSSFTableStyleInfo) table.getStyle();
		style.setShowRowStripes(true);

		Row row = sheet.createRow(BCsCustomerSubsidiaryConsts.HEAD_ROW_INDEX);
		for (int j = 0; j <= lastColumnIndex; j++) {

			sheet.setColumnWidth(j, BCsCustomerSubsidiaryConsts.COLUMN_WIDTH_LIST.get(j));

			createValueCell(
					row,
					j,
					BCsCustomerSubsidiaryConsts.HEAD_NAME_LIST.get(j),
					wrapTextCellStyle);

			fillDataRows(sheet, dateCellStyle, dateRedBackgroundCellStyle, redBackgroundCellStyle, customerSubsidiaryList);
		}

		return aTemplateWorkbook;
	}

	private void fillParentCustomerInformation(
			Sheet aSheet,
			BCiCustomerSubsidiaryImportReportDataOTO aReportData,
			CellStyle aDateCellStyle,
			CellStyle aBoldCellStyle) {

		createValueCell(
				aSheet.createRow(BCsCustomerSubsidiaryConsts.HEAD_PARENT_CUSTOMER_NOTE_ROW_INDEX),
				BCsCustomerSubsidiaryConsts.HEAD_PARENT_CUSTOMER_NOTE_COLUMN_INDEX,
				"Import subsidiaries for Parent " + aReportData.getCustomerLegalName(),
				aBoldCellStyle);

		createValueCell(
				aSheet.createRow(BCsCustomerSubsidiaryConsts.PARENT_HEAD_ROW_INDEX),
				BCsCustomerSubsidiaryConsts.PARENT_HEAD_COLUMN_INDEX,
				"Parent Client:",
				aBoldCellStyle);

		Row customerCodeRow = aSheet.createRow(BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_CODE_ROW_INDEX);
		createValueCell(
				customerCodeRow,
				BCsCustomerSubsidiaryConsts.PARENT_HEAD_COLUMN_INDEX,
				"Fleet Sales ID:",
				null);
		createValueCell(
				customerCodeRow,
				BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NOTES_COLUMN_INDEX,
				aReportData.getCustomerCode(),
				null);

		Row customerNationalIdentRow = aSheet.createRow(BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NATIONAL_IDENT_ROW_INDEX);
		createValueCell(
				customerNationalIdentRow,
				BCsCustomerSubsidiaryConsts.PARENT_HEAD_COLUMN_INDEX,
				"National ID:",
				null);
		createValueCell(
				customerNationalIdentRow,
				BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NOTES_COLUMN_INDEX,
				aReportData.getCustomerNationalIdent(),
				null);

		Row customerLegalNameRow = aSheet.createRow(BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_LEGAL_NAME_ROW_INDEX);
		createValueCell(
				customerLegalNameRow,
				BCsCustomerSubsidiaryConsts.PARENT_HEAD_COLUMN_INDEX,
				"Name of Parent client:",
				null);
		createValueCell(
				customerLegalNameRow,
				BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NOTES_COLUMN_INDEX,
				aReportData.getCustomerLegalName(),
				null);

		Row importDateRow = aSheet.createRow(BCsCustomerSubsidiaryConsts.IMPORT_DATE_ROW_INDEX);
		createValueCell(
				importDateRow,
				BCsCustomerSubsidiaryConsts.PARENT_HEAD_COLUMN_INDEX,
				"Date:",
				null);
		createValueCell(
				importDateRow,
				BCsCustomerSubsidiaryConsts.PARENT_CUSTOMER_NOTES_COLUMN_INDEX,
				aReportData.getImportDate(),
				aDateCellStyle);
	}

	private void fillDataRows(
			Sheet aSheet,
			CellStyle aDateCellStyle,
			CellStyle aDateRedBackgroundCellStyle,
			CellStyle aRedBackgroundCellStyle,
			List<BCiCustomerSubsidiaryImportItemTO> aCustomerSubsidiaryList) {

		int i = 1;
		for (BCiCustomerSubsidiaryImportItemTO customerSubsidiaryImportItemTO : aCustomerSubsidiaryList) {
			Row row = aSheet.createRow(BCsCustomerSubsidiaryConsts.HEAD_ROW_INDEX + i);
			BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryImportItemTO.getCustomerSubsidiaryImportError();
			List<String> fieldNameList =
					customerSubsidiaryImportErrorTO == null ? Collections.emptyList() : customerSubsidiaryImportErrorTO.getFieldNameList();

			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.NUMBER_COLUMN_INDEX,
					i,
					null);

			boolean redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_NATIONAL_IDENT);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getCustomerNationalIdent(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_VAT_IDENT);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CUSTOMER_VAT_IDENT_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getCustomerVatIdent(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_LEGAL_NAME);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CUSTOMER_LEGAL_NAME_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getCustomerLegalName(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.STREET);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.STREET_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getStreet(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.STREET_NUMBER);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.STREET_NUMBER_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getStreetNumber(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_ADDRESS1);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CUSTOMER_ADDRESS_1_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getCustomerAddress1(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.ZIP);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.ZIP_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getZip(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CITY);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CITY_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getCity(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.PHONE);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.PHONE_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getPhone(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.WWW);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.WWW_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getWww(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CONTACT_PERSON_FIRST_NAME);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_FIRST_NAME_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getContactPersonFirstName(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CONTACT_PERSON_LAST_NAME);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_LAST_NAME_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getContactPersonLastName(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CONTACT_PERSON_PHONE);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_PHONE_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getContactPersonPhone(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CONTACT_PERSON_EMAIL);
			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.CONTACT_PERSON_EMAIL_COLUMN_INDEX,
					customerSubsidiaryImportItemTO.getContactPersonEmail(),
					redBackground ? aRedBackgroundCellStyle : null);

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_SINCE);
			if (customerSubsidiaryImportItemTO.getValidSince() != null) {
				createValueCell(
						row,
						BCsCustomerSubsidiaryConsts.VALID_SINCE_COLUMN_INDEX,
						customerSubsidiaryImportItemTO.getValidSince(),
						redBackground ? aDateRedBackgroundCellStyle : aDateCellStyle);
			}
			else {
				createValueCell(
						row,
						BCsCustomerSubsidiaryConsts.VALID_SINCE_COLUMN_INDEX,
						customerSubsidiaryImportItemTO.getValidSinceValue(),
						redBackground ? aRedBackgroundCellStyle : null);
			}

			redBackground = fieldNameList.contains(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_UNTIL);
			if (customerSubsidiaryImportItemTO.getValidUntil() != null) {
				createValueCell(
						row,
						BCsCustomerSubsidiaryConsts.VALID_UNTIL_COLUMN_INDEX,
						customerSubsidiaryImportItemTO.getValidUntil(),
						redBackground ? aDateRedBackgroundCellStyle : aDateCellStyle);
			}
			else {
				createValueCell(
						row,
						BCsCustomerSubsidiaryConsts.VALID_UNTIL_COLUMN_INDEX,
						customerSubsidiaryImportItemTO.getValidUntilValue(),
						redBackground ? aRedBackgroundCellStyle : null);
			}

			createValueCell(
					row,
					BCsCustomerSubsidiaryConsts.ERROR_COLUMN_INDEX,
					null,
					customerSubsidiaryImportErrorTO != null ? aRedBackgroundCellStyle : null);

			if (customerSubsidiaryImportErrorTO != null) {
				List<BCnCustomerSubsidiaryImportErrorType> errorTypeList = customerSubsidiaryImportErrorTO.getErrorTypeList();

				String errorDescription = errorTypeList.stream()
						.map(customerSubsidiaryImportErrorType -> BCsLocalizator.getText(customerSubsidiaryImportErrorType.getLocalizationKey()))
						.collect(Collectors.joining(", "));
				createValueCell(
						row,
						BCsCustomerSubsidiaryConsts.ERROR_DESCRIPTION_COLUMN_INDEX,
						errorDescription,
						null);
			}
			i++;
		}
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerSubsidiaryImportReportDataOTO> aDataCommand) {

		BCiCustomerSubsidiaryImportReportDataOTO data = aDataCommand.getData();

		return BCsCommonUtils.concatenateValues(
				"_",
				data.getCustomerCode(),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
	}
}
