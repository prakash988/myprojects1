package com.bcpraha.prj.sdsc.bl.facade.competition.sales.report;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractSeatdescPoiReportService;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportItemOTO;

/**
 * <p>
 * Title: {@link BCcInvalidSaleRegistrationReportService}
 * </p>
 * <p>
 * Description: Invalid Sale Registration Report Service.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/7/2019 4:52 PM
 */

@Service
public class BCcInvalidSaleRegistrationReportService extends BCcAbstractSeatdescPoiReportService<BCiInvalidSaleRegistrationReportDataOTO>
		implements BCiInvalidSaleRegistrationReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiInvalidSaleRegistrationReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;

		BCsPoiReportUtils.createValueCell(
				sheet.createRow(rowNumber++),
				0,
				String.format("Sale registration count: %d", aReportData.getSaleRegistrationTotalCount()),
				null);
		BCsPoiReportUtils.createValueCell(
				sheet.createRow(rowNumber++),
				0,
				String.format("Salesmen with at least one registered sale: %d", aReportData.getSalesmanCount()),
				null);
		BCsPoiReportUtils.createValueCell(
				sheet.createRow(rowNumber++),
				0,
				String.format("Pointed sale registration count: %d", aReportData.getValidSaleRegistrationCount()),
				null);
		BCsPoiReportUtils.createValueCell(
				sheet.createRow(rowNumber++),
				0,
				String.format("Invalid sale registration count: %d", aReportData.getInvalidSaleRegistrationCount()),
				null);

		createHeader(sheet.createRow(rowNumber++));

		for (BCiInvalidSaleRegistrationReportItemOTO invalidSaleRegistrationReportItemOTO : aReportData.getReportItemList()) {

			Row row = sheet.createRow(rowNumber++);
			int columnNumber = 0;

			String sellingDateValue;
			if (invalidSaleRegistrationReportItemOTO.getSellingDate() == null) {
				sellingDateValue = null;
			}
			else {
				sellingDateValue = BCsCommonUtils.formatShortDate(
						invalidSaleRegistrationReportItemOTO.getSellingDate(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale());
			}

			String registrationDate;
			if (invalidSaleRegistrationReportItemOTO.getRegistrationDate() == null) {
				registrationDate = null;
			}
			else {
				registrationDate = BCsCommonUtils.formatShortDate(
						invalidSaleRegistrationReportItemOTO.getRegistrationDate(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale());
			}

			BCsPoiReportUtils.createValueCell(row, columnNumber++, registrationDate, null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getFirstName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getLastName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCommissionNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCommissionYear(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getVin(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCarLineCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCarModelCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCarModelName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCarModelEquipment(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getCustomerCategoryCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getSellingDate(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, sellingDateValue, null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidSaleRegistrationReportItemOTO.getInvoiceUpe(), null);

			for (String invalidRegistrationReason : invalidSaleRegistrationReportItemOTO.getInvalidRegistrationReasonList()) {
				BCsPoiReportUtils.createValueCell(row, columnNumber++, invalidRegistrationReason, null);
			}
		}

		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {

		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Gemeldet", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Vorname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Nachname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Kom. Nr.", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Kom. Jahr", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "FGN", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Carline", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Model code", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Model", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Ausstattung", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Kundenkategorie", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Hdl. Nr.", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Auftragsdatum", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Katalog-UPE", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Faktura-UPE", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Ursache", null);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiInvalidSaleRegistrationReportDataOTO> aDataCommand) {

		BCiInvalidSaleRegistrationReportDataOTO invalidSaleRegistrationReportDataOTO = aDataCommand.getData();
		String competitionName = invalidSaleRegistrationReportDataOTO.getCompetitionName();

		String name = "";
		name += competitionName != null ? competitionName : "";

		return "InvalidSaleRegistration_"
				+ name + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
