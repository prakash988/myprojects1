package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate.job;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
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
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateFahrzeugBrowseExportReportService}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrateFahrzeugBrowseExportService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */
public abstract class BCcBluelinkAktivierungsrateFahrzeugBrowseExportReportService {
	@Autowired
	protected BCiRetailForecastDAO retailForecastDAO;

	public abstract String getReportName();

	public abstract String getReportExtension();

	public abstract int getReportStartDataRowIndex();

	public abstract int getRowIndexOfStandtageSeitFakturierung();

	public abstract Map<Integer, String> getReportColumnMap();

	public BCiDocumentOTO generate(BCiReportDataCommand<BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO> aReportDataCommand) {
		try {
			Workbook workbook;

			// get data
			BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO reportData = aReportDataCommand.getData();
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
					DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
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

		return resolveDocumentOto(retailForecastDAO.getTemplateByProgramCode(BCnReportSchabloneProgramCode.BLUELINK_FAHRZEUG_BROWSE_EXPORT.getItemCode()));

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

	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO aReportData) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		aWorkbook = fillSheet(aWorkbook, aReportData);

		BCsPoiReportUtils.setCreator(aWorkbook);

		return aWorkbook;
	}

	protected Workbook fillSheet(Workbook aWorkbook, BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO aReportData) {
		// rows
		return this.fillRows(aWorkbook, aReportData);
	}

	protected Workbook fillRows(Workbook aWorkbook, BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO aReportData) {
		Sheet sheet = aWorkbook.getSheetAt(0);
		aWorkbook.setSheetName(0, "Export");

		int rowIndex = getReportStartDataRowIndex();
		try {
			for (Object[] rowData : aReportData.getBluelinkAktivierungsrateFahrzeugeBrowseExportData()) {
				var row = sheet.getRow(rowIndex);
				if (row == null)
					row = sheet.createRow(rowIndex);

				//try {
				CellStyle cellStyle = aWorkbook.createCellStyle();
				cellStyle.setAlignment(HorizontalAlignment.LEFT);
				int COL_INDEX = 0;
				for (Map.Entry<Integer, String> column : this.getReportColumnMap().entrySet()) {
					if (aReportData.getHeader().containsValue(column.getValue())) {
						COL_INDEX = column.getKey();

						if (COL_INDEX == this.getRowIndexOfStandtageSeitFakturierung()) {
							DataFormat fmt = aWorkbook.createDataFormat();
							cellStyle.setDataFormat(fmt.getFormat("@"));
							CellStyle cellStyleSp = aWorkbook.createCellStyle();
							cellStyleSp.setAlignment(HorizontalAlignment.LEFT);
							if (rowData[COL_INDEX] != null && Integer.parseInt(rowData[COL_INDEX].toString()) >= 180) {

								cellStyleSp.setFillForegroundColor(IndexedColors.RED.getIndex());
								cellStyleSp.setFillPattern(FillPatternType.SOLID_FOREGROUND);

							}

							BCsPoiReportUtils.createValueCell(row, COL_INDEX, rowData[COL_INDEX], cellStyleSp);
						}
						else
							BCsPoiReportUtils.createValueCell(
									row,
									COL_INDEX,
									rowData[COL_INDEX] == null ? "" : rowData[COL_INDEX].toString(),
									cellStyle);
					}
				}
				rowIndex++;
//				}
//				catch (Exception e) {
//
//				}
			}

			for (Map.Entry<Integer, String> column : this.getReportColumnMap().entrySet()) {
				if (!aReportData.getHeader().containsValue(column.getValue())) {
					sheet.setColumnHidden(column.getKey(), true);
				}
			}

		}
		catch (Exception e) {
			throw new IllegalStateException("Error while processing data: " + e.getMessage());
		}

		return aWorkbook;
	}

}
