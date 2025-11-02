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
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportItemOTO;

/**
 * <p>
 * Title: {@link BCcSlotMachineDailyOverviewReportService}
 * </p>
 * <p>
 * Description: Slot machine daily overview report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 13:52
 */
@Service
public class BCcSlotMachineDailyOverviewReportService extends BCcAbstractSeatdescPoiReportService<BCiSlotMachineDailyOverviewReportDataOTO>
		implements BCiSlotMachineDailyOverviewReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiSlotMachineDailyOverviewReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;
		int columnNumber = 0;
		createHeader(sheet.createRow(rowNumber++));

		for (BCiSlotMachineDailyOverviewReportItemOTO slotMachineDailyOverviewReportItemOTO : aReportData.getReportItemList()) {
			Row row = sheet.createRow(rowNumber++);

			columnNumber = 0;

			String dateValue = BCsCommonUtils.formatShortDate(
					slotMachineDailyOverviewReportItemOTO.getDate(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			BCsPoiReportUtils.createValueCell(row, columnNumber++, dateValue, null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					slotMachineDailyOverviewReportItemOTO.getSalesmanWithAcceptedAgreementCount(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getLoggedSalesmanCount(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					slotMachineDailyOverviewReportItemOTO.getSalesmanWithRegisteredCarsCount(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRegisteredCarCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getPlayingSalesmanCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getLotteryDrawCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getUsedLotteryCoinCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getUsedExtraLotteryCoinCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getFreePlayLotteryDrawCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getWinnerLotteryDrawCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getNoWinnerLotteryDrawCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingLotteryDrawCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingFreePlayCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingLotteryPrizeCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingCoinCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getDayCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getAverageLotteryDrawsPerDay(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getLotteryDrawsPerDayDelta(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingDayCount(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					slotMachineDailyOverviewReportItemOTO.getAverageRemainingLotteryDrawsPerDay(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachineDailyOverviewReportItemOTO.getRemainingLotteryDrawsDelta(), null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnNumber);

		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {
		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Date", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of salesmen with accepted TOC", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of logged salesmen", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of salesmen with registered cars", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of registered cars", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of salesmen playing", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of draws", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of draws - with Coins", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of draws - with Freispiele", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of won Freispiele", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of won prizes", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of no winners", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of draws left", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of Freispiele left", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of prizes left", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of coins left", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of days", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Average number of draws per day", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Trend: +/- number of draws per day", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of remaining days", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Average remaining number of draws per day", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Trend: +/- remaining number of draws", null);

	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiSlotMachineDailyOverviewReportDataOTO> aDataCommand) {
		BCiSlotMachineDailyOverviewReportDataOTO slotMachineDailyOverviewReportDataOTO = aDataCommand.getData();

		String competitionName = slotMachineDailyOverviewReportDataOTO.getCompetitionName();
		String slotMachinePeriodName = slotMachineDailyOverviewReportDataOTO.getSlotMachinePeriodName();

		String name = "";
		name += competitionName != null ? competitionName : "";
		name += slotMachinePeriodName != null ? slotMachinePeriodName : "";

		return "SlotMachineDailyOverview_"
				+ name + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
