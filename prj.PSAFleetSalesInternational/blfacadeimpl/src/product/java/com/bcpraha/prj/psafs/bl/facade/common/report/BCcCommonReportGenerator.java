package com.bcpraha.prj.psafs.bl.facade.common.report;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCommonReportGenerator}
 * </p>
 * <p>
 * Description: The common report generator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 14:27
 */
public abstract class BCcCommonReportGenerator<T> {

	@Autowired
	private BCiPsafsDataReportExecutor dataReportExecutor;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	/**
	 * @return the dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the data report executor
	 */
	protected final BCiPsafsDataReportExecutor getDataReportExecutor() {
		return dataReportExecutor;
	}

	protected BCcDataId generatePdfReport(String aDocumentName, List<BCcDataId> aPdfDocumentIList, T aContext) {
		BCcDataId documentId = transactionalConcurrencyMediator.execute(
				() -> processPdfReport(aDocumentName, aPdfDocumentIList, aContext),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Report generation - insert document");
		return documentId;
	}

	protected Set<String> resolveSupportedReportLanguageCodeSet(
			String aTemplateMarketCode,
			Set<String> aAvailableLanguageCodeSet,
			List<BCiCommonLocalizedReportService<?>> aLocalizedReportServiceList) {

		Set<String> supportedReportLanguageCodeSet = new HashSet<>(aAvailableLanguageCodeSet);

		for (BCiCommonLocalizedReportService<?> localizedReportService : aLocalizedReportServiceList) {
			Set<String> supportedTemplateLanguageCodeSet = localizedReportService.getSupportedTemplateLanguageCodeSet(
					aTemplateMarketCode,
					true,
					aAvailableLanguageCodeSet);

			supportedReportLanguageCodeSet.retainAll(supportedTemplateLanguageCodeSet);
		}

		return supportedReportLanguageCodeSet;
	}

	protected BCcLanguageEO resolveDefaultLanguage() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcLanguageEO languageEO = systemDAO.findLanguageByIso2Code("en");
		return languageEO;
	}

	protected BCcLanguageEO resolveSessionLanguage(BCiSessionUser aSessionUser) {

		Locale currentLocale = aSessionUser.getCurrentLocale();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcLanguageEO languageEO = systemDAO.findLanguageByIso2Code(currentLocale.getLanguage());
		return languageEO;
	}

	protected Locale resolveReportFormattingLocale(BCcMarketEO aMarketEO, BCcLanguageEO aReportLanguageEO) {

		if (aMarketEO == null) {
			return BCsCommonConsts.DEFAULT_FORMATTING_LOCALE;
		}

		BCcLanguageEO preferredLanguageEO = aMarketEO.getPreferredLanguage();
		if (BCsObjectUtils.objectsEqual(preferredLanguageEO, aReportLanguageEO)) {
			Locale locale = BCsCommonDaoUtils.resolveLocale(preferredLanguageEO);
			return locale;
		}

		return BCsCommonConsts.DEFAULT_FORMATTING_LOCALE;
	}

	private BCcDataId processPdfReport(String aDocumentName, List<BCcDataId> aPdfDocumentIList, T aContext) {

		if (aPdfDocumentIList.isEmpty()) {
			return null;
		}

		if (aPdfDocumentIList.size() == 1) {
			BCcDataId documentId = aPdfDocumentIList.get(0);
			if (isDocumentPostProcessingRequired()) {
				BCiDocumentOTO documentOTO = documentTOResolver.getDocument(documentId);
				byte[] bytes = postProcessPdfDocument(documentOTO.getDocumentData(), aContext);
				((BCigdDocumentOTO) documentOTO).setDocumentData(bytes);
				((BCigdDocumentOTO) documentOTO).setDocumentName(aDocumentName);
				BCiDocumentITO documentForInsertITO = BCsFileUtils.createDocumentForInsert(documentOTO);

				documentTOResolver.updateDocument(documentId, documentForInsertITO);
			}
			else {
				BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();
				BCcDocumentEO documentEO = resourceDAO.getDocument(documentId);
				documentEO.setDocumentName(aDocumentName);
			}

			return documentId;
		}

		PDFMergerUtility mergedDoc = new PDFMergerUtility();
		for (BCcDataId documentId : aPdfDocumentIList) {
			BCiDocumentOTO documentOTO = documentTOResolver.getDocument(documentId);
			byte[] binaryData = documentOTO.getDocumentData();
			mergedDoc.addSource(new ByteArrayInputStream(binaryData));
		}

		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		mergedDoc.setDestinationStream(byteArrayOutputStream);
		byte[] newByteArray;
		try {
			mergedDoc.mergeDocuments(MemoryUsageSetting.setupTempFileOnly());
			newByteArray = byteArrayOutputStream.toByteArray();
		}
		catch (IOException ex) {
			throw new IllegalStateException("Error in merging PDF documents!", ex);
		}

		if (isDocumentPostProcessingRequired()) {
			newByteArray = postProcessPdfDocument(newByteArray, aContext);
		}

		BCigdDocumentOTO newDocumentOTO = new BCcgdDocumentOTO();
		newDocumentOTO.setDocumentData(newByteArray);
		newDocumentOTO.setDocumentExtension("pdf");
		newDocumentOTO.setDocumentName(aDocumentName);

		BCiDocumentITO documentForInsertITO = BCsFileUtils.createDocumentForInsert(newDocumentOTO);
		BCcDataId documentId = documentTOResolver.uploadDocument(documentForInsertITO);

		return documentId;
	}

	protected boolean isDocumentPostProcessingRequired() {
		return false;
	}

	protected void postProcessPdfDocument(PDDocument aDocument, T aContext) throws IOException {
		throw new UnsupportedOperationException();
	}

	private byte[] postProcessPdfDocument(byte[] aByteArray, T aContext) {

		byte[] newByteArray;
		try {
			PDDocument doc = PDDocument.load(aByteArray);
			postProcessPdfDocument(doc, aContext);

			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			doc.save(byteArrayOutputStream);
			newByteArray = byteArrayOutputStream.toByteArray();
		}
		catch (IOException ex) {
			throw new IllegalStateException("PDF post processing error!", ex);
		}

		return newByteArray;
	}

}
