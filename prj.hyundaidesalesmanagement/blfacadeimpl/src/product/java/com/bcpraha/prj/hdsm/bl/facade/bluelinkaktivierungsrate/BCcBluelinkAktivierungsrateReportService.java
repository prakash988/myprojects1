package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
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
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateReportService}
 * </p>
 * <p>
 * Description: Generates BluelinkAktivierungsrate Report excel
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */
public abstract class BCcBluelinkAktivierungsrateReportService {

	@Autowired
	protected BCiRetailForecastDAO retailForecastDAO;

	abstract String getPlaceholderDatum();

	abstract String getPlaceholderDatumErstellt();

	abstract String getReportName();

	abstract String getReportExtension();

	abstract int getReportSheetStartDataRowIndex();

	abstract int getReportNodeTypeColIndex();
	abstract int getReportNodeTypeObjectIndex();

	public BCiDocumentOTO generate(BCiReportDataCommand<BCiBluelinkAktivierungsrateReportOTO> aReportDataCommand) {
		try {
			Workbook workbook;

			// get data
			BCiBluelinkAktivierungsrateReportOTO reportData = aReportDataCommand.getData();
			// get template
			BCiDocumentOTO reportSablone = getReportTemplateDokument();
			if (reportSablone == null)
				return null;
			// create workbook
			try (
					InputStream is = new ByteArrayInputStream(reportSablone.getDocumentData());
					ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
				workbook = WorkbookFactory.create(bais);

			}

			Workbook reportWorkbook = fillTemplateWorkbook(workbook, reportData);

			try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
				try {
					reportWorkbook.write(baos);

					BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
					documentOTO.setDocumentData(baos.toByteArray());
					documentOTO.setDocumentExtension(getReportExtension());
					DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
					String dfDatum = dateFormat.format(Calendar.getInstance().getTime());
					documentOTO.setDocumentName(String.format("%1$s_%2$s", getReportName(), dfDatum));

					reportWorkbook.close();
					baos.flush();
					baos.close();

					//Require for automated test , do not delete.
					//FileUtils.writeByteArrayToFile(new File(getReportName()+"."+REPORT_EXTENSION), documentOTO.getDocumentData());

					return documentOTO;
				}
				catch (Exception e) {
					e.printStackTrace();
					baos.flush();
					baos.close();
				}

			}

		}
		catch (IOException e) {
			String msg = String.format("Fehler beim Generieren des %1$s", getReportName());
			throw localizableException(msg, BCnMessageType.ERROR);
		}
		return null;
	}

	protected BCiDocumentOTO getReportTemplateDokument() {

		return resolveDocumentOto(retailForecastDAO.getTemplateByProgramCode(BCnReportSchabloneProgramCode.BLUELINK_REPORT.getItemCode()));

	}

	public BCiDocumentOTO resolveDocumentOto(BCcDokumentEO aDocumentEntity) {
		if (aDocumentEntity == null) {
			return null;
		}

		// replace all white spaces by underscore character
		String dokName = aDocumentEntity.getDokName();
		if (dokName != null) {
			dokName = dokName.replaceAll("\\s", "_");
		}

		BCigdDocumentOTO result = new BCcgdDocumentOTO();
		result.setDocumentData(aDocumentEntity.getDokDatei());
		result.setDocumentExtension(aDocumentEntity.getErweiterung());
		result.setDocumentName(dokName);

		return result;
	}

	protected CellStyle getCollStyle(Row aRow, int aColumnIndex) {
		return aRow.getCell(aColumnIndex) != null ? aRow.getCell(aColumnIndex).getCellStyle() : null;
	}

	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiBluelinkAktivierungsrateReportOTO aReportData) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		aWorkbook = fillSheet(aWorkbook, aReportData);

		BCsPoiReportUtils.setCreator(aWorkbook);

		return aWorkbook;
	}

	protected Workbook fillSheet(Workbook aWorkbook, BCiBluelinkAktivierungsrateReportOTO aReportData) {

		boolean isHaendler = aReportData.getIdHaendler() != null;
		// header
		aWorkbook = this.fillHeader(aWorkbook, aReportData, isHaendler);

		aWorkbook = this.fillRows(
				aWorkbook,
				aReportData.getBluelinkAktivierungsrateReportData(),
				isHaendler);

		return aWorkbook;
	}

	protected Workbook fillRows(Workbook aWorkbook, List<Object[]> aReportData, boolean aIstHaendler) {
		Sheet sheet = aWorkbook.getSheetAt(0);
		int rowIndex = getReportSheetStartDataRowIndex();
		try {
			for (Object[] rowData : aReportData) {
				var row = sheet.getRow(rowIndex);
				if (row == null)
					row = sheet.createRow(rowIndex);
				CellStyle cellStyle = aWorkbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.LEFT);
				CellStyle hiddenCellStyle = aWorkbook.createCellStyle();
				hiddenCellStyle.setHidden(true);
				for (int COL_INDEX = 0; COL_INDEX < rowData.length; COL_INDEX++) {
					if (COL_INDEX == getReportNodeTypeObjectIndex()) // enum for cell color (placed in col AZ)
						BCsPoiReportUtils.createValueCell(row, getReportNodeTypeColIndex(), rowData[COL_INDEX], hiddenCellStyle);
					else
						BCsPoiReportUtils.createValueCell(row, COL_INDEX, rowData[COL_INDEX], cellStyle);
				}
				rowIndex++;
			}
		}
		catch (Exception e) {
			throw new IllegalStateException("Error while processing data: " + e.getMessage());
		}

		return aWorkbook;
	}

	protected Workbook fillHeader(Workbook aWorkbook, BCiBluelinkAktivierungsrateReportOTO aReportData, boolean aIsHaendler) {
		Sheet sheet = aWorkbook.getSheetAt(0);
		int rowIndex = 1;
		int colIndex = 0;
		// ==========================
		// Replace placeholders
		// ==========================
		for (Row row : sheet) {
			colIndex = 0;
			for (Cell cell : row) {
				if (CellType.STRING == cell.getCellType()) {

					if (cell.getStringCellValue().contains(getPlaceholderDatum())) {
						String stringDate = BCsCommonUtils.formatShortDate(
								Calendar.getInstance().getTime(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(getPlaceholderDatum(), stringDate);
						cell.setCellValue(newCellValue);
					}

					if (cell.getStringCellValue().contains(getPlaceholderDatumErstellt())) {
						String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
								//aReportData.getReportErstellt(),
								new Date(),
								BCsCommonConsts.DEFAULT_TIME_ZONE,
								BCsCommonConsts.DEFAULT_LOCALE);
						String newCellValue = cell.getStringCellValue().replace(getPlaceholderDatumErstellt(), calculationDatumAsString);
						cell.setCellValue(newCellValue);
					}

				}

				colIndex++;
			}
			rowIndex++;
			if (rowIndex > getReportSheetStartDataRowIndex()) {
				break;
			}
		}
		return aWorkbook;
	}

}
