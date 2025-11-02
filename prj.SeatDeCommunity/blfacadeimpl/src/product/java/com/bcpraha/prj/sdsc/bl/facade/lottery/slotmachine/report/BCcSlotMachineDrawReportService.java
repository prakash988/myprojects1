package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report;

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
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportItemOTO;

/**
 * <p>
 * Title: {@link BCcSlotMachineDrawReportService}
 * </p>
 * <p>
 * Description: Slot machine draw report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 14:41
 */
@Service
public class BCcSlotMachineDrawReportService extends BCcAbstractSeatdescPoiReportService<BCiSlotMachineDrawReportDataOTO>
		implements BCiSlotMachineDrawReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiSlotMachineDrawReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;
		int columnNumber = 0;
		createHeader(sheet.createRow(rowNumber++));
		for (BCiSlotMachineDrawReportItemOTO slotMachineDrawReportItemOTO : aReportData.getReportItemList()) {
			Row row = sheet.createRow(rowNumber++);

			columnNumber = 0;
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getFirstName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getLastName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getUserPortalId(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getStreet(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getZip(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					BCsCommonUtils.formatShortDateAndTime(
							slotMachineDrawReportItemOTO.getDrawDate(),
							LocaleContextHolder.getTimeZone(),
							LocaleContextHolder.getLocale()),
					null);

			String prizeCategoryName = slotMachineDrawReportItemOTO.getPrizeCategoryName();
			String prizeName = slotMachineDrawReportItemOTO.getPrizeName();

			BCsPoiReportUtils.createValueCell(row, columnNumber++, prizeCategoryName != null ? prizeCategoryName : "kein Preis", null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, prizeName != null ? prizeName : "kein Preis", null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getPrizeComment(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDrawReportItemOTO.getPrizeParameter(), null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnNumber);

		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {
		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Vorname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Nachname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Seat-User-ID", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Nummer", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Name", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Straße", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Ort", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-PLZ", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Timestamp", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Kategorie", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Preis", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Bemerkung", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Eintrag", null);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiSlotMachineDrawReportDataOTO> aDataCommand) {
		BCiSlotMachineDrawReportDataOTO slotMachineDrawReportDataOTO = aDataCommand.getData();

		String competitionName = slotMachineDrawReportDataOTO.getCompetitionName();
		String slotMachinePeriodName = slotMachineDrawReportDataOTO.getSlotMachinePeriodName();

		String name = "";
		name += competitionName != null ? competitionName : "";
		name += slotMachinePeriodName != null ? slotMachinePeriodName : "";

		return "SlotMachineDraw_"
				+ name + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
