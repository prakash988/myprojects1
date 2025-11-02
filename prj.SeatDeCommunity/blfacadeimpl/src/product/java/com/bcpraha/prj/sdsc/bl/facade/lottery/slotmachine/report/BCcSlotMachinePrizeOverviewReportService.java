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
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportItemOTO;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeOverviewReportService}
 * </p>
 * <p>
 * Description: Slot machine prize overview report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 10:40
 */
@Service
public class BCcSlotMachinePrizeOverviewReportService extends BCcAbstractSeatdescPoiReportService<BCiSlotMachinePrizeOverviewReportDataOTO>
		implements BCiSlotMachinePrizeOverviewReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiSlotMachinePrizeOverviewReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;
		int columnNumber = 0;
		createHeader(sheet.createRow(rowNumber++));

		for (BCiSlotMachinePrizeOverviewReportItemOTO slotMachinePrizeOverviewReportItemOTO : aReportData.getReportItemList()) {
			Row row = sheet.createRow(rowNumber++);

			columnNumber = 0;
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getPrizeCategoryName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getPrizeTotalCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getWonLotteryPrizeCategoryCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getPrizeName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getPrizeCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getWonLotteryPrizeCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, slotMachinePrizeOverviewReportItemOTO.getAvailablePrizeCount(), null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnNumber);

		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {
		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Prize category", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Prize category - prize limit", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of already won prizes in the category\"", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Prize", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Prize - limit", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Number of already won prizes", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Number of available prizes", null);

	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiSlotMachinePrizeOverviewReportDataOTO> aDataCommand) {
		BCiSlotMachinePrizeOverviewReportDataOTO slotMachinePrizeOverviewReportDataOTO = aDataCommand.getData();

		String competitionName = slotMachinePrizeOverviewReportDataOTO.getCompetitionName();
		String slotMachinePeriodName = slotMachinePrizeOverviewReportDataOTO.getSlotMachinePeriodName();

		String name = "";
		name += competitionName != null ? competitionName : "";
		name += slotMachinePeriodName != null ? slotMachinePeriodName : "";

		return "SlotMachinePrizeOverview_"
				+ name + "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
