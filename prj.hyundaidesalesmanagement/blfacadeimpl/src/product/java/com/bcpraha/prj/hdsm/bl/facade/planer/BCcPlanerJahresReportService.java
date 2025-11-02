package com.bcpraha.prj.hdsm.bl.facade.planer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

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
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.bl.core.system.reportschablone.BCiReportSchabloneCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCcVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerJahresReportItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCigdPlanerJahresReportOTO;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;

/**
 * <p>
 * Title: {@link BCcPlanerJahresReportService}
 * </p>
 * <p>
 * Description: BCcPlanerJahresReportService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/1/2020 12:17 PM
 */
@Service
public class BCcPlanerJahresReportService implements BCiCommonReportService<BCigdPlanerJahresReportOTO> {

	@Autowired
	private BCiReportSchabloneCore reportSchabloneCore;

	public static final byte REPORT_RESULT_TEST_STOP = -1;
	public static final byte REPORT_RESULT_UNGUELTIG = 1;
	public static final byte REPORT_RESULT_GUELTIG_KARENZZEIT_OR_AUSNAHMEGENHMIGUNG = 0;
	public static final Integer REPORT_RESULT_UNGUELTIG_I = 1;
	public static final Integer REPORT_RESULT_GUELTIG_KARENZZEIT_OR_AUSNAHMEGENHMIGUNG_I = 0;

	private static final String PLACEHOLDER_YEAR = "#YEAR#";  // replace by e.g. 2020
	private static final String PLACEHOLDER_DATUM_ERSTELLT = "#DATUM_ERSTELLT#";  // replace by e.g. 31.05.2020 07:59:09
	private static final String PLACEHOLDER_DATUM_DATENSTAND = "#DATUM_DATENSTAND#";  // replace by e.g. 31.05.2020 07:59:09


	private static final String REPORT_LW_VFW_SHEET_NAME = "LW & VFW #YEAR#";
	private static final String REPORT_NAME = "PlanerJahresReport";
	private static final String REPORT_EXTENSION = "xlsx";

	private int REPORT_SHEET_LW_INDEX = 0;
	private int REPORT_SHEET_VFW_INDEX = 1;
	private int REPORT_SHEET_VFW_FILLIALEN_INDEX = 2;
	private int REPORT_SHEET_ALL_INDEX = 3;
	private int REPORT_SHEET_FBCVFW_INDEX = 4;
	private int REPORT_SHEET_START_DATA_ROW_INDEX = 6;
	private int REPORT_FIRST_DAY_COLUMN_INDEX = 19;

	private int DISTRIKT_INDEX = 0;
	private int REGION_INDEX = 1;
	private int HAUPT_HAENDLER_NUMMER_INDEX = 2;
	private int HAUPT_HAENDLER_NAME_INDEX = 3;
	private int HAENDLER_NUMMER_INDEX = 2;
	private int HAENDLER_NAME_INDEX = 3;
	private int HAENDLER_GRUPPE_INDEX = 4;
	private int HAENDLER_ORT_INDEX = 5;

	public BCiDocumentOTO generate(final BCigdPlanerJahresReportOTO aReportData) {

		// get template
		BCcReportSchabloneEO reportSchabloneEO = this.reportSchabloneCore.getReportSchabloneEO(BCnReportSchabloneProgramCode.PLANER_JAHRESREPORT);

		if (reportSchabloneEO == null || aReportData == null)
			return null;

		try {
			Workbook workbook;

			// create workbook
			try (InputStream is = new ByteArrayInputStream(reportSchabloneEO.getDokument().getDokDatei());
					ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
				workbook = WorkbookFactory.create(bais);
				// Check a possibility to use SXSSFWorkbook here
				// workbook = new SXSSFWorkbook(this.getWindowSize()); // It says how big is the are where you can move
			}

			// fill template
			Workbook reportWorkbook = fillTemplateWorkbook(workbook, aReportData);

			// create documentOTO and write woorkbook
			try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
				reportWorkbook.write(baos);

				BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
				documentOTO.setDocumentData(baos.toByteArray());
				documentOTO.setDocumentExtension(REPORT_EXTENSION);
				DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
				String dfDatum = dateFormat.format(Calendar.getInstance().getTime());
				documentOTO.setDocumentName(String.format("%1$s_%2$s", REPORT_NAME, dfDatum));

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
			throw localizableException("Fehler beim Generieren des Planer Jahres Report.", BCnMessageType.ERROR);
		}
	}

