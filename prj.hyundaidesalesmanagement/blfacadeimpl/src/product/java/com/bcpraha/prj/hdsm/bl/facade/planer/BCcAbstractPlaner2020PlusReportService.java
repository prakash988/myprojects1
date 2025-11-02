package com.bcpraha.prj.hdsm.bl.facade.planer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCcVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;

/**
 * <p>
 * Title: {@link BCcAbstractPlaner2020PlusReportService}
 * </p>
 * <p>
 * Description: BCcPlaner2020ReportService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/16/2020 8:36 AM
 */
public abstract class BCcAbstractPlaner2020PlusReportService {
	@Autowired
	protected BCiCommonPlanerDAO planerDAO;

	@Autowired
	protected BCiDocumentCore documentCore;

	protected static final String PLACEHOLDER_YEAR = "#JAHR#";  // replace by e.g. 2020
	protected static final String PLACEHOLDER_DATUM_ERSTELLT = "#DATUM_ERSTELLT#";  // replace by e.g. 31.05.2020 07:59:09
	protected static final String PLACEHOLDER_DATUM_DATENSTAND = "#DATUM_DATENSTAND#";  // replace by e.g. 31.05.2020 07:59:09
	protected static final String PLACEHOLDER_DATUM_AKTUELL_TEST = "#AKTUELL_TEST_DATUM#";  // replace by e.g. 31.05.2020

	protected static final int REPORT_SHEET_LW_INDEX = 0;
	protected static final int REPORT_SHEET_START_DATA_ROW_INDEX = 6;

	protected static final int DISTRIKT_INDEX = 0;
	protected static final int REGION_INDEX = 1;
	protected static final int HAENDLER_NUMMER_INDEX = 2;
	protected static final int HAENDLER_NAME_INDEX = 3;
	protected static final int HAUPT_HAENDLER_NUMMER_INDEX = 2;
	protected static final int HAUPT_HAENDLER_NAME_INDEX = 3;
	protected static final int HAENDLER_GRUPPE_INDEX = 4;
	protected static final int HAENDLER_ORT_INDEX = 5;
	protected static final int HAENDLER_JVZ_INDEX = 6;
	protected static final int HAENDLER_JVZ_EINSTUFUNG_INDEX = 7;
	protected static final int HAENDLER_MINDESTBESTAND_INDEX = 8;

	protected static final int STICHTAG_STARTING_COLUMN_INDEX = 9;

	protected static final String REPORT_EXTENSION = "xlsx";

	protected abstract String getReportName();

	protected abstract BCnModellSetGruppe getReportModellSetGruppe();

	protected abstract int getModelGroupStartIndex();

	//protected abstract int getUbersichtGesamtStartIndex();

