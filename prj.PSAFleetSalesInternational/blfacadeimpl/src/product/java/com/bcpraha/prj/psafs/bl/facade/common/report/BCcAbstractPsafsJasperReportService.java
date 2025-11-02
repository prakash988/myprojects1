package com.bcpraha.prj.psafs.bl.facade.common.report;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.HtmlExporter;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleHtmlExporterOutput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleWriterExporterOutput;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.io.BCiResourceLoader;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.common.util.report.jasper.BCcAbstractJasperReportService;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcAbstractPsafsJasperReportService}
 * </p>
 * <p>
 * Description: Abstract report service implementation handling report generation and storing of
 * documents into the database.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 464 $
 * @date 13.5.2013 17:41:41
 */
public abstract class BCcAbstractPsafsJasperReportService<T extends BCiOutputDataObject> extends BCcAbstractJasperReportService<T> {

	@Autowired
	private BCiResourceLoader resourceLoader;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Override
	protected BCiDocumentOTO createDocumentDescriptor(byte[] aDocumentData, BCiReportDataCommand<T> aReportDataCommand) {

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentData(aDocumentData);
		documentOTO.setDocumentExtension(getFileExtension());
		documentOTO.setDocumentName(getReportName(aReportDataCommand));

		return documentOTO;
	}

	@Override
	protected byte[] generateReportData(
			InputStream aReportStream,
			Map<String, Object> aReportParameters,
			final BCiReportDataCommand<T> aReportDataCommand) {

		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		try {

			ArrayList<Object> arrayList = new ArrayList<>();
			arrayList.add(aReportDataCommand.getData());

			JasperPrint jasperPrint = JasperFillManager.fillReport(aReportStream, aReportParameters, new JRBeanCollectionDataSource(arrayList));
			BCiExportCommand exportCommand = getReportDescriptor().getExportCommand();

			exportCommand.export(jasperPrint, baos);

			byte[] result = baos.toByteArray();
			return result;
		}
		catch (JRException e) {
			throw new RuntimeException(e);
		}
		finally {
			BCsStreamUtils.closeStream(baos);
		}
	}

	@Override
	protected Map<String, Object> initializeReportParameters() {
		Map<String, Object> parameters = super.initializeReportParameters();
		parameters.put(JRParameter.REPORT_LOCALE, BCsLocaleContextHolder.getLocale());
		return parameters;
	}

	/**
	 * @return name of report jasper file
	 */
	protected abstract String getReportTemplateFileName();

	/**
	 * @return report type. Set to PDF by default.
	 */
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.PDF;
	}

	/**
	 * @return file extension
	 */
	protected String getFileExtension() {
		return this.getReportDescriptor().getFileExtension();
	}

	/**
	 * @param aDataCommand data command
	 * @return report name
	 */
	protected abstract String getReportName(BCiReportDataCommand<T> aDataCommand);

	@Override
	protected Locale getLocale() {
		return getSessionUser().getCurrentLocale();
	}

	@Override
	protected TimeZone getTimeZone() {
		return getSessionUser().getCurrentTimeZone();
	}

	@Override
	protected InputStream loadReportAsAstream() {
		try {
			return this.resourceLoader.getResourceAsStream("classpath:" + this.getSubreportDirectory() + this.getReportTemplateFileName());
		}
		catch (IOException e) {
			throw new IllegalArgumentException(e);
		}
	}

	private BCiSessionUser getSessionUser() {
		return sessionCoreService.getSessionUser();
	}

	protected final BCiResourceLoader getResourceLoader() {
		return resourceLoader;
	}

	protected interface BCiExportCommand {
		void export(JasperPrint aJP, OutputStream aOS) throws JRException;
	}

	/**
	 * Predefined report descriptors.
	 */
	protected enum BCnReportDescriptor {

		PDF("pdf", JasperExportManager::exportReportToPdfStream),
		XLSX("xlsx", (aJP, aOS) -> {
			JRXlsxExporter exporter = new JRXlsxExporter();
			exporter.setExporterInput(new SimpleExporterInput(aJP));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			exporter.exportReport();
		}),
		CSV("csv", (aJP, aOS) -> {
			JRCsvExporter exporter = new JRCsvExporter();
			exporter.setExporterInput(new SimpleExporterInput(aJP));
			exporter.setExporterOutput(new SimpleWriterExporterOutput(aOS));
			exporter.exportReport();
		}),
		HTML("html", (aJP, aOS) -> {
			HtmlExporter exporter = new HtmlExporter();
			exporter.setExporterInput(new SimpleExporterInput(aJP));
			exporter.setExporterOutput(new SimpleHtmlExporterOutput(aOS));
			exporter.exportReport();
		}),
		DOCX("docx", (aJP, aOS) -> {
			JRDocxExporter exporter = new JRDocxExporter();
			exporter.setExporterInput(new SimpleExporterInput(aJP));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			exporter.exportReport();
		});

		private final String fileExtension;
		private final BCiExportCommand exportCommand;

		BCnReportDescriptor(String aFileExtension, BCiExportCommand aExportCommand) {
			fileExtension = aFileExtension;
			exportCommand = aExportCommand;
		}

		private String getFileExtension() {
			return fileExtension;
		}

		public BCiExportCommand getExportCommand() {
			return exportCommand;
		}

	}
}
