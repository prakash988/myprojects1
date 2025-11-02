package com.bcpraha.prj.sdsc.bl.facade.participation.report;

import java.util.Date;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractSeatdescPoiReportService;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportItemOTO;

/**
 * <p>
 * Title: {@link BCcUserListReportService}
 * </p>
 * <p>
 * Description: User list report service.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/11/2019 3:44 PM
 */

@Service
public class BCcUserListReportService extends BCcAbstractSeatdescPoiReportService<BCiUserReportDataOTO>
		implements BCiUserListReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiUserReportDataOTO aReportData) {

		Sheet sheet = aTemplateWorkbook.createSheet();

		CellStyle numberStyle;
		numberStyle = aTemplateWorkbook.createCellStyle();
		numberStyle.setAlignment(HorizontalAlignment.RIGHT);

		int rowNumber = 0;
		int columnNumber = 0;
		Row row = sheet.createRow(rowNumber++);

		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Anrede", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Vorname", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Nachname", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Status", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Hdl.-Nr.", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Hdl.-Name.", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "PLZ", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Stadt", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Straße", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Region", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Gebiet", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "SSO-ID", numberStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Email", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "A-Händler", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Verkäufer Typ", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "AK´s Vorjahr", numberStyle);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Verkäufer Nummer SEAT", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Registrierungsdatum", null);
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "TOC Datum", null);

		if (aReportData.getCompetitionList() != null) {
			for (BCiKeyValueOTO<BCcDataId, String> competitionList : aReportData.getCompetitionList()) {
				BCsPoiReportUtils.createValueCell(row, columnNumber++, String.format("Competition id %s, Competition name %s.",
						competitionList.getId().getValue(), competitionList.getText()), null);
			}
		}
		BCsPoiReportUtils.createValueCell(row, columnNumber++, "Letzter Login", null);

		int columnCount = columnNumber;

		for (BCiUserReportItemOTO userReportItemOTO : aReportData.getReportItemList()) {

			row = sheet.createRow(rowNumber++);
			columnNumber = 0;

			Map<BCcDataId, Date> salesmanCompetitionParticipationDateMap = userReportItemOTO.getSalesmanCompetitionParticipationDateMap();

			String formattedRegistrationDate = formatShortDate(userReportItemOTO.getRegistrationDate());
			String formattedLastAgreementAcceptanceDate = formatShortDate(userReportItemOTO.getLastAgreementAcceptanceDate());
			String formattedLastLoginDate = formatShortDate(userReportItemOTO.getLastLoginDate());
			BCnSalesmanType salesmanType = userReportItemOTO.getSalesmanType();

			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					userReportItemOTO.getSalutationType() == null ? null : userReportItemOTO.getSalutationType().getText(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getFirstName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getLastName(), null);
			BCsPoiReportUtils.createValueCell(
					row,
					columnNumber++,
					userReportItemOTO.getSalesmanStatus(),
					null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getDealerNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getDealerName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getZip(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getCity(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getStreet(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getRegionName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getDistrictName(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getPortalUserId(), numberStyle);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getEmail(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getIsADealer(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, salesmanType, null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getAnnualSalesTarget(), numberStyle);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, userReportItemOTO.getSalesmanNumber(), null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, formattedRegistrationDate, null);
			BCsPoiReportUtils.createValueCell(row, columnNumber++, formattedLastAgreementAcceptanceDate, null);

			if (aReportData.getCompetitionList() != null) {
				for (BCiKeyValueOTO<BCcDataId, String> competition : aReportData.getCompetitionList()) {
					Date competitionParticipationDate = salesmanCompetitionParticipationDateMap.get(competition.getId());
					String formattedCompetitionParticipationDate = formatShortDate(competitionParticipationDate);
					BCsPoiReportUtils.createValueCell(row, columnNumber++, formattedCompetitionParticipationDate, null);
				}
			}

			BCsPoiReportUtils.createValueCell(row, columnNumber, formattedLastLoginDate, null);
		}

		BCsPoiReportUtils.autoSizeAllColumns(sheet, columnCount);

		return aTemplateWorkbook;
	}

	private String formatShortDate(Date aDate) {

		String formattedDate = null;

		if (aDate != null) {
			formattedDate = BCsCommonUtils.formatShortDate(
					aDate,
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());
		}

		return formattedDate;
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiUserReportDataOTO> aDataCommand) {
		return "User_list_report_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}
}
