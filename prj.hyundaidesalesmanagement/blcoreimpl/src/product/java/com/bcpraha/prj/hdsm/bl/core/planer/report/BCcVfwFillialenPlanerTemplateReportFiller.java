package com.bcpraha.prj.hdsm.bl.core.planer.report;

import java.util.Comparator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;
import com.bcpraha.prj.hdsm.bl.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwFillialenPlanerReportOTO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerTemplateReportFiller}
 * </p>
 * <p>
 * Description: Filler for Vfw Fillialen Planer Template Report
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 23-02-2022 11:58
 */
public class BCcVfwFillialenPlanerTemplateReportFiller
		extends BCcCommonAbstractPoiReportFiller<BCiVfwFillialenPlanerReportOTO, XSSFWorkbook>
		implements BCiVfwFillialenPlanerTemplateReportFiller {

	/**
	 * Sheet name
	 */
	private static final String SHEET_NAME = "VFW-Filialen-Report";

	/**
	 * Report erstellt position row, column
	 */
	private static final int[] REPORT_ERSTELLT_POSITION = { 1, 2 };

	/**
	 * Datenstand position row, column
	 */
	private static final int[] DATENSTAND_POSITION = { 2, 2 };

	/////////////////////////////////////////////////////////////////////////////
	// Indexes related with haendler data
	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Row starting index. The first haendler record row
	 */
	private static final int ROW_STARTING_INDEX = 6;

	/**
	 * Distrikt column index
	 */
	private static final int DISTRIKT_INDEX = 0;

	/**
	 * Region column index
	 */
	private static final int REGION_INDEX = 1;

	/**
	 * Haupt Haendler Nummer column index
	 */
	private static final int HAUPT_HAENDLER_NUMMER_INDEX = 2;

	/**
	 * Haupt Haendler Nummer column index
	 */
	private static final int HAUPT_HAENDLER_NAME_INDEX = 3;

	/**
	 * Haendler nummer column index
	 */
	private static final int HAENDLER_NUMMER_INDEX = 4;

	/**
	 * Haendler name column index
	 */
	private static final int HAENDLER_NAME_INDEX = 5;

	/**
	 * Haendler gruppe column index
	 */
	private static final int HAENDLER_GRUPPE_INDEX = 6;

	/**
	 * Ort column index
	 */
	private static final int ORT_INDEX = 6;

	/**
	 * JVZ column index
	 */
	private static final int JVZ_INDEX = 7;

	/**
	 * JVZ einstufung column index
	 */
	private static final int JVZ_EINSTUFUNG_INDEX = 8;

	/**
	 * Mindestbestand column index
	 */
	private static final int MINDESTBESTAND_INDEX = 9;

	/**
	 * Stichtag starting column index
	 */
	private static final int STICHTAG_STARTING_COLUMN_INDEX = 10;

	protected BCcVfwFillialenPlanerTemplateReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

	}

	/**
	 * Fills workbook
	 *
	 * @param aData data
	 * @return filled workbook
	 */
	@Override
	public Workbook fill(BCiVfwFillialenPlanerReportOTO aData) {
		Workbook workbook = getWorkbook();
		Sheet sheet = workbook.getSheet(SHEET_NAME);

		// ==========================
		// Fill Erstellung Datum
		// ==========================

		Row rowErstellt = sheet.getRow(REPORT_ERSTELLT_POSITION[0]);
		Cell cellErstellt = rowErstellt.getCell(REPORT_ERSTELLT_POSITION[1]);
		cellErstellt.setCellValue(aData.getReportErstellt());

		// ==========================
		// Fill Datenstand
		// ==========================

		Row rowDatenstand = sheet.getRow(DATENSTAND_POSITION[0]);
		Cell cellDatenstand = rowDatenstand.getCell(DATENSTAND_POSITION[1]);
		cellDatenstand.setCellValue(aData.getDatenstand());

		// ==========================
		// Replace placeholders
		// ==========================
		for (Row row : sheet) {
			for (Cell cell : row) {
				if (CellType.STRING == cell.getCellType()) {
					if (cell.getStringCellValue().contains(REPORT_PLACEHOLDER_JAHR)) {
						String jahrAsString = String.valueOf(aData.getJahr());
						String newCellValue = cell.getStringCellValue().replace(REPORT_PLACEHOLDER_JAHR, jahrAsString);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(REPORT_PLACEHOLDER_AKTUELL_TEST_DATUM)) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDate(
								aData.getCalculationDate(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(REPORT_PLACEHOLDER_AKTUELL_TEST_DATUM, calculationDatumAsString);
						cell.setCellValue(newCellValue);
					}

				}
			}
		}

		List<BCiReportHaendlerOTO> haendlerList = aData.getReportHaendlerList();
		haendlerList.sort(Comparator.comparing(BCiReportHaendlerOTO::getHaendlerNummer));

		for (int i = 0; i < haendlerList.size(); i++) {

			BCiReportHaendlerOTO haendler = haendlerList.get(i);

			/////////////////////////////////////////////////////////////////////////
			// Fill haendler basic info
			////////////////////////////////////////////////////////////////////////

			int rowIndex = ROW_STARTING_INDEX + i;
			Row row = sheet.getRow(rowIndex);

			BCsPoiReportUtils.createValueCell(row, DISTRIKT_INDEX, Integer.valueOf(haendler.getDistrikt()), getCollStyle(row, DISTRIKT_INDEX));
			BCsPoiReportUtils.createValueCell(row, REGION_INDEX, haendler.getRegion(), getCollStyle(row, REGION_INDEX));
			BCsPoiReportUtils.createValueCell(
					row,
					HAUPT_HAENDLER_NUMMER_INDEX,
					Integer.valueOf(haendler.getHauptHaendlerNummer()),
					getCollStyle(row, HAUPT_HAENDLER_NUMMER_INDEX));
			BCsPoiReportUtils.createValueCell(
					row,
					HAUPT_HAENDLER_NAME_INDEX,
					haendler.getHauptHaendlerName(),
					getCollStyle(row, HAUPT_HAENDLER_NAME_INDEX));
			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_NUMMER_INDEX,
					Integer.valueOf(haendler.getHaendlerNummer()),
					getCollStyle(row, HAENDLER_NUMMER_INDEX));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_NAME_INDEX, haendler.getHaendlerName(), getCollStyle(row, HAENDLER_NAME_INDEX));
			BCsPoiReportUtils.createValueCell(row, HAENDLER_GRUPPE_INDEX, haendler.getHaendlerGruppe(), getCollStyle(row, HAENDLER_GRUPPE_INDEX));
			BCsPoiReportUtils.createValueCell(row, ORT_INDEX, haendler.getOrt(), getCollStyle(row, ORT_INDEX));
			BCsPoiReportUtils.createValueCell(row, JVZ_INDEX, haendler.getJvz(), getCollStyle(row, JVZ_INDEX));
			BCsPoiReportUtils.createValueCell(row, JVZ_EINSTUFUNG_INDEX, haendler.getJvzEinstufung(), getCollStyle(row, JVZ_EINSTUFUNG_INDEX));
			BCsPoiReportUtils.createValueCell(row, MINDESTBESTAND_INDEX, haendler.getMindestbestand(), getCollStyle(row, MINDESTBESTAND_INDEX));

			int columnIndex = STICHTAG_STARTING_COLUMN_INDEX;

			/////////////////////////////////////////////////////////////////////////
			// Fill Lagerwagen per Stichtag
			////////////////////////////////////////////////////////////////////////

			List<BCiHaendlerReportStateOTO> lagerWagenPerStichtagList = haendler.getLagerwagenPerStichtagList();

			for (BCiHaendlerReportStateOTO bCiHaendlerReportState : lagerWagenPerStichtagList) {

				int zusaetzlichZuErsetzen = bCiHaendlerReportState.getZusaetzlichZuErsetzen();
				int ausnahmegenehmigungen = bCiHaendlerReportState.isAusnahmegenehmigungUsed() ? 1 : 0;

				if (bCiHaendlerReportState.getErgebnisQuelle() != null
						&& BCnStichtagPeriodeErgebnisQuelle.IMPORTED == bCiHaendlerReportState.getErgebnisQuelle()) {
					BCsPoiReportUtils.createValueCell(row,
							columnIndex,
							(bCiHaendlerReportState.getAnzahlFehlenderFahrzeuge() > 0) ? ">= 1" : 0, getCollStyle(row, columnIndex)
					);
				}
				else {
					BCsPoiReportUtils.createValueCell(
							row,
							columnIndex,
							bCiHaendlerReportState.getAnzahlFehlenderFahrzeuge(),
							getCollStyle(row, columnIndex));
				}
				++columnIndex;

				if (Boolean.FALSE.equals(bCiHaendlerReportState.getStichtagPeriodeErgebnisDataEmpty()) || zusaetzlichZuErsetzen > 0) {
					BCsPoiReportUtils.createValueCell(row, columnIndex, zusaetzlichZuErsetzen, getCollStyle(row, columnIndex));
				}
				++columnIndex;

				if (ausnahmegenehmigungen == 1) {
					BCsPoiReportUtils.createValueCell(row, columnIndex, ausnahmegenehmigungen, getCollStyle(row, columnIndex));
				}
				++columnIndex;
			}

			// Gesamt starting on 45 index
			columnIndex = 21;
			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getAnzahlMonatErfuellt(), getCollStyle(row, columnIndex));
			++columnIndex;

			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getAnzahlMonatNichtErfuellt(), getCollStyle(row, columnIndex));
			++columnIndex;

			/////////////////////////////////////////////////////////////////////////
			// Fill aktuelle Lagerwagen
			////////////////////////////////////////////////////////////////////////

			List<BCiHaendlerReportStateOTO> lagerWagenAktuelleList = haendler.getLagerwagenAktuelle();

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

			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getAktuellGewerteteLw(), getCollStyle(row, columnIndex));
			++columnIndex;

			// Anzahl fehlender Fahrzeuge (rot)
			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getAnzahlFehlenderFahrzeugeInGesamt(), getCollStyle(row, columnIndex));
			++columnIndex;

			// Skip Zusätzlich zu ersetzen (Karenzzeit läuft)
			++columnIndex;

			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getAusnahmegenehmigungenInsgesamt(), getCollStyle(row, columnIndex));
			++columnIndex;

			BCsPoiReportUtils.createValueCell(row, columnIndex, haendler.getLwRichtlinieErfuellt(), getCollStyle(row, columnIndex));
		}

		// The Excel file contains calculated cells (with Excel expressions). The last calculated values are cached and saved in the Excel file by default.
		// When we fill some fields in Excel that are used by the calculated cells, it has no influence on the calculated fields by default. They are not recalculated automatically.
		// There are two ways how to ensure their recalculation - force recalculation of the cached values before we save the Excel file into the database.
		// Or force the values will be recalculated when anybody opens the Excel file.
		// To be sure we do both of these options. See the following two lines.
		// Used information source: https://poi.apache.org/components/spreadsheet/eval.html  (paragraph "Recalculation of Formulas")
		workbook.getCreationHelper().createFormulaEvaluator().evaluateAll();
		workbook.setForceFormulaRecalculation(true);

		return workbook;
	}
}