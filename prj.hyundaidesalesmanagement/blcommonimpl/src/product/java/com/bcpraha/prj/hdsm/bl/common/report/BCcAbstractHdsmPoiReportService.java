package com.bcpraha.prj.hdsm.bl.common.report;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.common.util.report.BCiReportDataCommand;

/**
 * <p>
 * Title: {@link BCcAbstractHdsmPoiReportService}
 * </p>
 * <p>
 * Description: Hyundai POI report service abstract implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 3:31:44 PM
 */

public abstract class BCcAbstractHdsmPoiReportService<T extends BCiOutputDataObject> implements BCiCommonReportService<T> {

	public static final String FILE_NAME_DATE_FORMAT = "yyyyMMdd_HHmmss";

	@Override
	public BCiDocumentOTO generate(BCiReportDataCommand<T> aReportDataCommand) {

		try {

			Workbook workbook;

			BCiReportDataCommand<T> cmd = new BCcCachedReportDataCommand<>(aReportDataCommand);
			String reportTemplateFileName = getReportTemplateFilePath();
			BCiDocumentOTO templateDokument = getReportTemplateDokument(cmd.getData());

			if (templateDokument != null) {
				try (InputStream is = new ByteArrayInputStream(templateDokument.getDocumentData());
						ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
					workbook = WorkbookFactory.create(bais);
				}
			} else if (StringUtils.isNotEmpty(reportTemplateFileName)) {

				// Copy the template so we don't overwrite the original
				try (InputStream is = BCsStreamUtils.loadStream(null, reportTemplateFileName, true);
						ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
					workbook = WorkbookFactory.create(bais);
				}
			}
			else {
				// Or create an empty Workbook according to the provided file descriptor
				workbook = getReportDescriptor().createWorkbook();
			}

			Workbook reportWorkbook = fillTemplateWorkbook(workbook, cmd.getData());

			try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
				reportWorkbook.write(baos);
				BCiDocumentOTO documentOTO = createDocumentDescriptor(baos.toByteArray(), cmd);
				return documentOTO;
			}
		}
		catch (IOException | InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
			throw new IllegalArgumentException(e);
		}
	}

	protected BCiDocumentOTO createDocumentDescriptor(byte[] aDocumentData, BCiReportDataCommand<T> aReportDataCommand) {

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentData(aDocumentData);
		documentOTO.setDocumentExtension(getReportDescriptor().getFileExtension());
		documentOTO.setDocumentName(getReportName(aReportDataCommand));

		return documentOTO;
	}

	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSX;
	}

	protected abstract Workbook fillTemplateWorkbook(Workbook aTemplateWorkbook, T aReportData);

	protected abstract String getReportTemplateFilePath();

	protected abstract BCiDocumentOTO getReportTemplateDokument(T aReportData);

	protected abstract String getReportName(BCiReportDataCommand<T> aDataCommand);

	protected enum BCnReportDescriptor {

		XLS("xls", HSSFWorkbook.class), XLSX("xlsx", XSSFWorkbook.class);

		private final String fileExtension;
		private final Class<? extends Workbook> workbookImplClass;

		/**
		 * Constructs {@link BCcAbstractHdsmPoiReportService.BCnReportDescriptor}
		 */
		BCnReportDescriptor(String aFileExtension, Class<? extends Workbook> aWorkbookImplClass) {
			fileExtension = aFileExtension;
			workbookImplClass = aWorkbookImplClass;
		}

		private Workbook createWorkbook()
				throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
			return workbookImplClass.getDeclaredConstructor().newInstance();
		}

		private String getFileExtension() {
			return fileExtension;
		}
	}

	// A wrapper for the command providing caching functionality for the data in case it has to
	// be processed multiple times
	private static class BCcCachedReportDataCommand<T extends BCiOutputDataObject> implements BCiReportDataCommand<T> {

		private final BCiReportDataCommand<T> reportDataCommand;
		private T data = null;

		/**
		 * Constructs {@link BCcCachedReportDataCommand}
		 */
		BCcCachedReportDataCommand(BCiReportDataCommand<T> aReportDataCommand) {
			reportDataCommand = aReportDataCommand;
		}

		@Override
		public T getData() {
			if (data == null) {
				data = reportDataCommand.getData();
			}
			return data;
		}
	}
}
