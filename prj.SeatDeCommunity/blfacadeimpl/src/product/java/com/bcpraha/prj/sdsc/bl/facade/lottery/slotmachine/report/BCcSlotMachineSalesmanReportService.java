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
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportItemOTO;

/**
 * <p>
 * Title: {@link BCcSlotMachineSalesmanReportService}
 * </p>
 * <p>
 * Description: Slot machine salesman report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.03.2018 11:38
 */
@Service
public class BCcSlotMachineSalesmanReportService extends BCcAbstractSeatdescPoiReportService<BCiSlotMachineSalesmanReportDataOTO>
		implements BCiSlotMachineSalesmanReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiSlotMachineSalesmanReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;
		int columnNumber = 0;
		createHeader(sheet.createRow(rowNumber++));

		for (BCiSlotMachineSalesmanReportItemOTO slotMachineSalesmanReportItemOTO : aReportData.getReportItemList()) {
			Row row = sheet.createRow(rowNumber++);
			columnNumber = 0;

			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getFirstName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getLastName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getPortalUserId(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getEmail(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getStreet(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getZip(), null);

			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getLotteryCoinCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getUsedLotteryCoinCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineSalesmanReportItemOTO.getAvailableLotteryCoinCount(), null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnNumber);

		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {
		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Vorname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Nachname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Seat-User-ID", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "E-mail", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Nummer", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Name", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Straße", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-Ort", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Händler-PLZ", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Coin count", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Used coin count", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Available coin count", null);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiSlotMachineSalesmanReportDataOTO> aDataCommand) {
		BCiSlotMachineSalesmanReportDataOTO slotMachineSalesmanReportDataOTO = aDataCommand.getData();

		String competitionName = slotMachineSalesmanReportDataOTO.getCompetitionName();
		String slotMachinePeriodName = slotMachineSalesmanReportDataOTO.getSlotMachinePeriodName();

		String name = "";
		name += competitionName != null ? competitionName : "";
		name += slotMachinePeriodName != null ? slotMachinePeriodName : "";

		return "SlotMachineSalesman_"
				+ name + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
