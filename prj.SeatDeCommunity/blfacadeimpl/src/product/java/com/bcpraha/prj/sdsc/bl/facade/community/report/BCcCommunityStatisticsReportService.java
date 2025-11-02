package com.bcpraha.prj.sdsc.bl.facade.community.report;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractSeatdescPoiReportService;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySalesmanStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityStatisticsReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCommunityStatisticsReportService}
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
public class BCcCommunityStatisticsReportService extends BCcAbstractSeatdescPoiReportService<BCiCommunityStatisticsReportDataOTO>
		implements BCiCommunityStatisticsReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, BCiCommunityStatisticsReportDataOTO aReportData) {

		resolveForumTopicStatisticsSheet(aTemplateWorkbook.getSheetAt(0), aReportData.getForumTopicReportItemList());
		resolveForumTopicArticleStatisticsSheet(aTemplateWorkbook.getSheetAt(1), aReportData.getForumTopicArticleItemList());
		resolveSalesmanStatisticsSheet(
				aTemplateWorkbook.getSheetAt(2),
				aReportData.getSalesmanStatisticsReportData(),
				aReportData.getStartDate());
		resolveSaleRegistrationCompetitionSheet(aTemplateWorkbook.getSheetAt(5), aReportData.getSaleRegistrationCompetitionReportItemList());

		return aTemplateWorkbook;
	}

	private void resolveForumTopicStatisticsSheet(Sheet aSheet, List<BCiCommunityForumTopicStatisticsReportItemOTO> aForumReportList) {

		if (aForumReportList == null || aForumReportList.isEmpty()) {
			return;
		}

		int rowNumber = 2;
		for (BCiCommunityForumTopicStatisticsReportItemOTO communityStatisticsForumReportItemOTO : aForumReportList) {
			Row row = aSheet.getRow(rowNumber++);
			int columnNumber = 2;

			resolveCellValue(row.getCell(columnNumber++), communityStatisticsForumReportItemOTO.getForumTopicName());
			resolveCellValue(row.getCell(columnNumber++), communityStatisticsForumReportItemOTO.getVisitCount());
			resolveCellValue(row.getCell(columnNumber++), communityStatisticsForumReportItemOTO.getArticleCount());
			resolveCellValue(row.getCell(columnNumber++), communityStatisticsForumReportItemOTO.getArticleLikeCount());
			resolveCellValue(row.getCell(columnNumber), communityStatisticsForumReportItemOTO.getTotalVisitCount());
		}

	}

	private void resolveForumTopicArticleStatisticsSheet(
			Sheet aSheet,
			List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> aForumTopicArticleList) {

		if (aForumTopicArticleList == null || aForumTopicArticleList.isEmpty()) {
			return;
		}

		Workbook workbook = aSheet.getWorkbook();
		CellStyle lightStyle = workbook.createCellStyle();
		lightStyle.setBorderBottom(BorderStyle.THIN);
		lightStyle.setBorderTop(BorderStyle.THIN);
		lightStyle.setBorderRight(BorderStyle.THIN);
		lightStyle.setBorderLeft(BorderStyle.THIN);
		lightStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
		lightStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle darkStyle = workbook.createCellStyle();
		darkStyle.setBorderBottom(BorderStyle.THIN);
		darkStyle.setBorderTop(BorderStyle.THIN);
		darkStyle.setBorderRight(BorderStyle.THIN);
		darkStyle.setBorderLeft(BorderStyle.THIN);
		darkStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		darkStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		int rowNumber = 2;
		int topicIndex = 1;
		for (BCiCommunityForumTopicArticleStatisticsReportItemOTO communityStatisticsForumReportItemOTO : aForumTopicArticleList) {
			Row row = aSheet.createRow(rowNumber++);
			int columnNumber = 1;

			CellStyle style = topicIndex % 2 == 1 ? lightStyle : darkStyle;
			BCsPoiReportUtils.createValueCell(row, columnNumber++, topicIndex++, style);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getForumTopicName(), style);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getVisitCount(), style);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getArticleCount(), style);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, communityStatisticsForumReportItemOTO.getArticleLikeCount(), style);
			BCsPoiReportUtils.createValueCell(row, columnNumber, communityStatisticsForumReportItemOTO.getTotalVisitCount(), style);

			for (BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO communityForumTopicArticleDetailStatisticsReportItemOTO : communityStatisticsForumReportItemOTO.getArticleList()) {
				row = aSheet.createRow(rowNumber++);
				columnNumber = 1;

				BCsPoiReportUtils.createValueCell(row, columnNumber++, null, style);
				BCsPoiReportUtils.createValueCell(
						row,
						columnNumber++,
						communityForumTopicArticleDetailStatisticsReportItemOTO.getArticleTitle(),
						style);
				BCsPoiReportUtils.createValueCell(row, columnNumber++, null, style);
				BCsPoiReportUtils.createValueCell(row, columnNumber++, null, style);
				BCsPoiReportUtils.createValueCell(
						row,
						columnNumber++,
						communityForumTopicArticleDetailStatisticsReportItemOTO.getArticleLikeCount(),
						style);
				BCsPoiReportUtils.createValueCell(row, columnNumber, null, style);
			}
		}

	}

	private void resolveSalesmanStatisticsSheet(
			Sheet aSheet,
			BCiCommunitySalesmanStatisticsReportDataOTO aCommunitySalesmanStatisticsReportDataOTO,
			Date aStartDate) {

		int rowNumber = 1;
		int columnNumber = 2;

		resolveCellValue(
				aSheet.getRow(rowNumber++).getCell(columnNumber),
				aCommunitySalesmanStatisticsReportDataOTO.getAvailableSalesmanCount());
		rowNumber++;
		resolveCellValue(aSheet.getRow(rowNumber++).getCell(columnNumber), aCommunitySalesmanStatisticsReportDataOTO.getSalesmanCount());
		resolveCellValue(aSheet.getRow(rowNumber++).getCell(columnNumber), aCommunitySalesmanStatisticsReportDataOTO.getPrivateSalesmanCount());
		resolveCellValue(
				aSheet.getRow(rowNumber++).getCell(columnNumber),
				aCommunitySalesmanStatisticsReportDataOTO.getBusinessSalesmanCount());
		resolveCellValue(aSheet.getRow(rowNumber++).getCell(columnNumber), aCommunitySalesmanStatisticsReportDataOTO.getNewSalesmanCount());

		rowNumber++;

		rowNumber = resolveLoginStatistics(aSheet, rowNumber, aCommunitySalesmanStatisticsReportDataOTO.getMemberDailyLoginCount(), aStartDate);

		resolveCellValue(aSheet.getRow(rowNumber++).getCell(columnNumber), aCommunitySalesmanStatisticsReportDataOTO.getForumTopicVisitCount());

		rowNumber++;
		Cell internalCell = aSheet.getRow(++rowNumber).getCell(1);
		resolveCellValue(
				internalCell,
				aCommunitySalesmanStatisticsReportDataOTO.getInternalUserArticleCount() + " " + internalCell.getStringCellValue());

		Cell memberCell = aSheet.getRow(++rowNumber).getCell(1);
		resolveCellValue(memberCell, aCommunitySalesmanStatisticsReportDataOTO.getMemberArticleCount() + " " + memberCell.getStringCellValue());

	}

	private int resolveLoginStatistics(
			Sheet aSheet,
			int aStartRowNumber,
			List<Long> aLoginStatisticsList,
			Date aStartDate) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		calendar.setTime(aStartDate);

		int i = aStartRowNumber + 1;
		Long total = 0L;
		for (Long loginCount : aLoginStatisticsList) {
			Row row = aSheet.getRow(i++);

			String date = BCsCommonUtils.formatShortDate(calendar.getTime(), LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			Cell cell = row.getCell(1);
			resolveCellValue(cell, cell.getStringCellValue() + date);
			resolveCellValue(row.getCell(2), loginCount);

			total = loginCount != null ? total + loginCount : total;
			calendar.add(Calendar.DATE, 1);
		}
		resolveCellValue(aSheet.getRow(aStartRowNumber).getCell(2), total);

		return i;
	}

	private void resolveSaleRegistrationCompetitionSheet(
			Sheet aSheet,
			List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> aSaleRegistrationCompetitionStatisticsReportList) {

		int rowNumber = 2;
		int columnNumber = 1;

		if (aSaleRegistrationCompetitionStatisticsReportList == null || aSaleRegistrationCompetitionStatisticsReportList.isEmpty()) {
			return;
		}

		Workbook workbook = aSheet.getWorkbook();
		Font font = workbook.createFont();
		font.setBold(true);
		CellStyle titleStyle = workbook.createCellStyle();
		titleStyle.setFont(font);

		for (BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO reportItem : aSaleRegistrationCompetitionStatisticsReportList) {
			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					columnNumber,
					"Fahrzeugmeldungen im " + reportItem.getCompetitionName(),
					titleStyle,
					null);
			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					columnNumber,
					"Verkäufer mit gemeldeten Fahrzeugen in diesem Wettbewerb",
					null, reportItem.getSalesmanCount());
			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					columnNumber,
					"In diesem Wettbewerb gewerte Fahrzeuge (Kundenauftrag)",
					null, reportItem.getSaleRegistrationCount());

			rowNumber = fillRowsForValueOrderedMap(aSheet, rowNumber, columnNumber, "davon", reportItem.getCarLineCodeCountMap());
			rowNumber++;
			rowNumber = fillRowsForValueOrderedMap(aSheet, rowNumber, columnNumber, "davon", reportItem.getCustomerCategoryCodeCountMap());
			rowNumber++;

			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					columnNumber,
					"Kundenaufträge im Aktionszeitraum GESAMT (NADIN)",
					null,
					reportItem.getAvailableSaleRegistrationCount());

			BigDecimal saleRegistrationPercentage = reportItem.getSaleRegistrationPercentage();
			String saleRegistrationPercategeFormatted =
					saleRegistrationPercentage == null ? null : saleRegistrationPercentage.doubleValue() + " %";
			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					columnNumber,
					"Anteil der in diesem Wettbewerb gemeldeten Fahrzeuge",
					null,
					saleRegistrationPercategeFormatted);
			rowNumber++;
		}

		BCsPoiReportUtils.autoSizeAllColumns(aSheet, columnNumber + 2);

	}

	private int fillRowsForValueOrderedMap(
			Sheet aSheet,
			int aRowStart,
			int aColumnOffset,
			String aLabelPrefix,
			Map<String, Long> aLabelFieldMap) {
		List<Map.Entry<String, Long>> aLabelValueEntryList = aLabelFieldMap.entrySet().stream()
				.sorted(Map.Entry.<String, Long>comparingByValue().reversed())
				.collect(Collectors.toList());

		int rowNumber = aRowStart;

		for (Map.Entry<String, Long> labelValueEntry : aLabelValueEntryList) {
			String labelPrefix = aLabelPrefix == null ? "" : aLabelPrefix + " ";

			fillLabelValueRow(
					aSheet.createRow(rowNumber++),
					aColumnOffset,
					labelPrefix + labelValueEntry.getKey(),
					null,
					labelValueEntry.getValue());
		}

		return rowNumber;
	}

	private void fillLabelValueRow(
			Row aRow,
			int aCellOffset,
			String aLabel,
			CellStyle aLabelStyle,
			Object aValue) {
		int cellNumber = aCellOffset;
		BCsPoiReportUtils.createValueCell(aRow, cellNumber++, aLabel, aLabelStyle);
		BCsPoiReportUtils.createValueCell(aRow, cellNumber, aValue, null);
	}

	private void resolveCellValue(Cell aCell, Object aValue) {
		if (aValue == null) {
			aCell.setCellValue(StringUtils.EMPTY);
		}
		else if (aValue instanceof BigDecimal) {
			BigDecimal value = (BigDecimal) aValue;
			aCell.setCellValue(value.doubleValue());
		}
		else {
			aCell.setCellValue(aValue.toString());
		}

	}

	@Override
	protected String getReportTemplateFilePath() {
		return "com/bcpraha/prj/sdsc/bl/core/poi/community/community_statistics_report_template.xlsx";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCommunityStatisticsReportDataOTO> aDataCommand) {
		BCiCommunityStatisticsReportDataOTO communityStatisticsReportDataOTO = aDataCommand.getData();
		int week = BCsCommonUtils.resolveWeek(
				communityStatisticsReportDataOTO.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return BCsLocalizator.getText(BCrgSDSCBundle.CORE_COMMUNITY_STATISTICS_REPORTNAME, week);
	}

}