	public BCiDocumentOTO generate(BCiReportDataCommand<BCiPlanerReportOTO> aReportDataCommand) {
		try {
			Workbook workbook;

			// get data
			BCiPlanerReportOTO reportData = aReportDataCommand.getData();
			// get template
			BCiDocumentOTO reportSablone = getReportTemplateDokument(reportData.getJahr(), getReportModellSetGruppe());

			if (reportSablone == null)
				return null;

			// create workbook
			try (InputStream is = new ByteArrayInputStream(reportSablone.getDocumentData());
					ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
				workbook = WorkbookFactory.create(bais);
			}

			// fill template
			Workbook reportWorkbook = fillTemplateWorkbook(workbook, reportData);

			// create documentOTO and write woorkbook
			try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
				reportWorkbook.write(baos);

				BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
				documentOTO.setDocumentData(baos.toByteArray());
				documentOTO.setDocumentExtension(REPORT_EXTENSION);
				DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
				String dfDatum = dateFormat.format(Calendar.getInstance().getTime());
				documentOTO.setDocumentName(String.format("%1$s_%2$s", getReportName(), dfDatum));

				reportWorkbook.close();

/*
				try {
					BCsFileUtils.createTempFile(documentOTO);
				}
				catch (IOException e) {
					return null;
				}*/

				return documentOTO;
			}

		}
		catch (IOException e) {
			//throw new IllegalArgumentException(e);
			String msg = String.format("Fehler beim Generieren des %1$s", getReportName());
			throw localizableException(msg, e, BCnMessageType.ERROR);
		}
	}

	protected BCiDocumentOTO getReportTemplateDokument(Integer aJahr, BCnModellSetGruppe aModellSetGruppe) {
		BCcModellSetGruppeEO modelSetGruppe = planerDAO.getModellSetGruppeEO(
				aModellSetGruppe,
				aJahr);
		return modelSetGruppe != null ? documentCore.resolveDocumentOto(modelSetGruppe.getDokumentAlsReportSchablone()) : null;
	}

	protected CellStyle getCollStyle(Row aRow, int aColumnIndex) {
		return aRow.getCell(aColumnIndex) != null ? aRow.getCell(aColumnIndex).getCellStyle() : null;
	}

	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiPlanerReportOTO aReportData) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		aWorkbook = fillSheet(aWorkbook, aReportData);

		BCsPoiReportUtils.setCreator(aWorkbook);

		return aWorkbook;
	}

	protected Workbook fillSheet(Workbook aWorkbook, BCiPlanerReportOTO aReportData) {
		// header
		aWorkbook = this.fillHeader(aWorkbook, aReportData);
		// rows
		aWorkbook = this.fillRows(aWorkbook, aReportData);

		// recalculate all formulas on sheet
		aWorkbook.getCreationHelper().createFormulaEvaluator().evaluateAll();
		aWorkbook.setForceFormulaRecalculation(true);

		return aWorkbook;
	}

	protected Workbook fillRows(Workbook aWorkbook, BCiPlanerReportOTO aReportData) {
		Sheet sheet = aWorkbook.getSheetAt(REPORT_SHEET_LW_INDEX);

		int rowIndex = REPORT_SHEET_START_DATA_ROW_INDEX;
		var reportTyp = getReportModellSetGruppe();
		int increaseIndexPlusTwo = 0;

		var isEnableVfwFillialen = (!BCcVfwFillialenPlanerFacade.DisableFilialenPlanner && reportTyp == BCnModellSetGruppe.VFW_FILLIALEN);

		if (isEnableVfwFillialen) increaseIndexPlusTwo = 2;

		for (BCiReportHaendlerOTO rowData : aReportData.getReportHaendlerList()) {
			Row row = sheet.getRow(rowIndex);

			BCsPoiReportUtils.createValueCell(row, DISTRIKT_INDEX, Integer.valueOf(rowData.getDistrikt()), getCollStyle(row, DISTRIKT_INDEX));
			BCsPoiReportUtils.createValueCell(row, REGION_INDEX, rowData.getRegion(), getCollStyle(row, REGION_INDEX));

			if(isEnableVfwFillialen) {
				BCsPoiReportUtils.createValueCell(
						row,
						HAUPT_HAENDLER_NUMMER_INDEX,
						Integer.valueOf(rowData.getHauptHaendlerNummer()),
						getCollStyle(row, HAUPT_HAENDLER_NUMMER_INDEX));
				BCsPoiReportUtils.createValueCell(
						row,
						HAUPT_HAENDLER_NAME_INDEX,
						rowData.getHauptHaendlerName(),
						getCollStyle(row, HAUPT_HAENDLER_NAME_INDEX));
			}

			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_NUMMER_INDEX + increaseIndexPlusTwo,
					Integer.valueOf(rowData.getHaendlerNummer()),
					getCollStyle(row, HAENDLER_NUMMER_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_NAME_INDEX + increaseIndexPlusTwo, rowData.getHaendlerName(), getCollStyle(row, HAENDLER_NAME_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_GRUPPE_INDEX + increaseIndexPlusTwo, rowData.getHaendlerGruppe(), getCollStyle(row, HAENDLER_GRUPPE_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_ORT_INDEX + increaseIndexPlusTwo, rowData.getOrt(), getCollStyle(row, HAENDLER_ORT_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_JVZ_INDEX + increaseIndexPlusTwo, rowData.getJvz(), getCollStyle(row, HAENDLER_JVZ_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_JVZ_EINSTUFUNG_INDEX + increaseIndexPlusTwo,
					rowData.getJvzEinstufung(),
					getCollStyle(row, HAENDLER_JVZ_EINSTUFUNG_INDEX + increaseIndexPlusTwo));
			BCsPoiReportUtils.createValueCell(row,
					HAENDLER_MINDESTBESTAND_INDEX + increaseIndexPlusTwo, rowData.getMindestbestand(), getCollStyle(row, HAENDLER_MINDESTBESTAND_INDEX + increaseIndexPlusTwo));

			/////////////////////////////////////////////////////////////////////////
			// Fill aktuelle Lagerwagen
			////////////////////////////////////////////////////////////////////////

			List<BCiHaendlerReportStateOTO> lagerWagenAktuelleList = rowData.getLagerwagenAktuelle();
			int columnIndex = getModelGroupStartIndex();

			for (BCiHaendlerReportStateOTO lagerWagenAktuelle : lagerWagenAktuelleList) {
				BCsPoiReportUtils.createValueCell(
						row,
						columnIndex,
						lagerWagenAktuelle.getAnzahlFehlenderFahrzeuge(),
						getCollStyle(row, columnIndex));
				++columnIndex;
				BCsPoiReportUtils.createValueCell(row, columnIndex, lagerWagenAktuelle.getZusaetzlichZuErsetzen(), getCollStyle(row, columnIndex));
				++columnIndex;
			}

			/////////////////////////////////////////////////////////////////////////
			// Fill Übersicht Gesamt
			////////////////////////////////////////////////////////////////////////
			//columnIndex = getUbersichtGesamtStartIndex();

			BCsPoiReportUtils.createValueCell(row, columnIndex, rowData.getAktuellGewerteteLw(), getCollStyle(row, columnIndex));
			++columnIndex;

			// Anzahl fehlender Fahrzeuge (rot)
			BCsPoiReportUtils.createValueCell(row, columnIndex, rowData.getAnzahlFehlenderFahrzeugeInGesamt(), getCollStyle(row, columnIndex));
			++columnIndex;

			// Skip Zusätzlich zu ersetzen (Karenzzeit läuft)
			++columnIndex;

			BCsPoiReportUtils.createValueCell(row, columnIndex, rowData.getAusnahmegenehmigungenInsgesamt(), getCollStyle(row, columnIndex));
			++columnIndex;

			//BCsPoiReportUtils.createValueCell(row, columnIndex, rowData.getLwRichtlinieErfuellt(), getCollStyle (row, columnIndex));

			rowIndex++;
		}

		return aWorkbook;
	}

	protected Workbook fillHeader(Workbook aWorkbook, BCiPlanerReportOTO aReportData) {
		Sheet sheet = aWorkbook.getSheetAt(REPORT_SHEET_LW_INDEX);
		int rowIndex = 1;
		// ==========================
		// Replace placeholders
		// ==========================
		for (Row row : sheet) {
			for (Cell cell : row) {
				// Cell.CELL_TYPE_STRING --> CellType.STRING
				if (CellType.STRING == cell.getCellType()) {

					if (cell.getStringCellValue().contains(PLACEHOLDER_YEAR)) {
						String jahrAsString = String.valueOf(aReportData.getJahr());
						String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_YEAR, jahrAsString);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(PLACEHOLDER_DATUM_ERSTELLT)) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
								aReportData.getReportErstellt(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_DATUM_ERSTELLT, calculationDatumAsString);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(PLACEHOLDER_DATUM_DATENSTAND)) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
								aReportData.getDatenstand(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_DATUM_DATENSTAND, calculationDatumAsString);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(PLACEHOLDER_DATUM_AKTUELL_TEST)) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDate(
								aReportData.getCalculationDate(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_DATUM_AKTUELL_TEST, calculationDatumAsString);
						cell.setCellValue(newCellValue);
					}
				}
			}

			rowIndex++;

			if (rowIndex > REPORT_SHEET_START_DATA_ROW_INDEX) {
				break;
			}
		}

		return aWorkbook;
	}

}
