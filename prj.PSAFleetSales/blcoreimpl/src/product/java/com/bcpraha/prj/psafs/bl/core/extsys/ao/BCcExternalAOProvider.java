package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalAOProvider}
 * </p>
 * <p>
 * Description: External AO provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 14:10
 */
@Service
public class BCcExternalAOProvider extends BCcExternalCommonProvider implements BCiExternalAOProvider {

	@Autowired
	private BCiExternalAOImportProvider importProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "AOAP";
		case CITROEN:
			return "AOAC";
		case DS:
			return "AOAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		importExternalData(aSessionUser, BCnMandant.PEUGEOT);
		importExternalData(aSessionUser, BCnMandant.CITROEN);
		importExternalData(aSessionUser, BCnMandant.DS);
	}

	private void importExternalData(BCiSessionUser aSessionUser, BCnMandant aMandant) {

		Throwable t = null;
		BCiAOImportResult importResult = new BCcAOImportResult();
		long startMillis = System.currentTimeMillis();
		try {
			importProvider.importExternalData(aMandant, importResult);
			if (importResult.isImportDone()) {
				importProvider.afterImport(aSessionUser, aMandant);
			}
		}
		catch (Exception e) {
			t = e;
			throw new BCxInvalidDataException("Sending of the exported data to external system failed! See inner exception for details...", e);
		}
		finally {
			if (importResult.isImportDone()) {
				long endMillis = System.currentTimeMillis();
				String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
				sendNotificationEmail(
						aMandant,
						"AO IMPORT",
						aSessionUser.getUserDisplayName(),
						null,
						t,
						importResult.getCount(),
						importResult.getFailedLineInfoList().toArray(new String[0]),
						importResult.getViolationCollector().toString().replace("\n", "<br/>"),
						operationDuration,
						t != null);
			}
		}
	}

	@Override
	public void downloadExternalData(BCiSessionUser aSessionUser) {

		if (!BCcExternalAOConfiguration.isSftpEnabled()) {
			return;
		}

		Throwable t = null;
		List<String> fileNameList = null;

		long startMillis = System.currentTimeMillis();
		try {
			fileNameList = importProvider.downloadExternalData();
			if (fileNameList != null && !fileNameList.isEmpty()) {
				importProvider.afterDownload();
			}
		}
		catch (Exception e) {
			t = e;
			throw new BCxInvalidDataException("Sending of the exported data to external system failed! See inner exception for details...", e);
		}
		finally {
			if ((fileNameList != null && !fileNameList.isEmpty()) || t != null) {
				String[] lns = {};
				long endMillis = System.currentTimeMillis();
				String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);

				sendNotificationEmail(
						"AO IMPORT - DOWNLOAD EXTERNAL DATA",
						aSessionUser.getUserDisplayName(),
						null,
						t,
						0,
						0,
						0,
						lns,
						lns,
						lns,
						fileNameList == null ? StringUtils.EMPTY : String.join("<br/>", fileNameList),
						operationDuration,
						t != null);
			}
		}

	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser, BCnExternalSystemDataExportType aDataExportType, BCcProcessTask<BCcDataId> aProcessTask) {

		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

	private static class BCcAOImportResult implements BCiAOImportResult {

		private Integer count = 0;
		private final StringBuilder sb = new StringBuilder();
		private final List<String> failedLineInfoList = new ArrayList<>();
		private boolean importDone = false;

		/**
		 * @param aFileName file name
		 * @param aCount count
		 * @param aFailedLines failed lines
		 */
		@Override
		public void appendResult(String aFileName, int aCount, String[] aFailedLines) {

			if (aFailedLines != null && aFailedLines.length > 0) {
				failedLineInfoList.add("---" + aFileName + "---");
				failedLineInfoList.addAll(Arrays.asList(aFailedLines));
			}

			count += aCount;
		}

		@Override
		public boolean isImportDone() {
			return importDone;
		}

		@Override
		public void setImportDone(boolean aImportDone) {
			importDone = aImportDone;
		}

		/**
		 * @return count
		 */
		@Override
		public Integer getCount() {
			return count;
		}

		/**
		 * @return violations
		 */
		@Override
		public StringBuilder getViolationCollector() {
			return sb;
		}

		/**
		 * @return the failedLineInfoList
		 */
		@Override
		public List<String> getFailedLineInfoList() {
			return failedLineInfoList;
		}
	}
}
