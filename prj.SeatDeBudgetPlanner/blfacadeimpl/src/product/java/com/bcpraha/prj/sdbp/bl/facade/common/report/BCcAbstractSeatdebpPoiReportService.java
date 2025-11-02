package com.bcpraha.prj.sdbp.bl.facade.common.report;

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
 * Title: {@link BCcAbstractSeatdebpPoiReportService}
 * </p>
 * <p>
 * Description: Seatdesc POI report service abstract implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Mar 11, 2015 9:33:34 AM
 */
public abstract class BCcAbstractSeatdebpPoiReportService<T extends BCiOutputDataObject> implements BCiCommonReportService<T> {

	@Override
	public BCiDocumentOTO generate(BCiReportDataCommand<T> aReportDataCommand) {

		Workbook workbook = null;
		try {

			String reportTemplateFileName = getReportTemplateFilePath();
			if (StringUtils.isNotEmpty(reportTemplateFileName)) {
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

			BCiReportDataCommand<T> cmd = new BCcCachedReportDataCommand<>(aReportDataCommand);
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
		finally {
			BCsStreamUtils.closeStream(workbook);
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

	protected abstract String getReportName(BCiReportDataCommand<T> aDataCommand);

	protected enum BCnReportDescriptor {

		XLS("xls", HSSFWorkbook.class),
		XLSX("xlsx", XSSFWorkbook.class),
		XLSM("xlsm", XSSFWorkbook.class);

		private final String fileExtension;
		private final Class<? extends Workbook> workbookImplClass;

		/**
		 * Constructs {@link BCcAbstractSeatdebpPoiReportService.BCnReportDescriptor}
		 *
		 * @param aFileExtension File extension
		 * @param aWorkbookImplClass Workbook impl. class
		 */
		BCnReportDescriptor(String aFileExtension, Class<? extends Workbook> aWorkbookImplClass) {
			fileExtension = aFileExtension;
			workbookImplClass = aWorkbookImplClass;
		}

		private Workbook createWorkbook()
				throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
			return workbookImplClass.getConstructor().newInstance();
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
		 *
		 * @param aReportDataCommand Report data command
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