	public boolean getIstVfwFillialenSuportedForReportYear(int aJahr) {

		if (BCcVfwFillialenPlanerFacade.DisableFilialenPlanner)
			return false;

		if (aJahr < 2022)
			return false;

		return true;
	}

	private Workbook fillTemplateWorkbook(Workbook aWorkbook, BCigdPlanerJahresReportOTO aReportData) {

		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}
		boolean istVfwFillialenSuported = getIstVfwFillialenSuportedForReportYear(aReportData.getJahr());

		aWorkbook = fillSheet(aWorkbook, aReportData, REPORT_SHEET_LW_INDEX);
		aWorkbook = fillSheet(aWorkbook, aReportData, REPORT_SHEET_VFW_INDEX);
		aWorkbook = fillSheet(aWorkbook, aReportData, REPORT_SHEET_ALL_INDEX);

		// fbc-vfw suported only 2021 year - if not 2021 not fill the sheet
		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		if (aReportData.getJahr() == 2021) {
			aWorkbook = fillSheet(aWorkbook, aReportData, REPORT_SHEET_FBCVFW_INDEX);
		}
		else {
			aWorkbook.removeSheetAt(REPORT_SHEET_FBCVFW_INDEX);
		}

		if (istVfwFillialenSuported)
			aWorkbook = fillSheet(aWorkbook, aReportData, REPORT_SHEET_VFW_FILLIALEN_INDEX);
		else
			aWorkbook.removeSheetAt(REPORT_SHEET_VFW_FILLIALEN_INDEX);

		BCsPoiReportUtils.setCreator(aWorkbook);

