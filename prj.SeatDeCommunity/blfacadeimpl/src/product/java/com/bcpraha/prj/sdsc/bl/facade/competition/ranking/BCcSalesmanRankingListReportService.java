package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractSeatdescPoiReportService;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingListReportDataOTO;

/**
 * <p>
 * Title: {@link BCcSalesmanRankingListReportService}
 * </p>
 * <p>
 * Description: Community statistics report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 25. 1. 2017 15:49:23
 */
@Service
public class BCcSalesmanRankingListReportService extends BCcAbstractSeatdescPoiReportService<BCiSalesmanRankingListReportDataOTO>
		implements BCiSalesmanRankingListReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiSalesmanRankingListReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		int rowNumber = 0;

		createHeader(sheet.createRow(rowNumber++));

		for (BCiSalesmanRankingReportItemOTO communityStatisticsForumReportItemOTO : aReportData.getSalesmanRankingReportItemList()) {

			Row row = sheet.createRow(rowNumber++);

			int columnNumber = 0;
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getPosition(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getPortalUserId(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getFirstName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getLastName(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					BCsLocalizator.getText(
							communityStatisticsForumReportItemOTO.getSalesmanStatus().getLocalizationKey(),
							BCsCommonConsts.DEFAULT_LOCALE),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					Boolean.TRUE.equals(communityStatisticsForumReportItemOTO.getIsADealer()) ? "Ja" : "Nein",
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getZip(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getStreet(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getRegionName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getDistrictName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getRankingGroupName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getSalesCount(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getSalesPoints(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getTrophyPoints(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber, communityStatisticsForumReportItemOTO.getTotalPoints(), null);
		}
		return aTemplateWorkbook;
	}

	private void createHeader(Row aRow) {

		int i = 0;
		BCsPoiReportUtils.createValueCell(aRow, i++, "Platz", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Portal-ID", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Vorname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Nachname", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Status", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Hdl.-Nr.", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Hdl.-Name", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "A-Händler", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "PLZ", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Stadt", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Straße", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "REGION", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Gebiet", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Ranking Gruppe", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Verkäufe", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Punkte Verkäufe", null);
		BCsPoiReportUtils.createValueCell(aRow, i++, "Punkte Trophäen", null);
		BCsPoiReportUtils.createValueCell(aRow, i, "Punkte Gesamt", null);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiSalesmanRankingListReportDataOTO> aDataCommand) {

		return "SalesmanRankingList_"
				+ aDataCommand.getData().getCompetitionName()
				+ "_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
