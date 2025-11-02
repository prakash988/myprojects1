package com.bcpraha.prj.psafs.bl.facade.common.report;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.HtmlExporter;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.Exporter;
import net.sf.jasperreports.export.ExporterInput;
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
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.io.BCiResourceLoader;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.common.util.report.jasper.BCcAbstractJasperReportService;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSession;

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
	private BCiSession session;

	@Autowired
	private BCiResourceLoader resourceLoader;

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

			Exporter<?, ?, ?, ?> exporter = getExporterDescriptor().createExporterInstance(jasperPrint, baos);
			exporter.exportReport();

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
		parameters.put(JRParameter.REPORT_LOCALE, LocaleContextHolder.getLocale());
		return parameters;
	}

	/**
	 * @return name of report jasper file
	 */
	protected abstract String getReportTemplateFileName();

	/**
	 * @return exporter type. Set to PDF by default.
	 */
	protected BCnReportExporterDescriptor getExporterDescriptor() {
		return BCnReportExporterDescriptor.PDF;
	}

	/**
	 * @return file extension
	 */
	protected String getFileExtension() {
		return this.getExporterDescriptor().getFileExtension();
	}

	/**
	 * @param aDataCommand data command
	 * @return report name
	 */
	protected abstract String getReportName(BCiReportDataCommand<T> aDataCommand);

	@Override
	protected Locale getLocale() {
		return this.session.getSessionUser().getCurrentLocale();
	}

	@Override
	protected TimeZone getTimeZone() {
		return this.session.getSessionUser().getCurrentTimeZone();
	}

	/**
	 * Resolve directory path for current user mandant
	 *
	 * @param aDirectoryPath base directory path
	 * @return mandant dependent directory path
	 */
	protected String resolveMandantDirectory(String aDirectoryPath) {
		BCnMandant mandant = this.session.getSessionUser().getCurrentMandant();
		String mandantDirectoryName;
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			mandantDirectoryName = "peugeot";
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			mandantDirectoryName = "citroen";
		}
		else if (BCnMandant.DS.equals(mandant)) {
			mandantDirectoryName = "ds";
		}
		else {
			throw new BCxInvalidDataException("Invalid mandant");
		}

		String path = aDirectoryPath == null ? "" : aDirectoryPath;
		return path + mandantDirectoryName + "/";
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

	/**
	 * Predefined exporter descriptors.
	 */
	protected enum BCnReportExporterDescriptor {

		PDF("pdf", aOS -> {
			JRPdfExporter exporter = new JRPdfExporter();
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			return exporter;
		}), XLSX("xlsx", aOS -> {
			JRXlsxExporter exporter = new JRXlsxExporter();
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			return exporter;
		}), XLS("xls", aOS -> {
			JRXlsExporter exporter = new JRXlsExporter();
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			return exporter;
		}), CSV("csv", aOS -> {
			JRCsvExporter exporter = new JRCsvExporter();
			exporter.setExporterOutput(new SimpleWriterExporterOutput(aOS));
			return exporter;
		}), HTML("html", aOS -> {
			HtmlExporter exporter = new HtmlExporter();
			exporter.setExporterOutput(new SimpleHtmlExporterOutput(aOS));
			return exporter;
		}), DOCX("docx", aOS -> {
			JRDocxExporter exporter = new JRDocxExporter();
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(aOS));
			return exporter;
		});

		private final String fileExtension;
		private final BCiExporterCreateCommand createCommand;

		BCnReportExporterDescriptor(String aFileExtension, BCiExporterCreateCommand aCreateCommand) {
			fileExtension = aFileExtension;
			createCommand = aCreateCommand;
		}

		private String getFileExtension() {
			return fileExtension;
		}

		private Exporter<?, ?, ?, ?> createExporterInstance(JasperPrint aJP, OutputStream aOS) {
			Exporter<ExporterInput, ?, ?, ?> exporter = createCommand.createExporter(aOS);
			exporter.setExporterInput(new SimpleExporterInput(aJP));
			return exporter;
		}

		private interface BCiExporterCreateCommand {
			Exporter<ExporterInput, ?, ?, ?> createExporter(OutputStream aOS);
		}
	}
}