		return aWorkbook;
	}

	private Workbook fillSheet(Workbook aWorkbook, BCigdPlanerJahresReportOTO aReportData, int aSheetIndex) {

		// sheet name
		this.updateSheetName(aWorkbook, aSheetIndex, aReportData);
		// header
		aWorkbook = this.fillHeader(aWorkbook, aSheetIndex, aReportData);
		// rows
		aWorkbook = this.fillRows(aWorkbook, aReportData, aSheetIndex);

		// recalculate all formulas on sheet
		Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
		sheet.getWorkbook().getCreationHelper().createFormulaEvaluator().evaluateAll();

		return aWorkbook;
	}

	private Workbook fillRows(Workbook aWorkbook, BCigdPlanerJahresReportOTO aReportData, int aSheetIndex) {
		Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);

		int rowIndex = REPORT_SHEET_START_DATA_ROW_INDEX;

		for (BCiPlanerJahresReportItemOTO rowData : aReportData.getReportItems()) {
			Row row = sheet.getRow(rowIndex);
			var istVfwFillialenSuported = getIstVfwFillialenSuportedForReportYear(aReportData.getJahr());
			// skip haendler where not exist businesscenter vetrag for FBC-VFW sheet
			if (aSheetIndex == REPORT_SHEET_FBCVFW_INDEX && !rowData.getHaendler().getExistVertragOfTypeBusinessCenter()) {
				continue;
			}

			BCsPoiReportUtils.createValueCell(
					row,
					DISTRIKT_INDEX,
					Integer.valueOf(rowData.getHaendler().getDistrikt()),
					getCollStyle(row, DISTRIKT_INDEX));
			BCsPoiReportUtils.createValueCell(row, REGION_INDEX, rowData.getHaendler().getRegion(), getCollStyle(row, REGION_INDEX));

			int indexPlusTwoIfVfwFillialen = 0;

			if (aSheetIndex == REPORT_SHEET_VFW_FILLIALEN_INDEX) {
				BCsPoiReportUtils.createValueCell(
						row,
						HAUPT_HAENDLER_NUMMER_INDEX,
						Integer.valueOf(rowData.getHaendler().getHauptHaendlerNummer()),
						getCollStyle(row, HAENDLER_NUMMER_INDEX));
				BCsPoiReportUtils.createValueCell(
						row,
						HAUPT_HAENDLER_NAME_INDEX,
						rowData.getHaendler().getHauptHaendlerName(),
						getCollStyle(row, HAENDLER_NAME_INDEX));

				indexPlusTwoIfVfwFillialen = 2;
			}

			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_NUMMER_INDEX + indexPlusTwoIfVfwFillialen,
					Integer.valueOf(rowData.getHaendler().getHaendlerNummer()),
					getCollStyle(row, HAENDLER_NUMMER_INDEX + indexPlusTwoIfVfwFillialen));
			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_NAME_INDEX + indexPlusTwoIfVfwFillialen,
					rowData.getHaendler().getHaendlerName(),
					getCollStyle(row, HAENDLER_NAME_INDEX + indexPlusTwoIfVfwFillialen));
			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_GRUPPE_INDEX + indexPlusTwoIfVfwFillialen,
					rowData.getHaendler().getHaendlerGruppe(),
					getCollStyle(row, HAENDLER_GRUPPE_INDEX + indexPlusTwoIfVfwFillialen));
			BCsPoiReportUtils.createValueCell(
					row,
					HAENDLER_ORT_INDEX + indexPlusTwoIfVfwFillialen,
					rowData.getHaendler().getOrt(),
					getCollStyle(row, HAENDLER_ORT_INDEX));

			if (aSheetIndex != REPORT_SHEET_ALL_INDEX) {
				byte[] result = aSheetIndex == REPORT_SHEET_LW_INDEX
						? rowData.getLwDataResult()
						: aSheetIndex == REPORT_SHEET_VFW_INDEX
								? rowData.getVfwDataResult()
								: aSheetIndex == REPORT_SHEET_FBCVFW_INDEX
										? rowData.getFbcDataResult()
										: rowData.getVfwFillialenDataResult();

				int resultColumnIndex = REPORT_FIRST_DAY_COLUMN_INDEX + indexPlusTwoIfVfwFillialen;
				int maxDayIndex = getMaxDayIndex(aReportData);

				if (result != null) {
					for (int i = 0; i < maxDayIndex; i++) {
						Integer value = result[i] == REPORT_RESULT_TEST_STOP
								? null
								: result[i] == REPORT_RESULT_GUELTIG_KARENZZEIT_OR_AUSNAHMEGENHMIGUNG
										? REPORT_RESULT_GUELTIG_KARENZZEIT_OR_AUSNAHMEGENHMIGUNG_I
										: REPORT_RESULT_UNGUELTIG_I;

						BCsPoiReportUtils.createValueCell(row, resultColumnIndex, value, getCollStyle(row, resultColumnIndex));
						resultColumnIndex++;
					}
				}
			}

			rowIndex = rowIndex + 1;
		}

		return aWorkbook;
	}

	private Integer getMaxDayIndex(BCigdPlanerJahresReportOTO aReportData) {
		int currentYear = Calendar.getInstance().get(Calendar.YEAR);

		if (aReportData.getJahr() == currentYear) {
			int dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR);
			return dayOfYear;
		}

		return 366;
	}

	private void updateSheetName(Workbook aWorkbook, int aSheetIndex, BCigdPlanerJahresReportOTO aReportData) {
		Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
		String sheetName = sheet.getSheetName();
		if(aSheetIndex == REPORT_SHEET_ALL_INDEX){
			if(!getIstVfwFillialenSuportedForReportYear(aReportData.getJahr())){
				sheetName = REPORT_LW_VFW_SHEET_NAME;
			}
		}
		if (sheetName.contains(PLACEHOLDER_YEAR)) {
			String jahrAsString = String.valueOf(aReportData.getJahr());
			String newSheetName = sheetName.replace(PLACEHOLDER_YEAR, jahrAsString);
			aWorkbook.setSheetName(aSheetIndex, newSheetName);
		}
	}

	private Workbook fillHeader(Workbook aWorkbook, int aSheetIndex, BCigdPlanerJahresReportOTO aReportData) {
		Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
		int rowIndex = 1;
		// ==========================
		// Replace placeholders
		// ==========================
		for (Row row : sheet) {
			for (Cell cell : row) {
				if (CellType.STRING == cell.getCellType()) {

					if (cell.getStringCellValue().contains(PLACEHOLDER_YEAR)) {
						String jahrAsString = String.valueOf(aReportData.getJahr());
						String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_YEAR, jahrAsString);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(PLACEHOLDER_DATUM_ERSTELLT)) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
								aReportData.getReportErstelltAm(),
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
				}
			}

			rowIndex++;

			if (rowIndex > 6) {
				break;
			}
		}

		return aWorkbook;
	}

	protected CellStyle getCollStyle(Row aRow, int aColumnIndex) {
		return aRow.getCell(aColumnIndex) != null ? aRow.getCell(aColumnIndex).getCellStyle() : null;
	}

	@Override
	public BCiDocumentOTO generate(BCiReportDataCommand<BCigdPlanerJahresReportOTO> aReportDataCommand) {

		return generate(aReportDataCommand.getData());
	}
}
