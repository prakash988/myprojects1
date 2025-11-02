package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerPerformanceReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceReportService}
 * </p>
 * <p>
 * Description: Customer performance report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2017 10:08
 */
@Service
public class BCcCustomerPerformanceReportService extends BCcAbstractPsafsPoiReportService<BCiCustomerPerformanceReportDataOTO>
		implements BCiCustomerPerformanceReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiCustomerPerformanceReportDataOTO aReportData) {

		BCcWorkbookContextHolder workBookContextHolder = initWorkbookContextHolder(aTemplateWorkbook);

		resolveCarBonusApplicationSheet(aTemplateWorkbook.createSheet("Prämienanträge ausgew. Jahr"), workBookContextHolder, aReportData);
		resolveCustomerPerformanceSheet(aTemplateWorkbook.createSheet("Perform.dir.betr.Kd.akt.Jahr"), workBookContextHolder, aReportData);

		return aTemplateWorkbook;
	}

	private BCcWorkbookContextHolder initWorkbookContextHolder(Workbook aWorkbook) {

		CellStyle totalStyle = aWorkbook.createCellStyle();
		totalStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
		totalStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		Font totalFont = aWorkbook.createFont();
		totalFont.setBold(true);
		totalFont.setColor(IndexedColors.WHITE.index);
		totalStyle.setFont(totalFont);
		totalStyle.setAlignment(HorizontalAlignment.RIGHT);

		Font headerFont = aWorkbook.createFont();
		headerFont.setBold(true);

		CellStyle headerStyle = aWorkbook.createCellStyle();
		headerStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setFont(headerFont);

		CellStyle headerStyle2 = aWorkbook.createCellStyle();
		headerStyle2.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
		headerStyle2.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle2.setFont(headerFont);

		CellStyle dateStyle = aWorkbook.createCellStyle();
		dateStyle.setDataFormat((short) 14);

		BCcWorkbookContextHolder workBookContextHolder = new BCcWorkbookContextHolder(totalStyle, headerStyle, headerStyle2, dateStyle);

		return workBookContextHolder;

	}

	private void resolveCustomerPerformanceSheet(
			Sheet aSheet,
			BCcWorkbookContextHolder aWorkBookContextHolder,
			BCiCustomerPerformanceReportDataOTO aReportData) {

		resolveCustomerPerformanceHeader(
				aSheet,
				aReportData.getCurrentYear(),
				aReportData.getCurrentQuarter(),
				aWorkBookContextHolder.getHeaderStyle());

		int rowIndex = 2;
		int columnIndex = 0;
		for (BCiCustomerPerformanceItemOTO customerPerformanceItemOTO : aReportData.getCustomerPerformanceList()) {

			if (customerPerformanceItemOTO.getIsTotal()) {
				continue;
			}
			Row row = aSheet.createRow(rowIndex++);
			columnIndex = 0;

			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getResponsibleSalesAreaKamUserName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getIsNewCustomer(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getBusinessCustomerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCustomerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getStreet(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getStreetNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getZip(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCustomerClassificationName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCustomerType(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCustomerRelationType(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getContractTypeName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getContractUsageType(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getPreviousYearFirstRegistrationDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getPreviousYearSalesContractDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCurrentQuarterSalesTarget(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentQuarterFirstRegistrationDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentQuarterFirstRegistrationDateBasedPercentage(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentQuarterSalesContractDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentQuarterSalesContractDateBasedPercentage(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, customerPerformanceItemOTO.getCurrentYearSalesTarget(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentYearFirstRegistrationDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentYearFirstRegistrationDateBasedPercentage(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentYearSalesContractDateBasedApplications(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					customerPerformanceItemOTO.getCurrentYearSalesContractDateBasedPercentage(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex, customerPerformanceItemOTO.getNextYearSalesTarget(), null);
		}

		if (rowIndex > 1 && columnIndex > 0) {
			aSheet.setAutoFilter(new CellRangeAddress(1, rowIndex, 0, columnIndex));
		}
		resolveCustomerPerformanceSummary(aSheet, rowIndex, aWorkBookContextHolder.getTotalStyle());
		BCsPoiReportUtils.autoSizeAllColumns(aSheet, columnIndex);

	}

	private void resolveCustomerPerformanceHeader(Sheet aSheet, Integer aCurrentYear, Integer aCurrentQuarter, CellStyle aHeaderStyle) {

		Row row = aSheet.createRow(1);
		int columnNumber = 0;

		int previousYear = aCurrentYear - 1;
		int nextYear = aCurrentYear + 1;
		String quarterName = resolveQuarterName(aCurrentQuarter, aCurrentYear);

		BCsPoiReportUtils.createValueCell(row, columnNumber++, "KAM", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Neukunde", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "BK-Nr.", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Name", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Straße", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Straße Nr.", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Ort", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "PLZ", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Hdl-Nr.", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Händler-Name", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Klass.", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Adresstyp", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Gesellschaft", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Vereinbarungstyp", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Verwendungstyp", aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "IST (EZ)" + previousYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "IST (KV)" + previousYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Ziel" + quarterName, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "IST(EZ)" + quarterName, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "In%(EZ)" + quarterName, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "IST(KV)" + quarterName, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "In (KV)" + quarterName, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Ziel" + aCurrentYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Ist(EZ)" + aCurrentYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "In%(EZ)" + aCurrentYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "IST (KV) " + aCurrentYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "In (KV) " + aCurrentYear, aHeaderStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber, "Ziel " + nextYear, aHeaderStyle);

	}

	private void resolveCustomerPerformanceSummary(Sheet aSheet, int aRowNumber, CellStyle aTotalStyle) {
		Row row = aSheet.createRow(0);
		int columnIndex = 14;

		BCsPoiReportUtils.createValueCell(row, 0, "Gesamt", aTotalStyle);
		aSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, columnIndex++));

		int rowNumber = Math.max(aRowNumber, 3);

		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex++, 3, rowNumber, aTotalStyle);
		BCsPoiReportUtils.createSumCell(row, columnIndex, 3, rowNumber, aTotalStyle);

	}

	private String resolveQuarterName(Integer aQuarter, Integer aYear) {
		Integer[] months = BCsCommonUtils.resolveQuarterMonths(aQuarter);
		return months[0] + " - " + months[months.length - 1] + "/" + aYear;
	}

	private void resolveCarBonusApplicationSheet(
			Sheet aSheet,
			BCcWorkbookContextHolder aWorkBookContextHolder,
			BCiCustomerPerformanceReportDataOTO aReportData) {

		List<BCiCarBonusApplicationExternalCarItemOTO> carBonusApplicationExternalCarList = aReportData.getCarBonusApplicationExternalCarList();

		resolveCarBonusApplicationHeader(aSheet, aWorkBookContextHolder);

		int rowIndex = 3;
		int columnIndex = 0;
		for (BCiCarBonusApplicationExternalCarItemOTO carBonusApplicationExternalCarItemOTO : carBonusApplicationExternalCarList) {
			columnIndex = 0;
			Row row = aSheet.createRow(rowIndex++);

			/* car bonus application */

			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getBusinessCustomerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getCustomerName(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getResponsibleSalesAreaKamUserName(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getApplicationNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getApplicationState(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getApplicationCreatedAt(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getApplicationCreatedByUserName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getApplicationCreatedByUserIdent(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getApplicationCreatedByDealerNumber(),
					null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getApplicationCreatedByDealerSalesArea(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getCustomerContractTypeName(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getSalesContractDate(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getShortVin(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getOrderNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getCarModelName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getDiscount(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getBonus(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getEmployeeCertificateNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getAmount(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getPaymentNumber(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getPaymentDate(),
					aWorkBookContextHolder.getDateStyle());

			/* external car */
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalOrderNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalProductionOrderNumber(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalOrderDate(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalSalesContractNumber(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalSalesContractDate(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalRegistrationDate(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalVin(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarLineCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarLineName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarBodyCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarDesignCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarEngineType(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarGearType(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarCountryCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarCustomerSegment(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarModelYear(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarModelYearVersion(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarFuelCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarModelVersion(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarExternalEquipment(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalCarExternalEquipmentName(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarExternalColourCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarExternalColourName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarInternalEquipment(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalCarInternalEquipmentName(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarInternalColourCode(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarInternalColourName(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCarLicencePlate(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalCustomerContractUsageType(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCustomerCareType(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalCustomerSalutationType(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCustomerName1(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCustomerName2(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalStreetAndNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalStreetAndNumber2(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalZip(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalRegion(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalCountry(), null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalPhone(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalBirthday(),
					aWorkBookContextHolder.getDateStyle());
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnIndex++,
					carBonusApplicationExternalCarItemOTO.getExternalDealerSubsidiaryNumber(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnIndex++, carBonusApplicationExternalCarItemOTO.getExternalSalesmanNumber(), null);

		}

		Row totalRow = aSheet.createRow(0);

		BCsPoiReportUtils.createValueCell(totalRow, 0, "Anzahl:", aWorkBookContextHolder.getTotalStyle());
		Cell totalCell = totalRow.createCell(1);
		if (rowIndex > 3) {
			totalCell.setCellFormula("SUBTOTAL(3,A4:A" + rowIndex + ")");
		}
		else {
			totalCell.setCellValue(0);
		}

		totalCell.setCellStyle(aWorkBookContextHolder.getTotalStyle());

		if (rowIndex > 2 && columnIndex > 1) {
			aSheet.setAutoFilter(new CellRangeAddress(2, rowIndex, 0, columnIndex - 1));
		}
		BCsPoiReportUtils.autoSizeAllColumns(aSheet, columnIndex);

	}

	private void resolveCarBonusApplicationHeader(Sheet aSheet, BCcWorkbookContextHolder aWorkBookContextHolder) {

		/* Car bonus application */

		CellStyle headerStyle = aWorkBookContextHolder.getHeaderStyle();

		Row topRow = aSheet.createRow(1);
		BCsPoiReportUtils.createValueCell(topRow, 0, "Daten aus Fleet Sales", headerStyle);

		Row headerRow = aSheet.createRow(2);
		int columnIndex = 0;

		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Hdl-Nr Vertragshalter", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Hdl.-Name Vertragshalter", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "BK-Nummer", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Kundenname Fleet Sales", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "KAM", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Antragsnummer", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Antragsstatus", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Antrag erstellt am", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "erstellt durch", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "D/U-Nr", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Hdl-Nr. Antragsteller", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Gebiet Antragsteller", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Vereinbarungstyp", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "KV-Datum lt. Antrag", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "VIN Antrag", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Bestellnr. Lt. Antrag", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Modell lt. Antrag", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Nachlass %", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Prämie %", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Ber.Schein-Nr.", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Vergütet €", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Beleg-Nr.", headerStyle);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Vergütet am", headerStyle);

		int bonusColumnCount = columnIndex - 1;
		aSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, bonusColumnCount));

		CellStyle headerStyle2 = aWorkBookContextHolder.getHeaderStyle2();

		/* External car*/
		BCsPoiReportUtils.createValueCell(topRow, columnIndex, "Daten aus Dialog", headerStyle2);

		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "order_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "production_order_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "order_date", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "sales_contract_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "sales_contract_date", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "registration_date", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "vin", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "line_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "line_name", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "body_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "design_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "engine_type", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "gear_type", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "country_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_segment", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "model_year", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "model_year_version", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Energie", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "model_version", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "exterior_equipment", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "exterior_equipment_name", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "exterior_colour_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "exterior_colour_name", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "interior_equipment", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "interior_equipment_name", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "interior_colour_code", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "interior_colour_name", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "licence_plate", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "Verwendungstyp", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_type", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_salutation_type", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_name_1", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_name_2", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_street_and_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_street_and_number_2", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_city", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_zip", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_region", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_country", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_phone", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "customer_birthday", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "dealer_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "dealer_subsidiary_number", headerStyle2);
		BCsPoiReportUtils.createValueCell(headerRow, columnIndex++, "salesman_number", headerStyle2);

		int carColumnCount = columnIndex - 1;
		aSheet.addMergedRegion(new CellRangeAddress(1, 1, bonusColumnCount + 1, carColumnCount));
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCustomerPerformanceReportDataOTO> aDataCommand) {
		BCiCustomerPerformanceReportDataOTO customerPerformanceReportDataOTO = aDataCommand.getData();

		return "Auswertung_" + BCsLocalizator.getText(customerPerformanceReportDataOTO.getMandant().getLocalizationKey())
				+ "-BK-Praemienantraege"
				+ customerPerformanceReportDataOTO.getReportYear() + "_Stand_" + BCsCommonUtils.formatShortDate(
				BCsDateTimeUtils.createCurrentDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

	private static class BCcWorkbookContextHolder {

		private final CellStyle totalStyle;
		private final CellStyle headerStyle;
		private final CellStyle headerStyle2;
		private final CellStyle dateStyle;

		BCcWorkbookContextHolder(
				CellStyle aTotalStyle,
				CellStyle aHeaderStyle,
				CellStyle aHeaderStyle2,
				CellStyle aDateStyle) {
			totalStyle = aTotalStyle;
			headerStyle = aHeaderStyle;
			headerStyle2 = aHeaderStyle2;
			dateStyle = aDateStyle;
		}

		public CellStyle getTotalStyle() {
			return totalStyle;
		}

		public CellStyle getHeaderStyle() {
			return headerStyle;
		}

		public CellStyle getHeaderStyle2() {
			return headerStyle2;
		}

		public CellStyle getDateStyle() {
			return dateStyle;
		}
	}
}
