package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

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
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsProvider}
 * </p>
 * <p>
 * Description: External profleets provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.05.2018 11:38
 */
@Service
public class BCcExternalProfleetsProvider extends BCcExternalCommonProvider implements BCiExternalProfleetsProvider {

	@Autowired
	private BCiExternalProfleetsExportProvider exportProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "PFAP";
		case CITROEN:
			return "PFAC";
		case DS:
			return "PFAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.PROFLEETS
		};
	}

	@Override
	public void importExternalData(
			BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method getSupportedDataExportTypes not yet implemented.");
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser, BCnExternalSystemDataExportType aDataExportType, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method getSupportedDataExportTypes not yet implemented.");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser) {

		if (!BCcExternalProfleetsConfiguration.isProfleetDataExportEnabled()) {
			return;
		}

		BCnExternalSystemDataExportType exportType = BCnExternalSystemDataExportType.PROFLEETS;

		Throwable t = null;
		BCiExternalExportResult peugeotExportResult = null;
		BCiExternalExportResult citroenExternalExportResult = null;
		BCiExternalExportResult dsExternalExportResult = null;

		long startMillis = System.currentTimeMillis();
		try {
			peugeotExportResult = exportProvider.exportData(
					aSessionUser,
					BCnMandant.PEUGEOT,
					this::logExternalSystemOperation,
					getExternalSystemId(BCnMandant.PEUGEOT),
					exportType);
			citroenExternalExportResult = exportProvider.exportData(
					aSessionUser,
					BCnMandant.CITROEN,
					this::logExternalSystemOperation,
					getExternalSystemId(BCnMandant.CITROEN),
					exportType);
			dsExternalExportResult = exportProvider.exportData(
					aSessionUser,
					BCnMandant.DS,
					this::logExternalSystemOperation,
					getExternalSystemId(BCnMandant.DS),
					exportType);
		}
		catch (Throwable e) {
			t = e;
			throw new BCxInvalidDataException("Data export failed! See inner exception for details...", e);
		}
		finally {
			String[] lns = {};
			long endMillis = System.currentTimeMillis();
			String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
			sendNotificationEmail(
					"PROFLEET EXPORT",
					aSessionUser.getUserDisplayName(),
					null,
					t,
					peugeotExportResult != null ? peugeotExportResult.getEntryCount() : 0,
					citroenExternalExportResult != null ? citroenExternalExportResult.getEntryCount() : 0,
					dsExternalExportResult != null ? dsExternalExportResult.getEntryCount() : 0,
					lns,
					lns,
					lns,
					StringUtils.EMPTY,
					operationDuration,
					t != null);
		}
	}

	@Override
	public void uploadExportedDataToExternalSystem(BCiSessionUser aSessionUser) {

		if (!BCcExternalProfleetsConfiguration.isSftpExportEnabled()) {
			return;
		}

		Throwable t = null;

		long startMillis = System.currentTimeMillis();
		try {
			exportProvider.uploadExportedDataToExternalSystem();
		}
		catch (Throwable e) {
			t = e;
			throw new BCxInvalidDataException("Sending of the exported data to external system failed! See inner exception for details...", e);
		}
		finally {
			String[] lns = {};
			long endMillis = System.currentTimeMillis();
			String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
			sendNotificationEmail(
					"PROFLEET EXPORT - SENDING EXPORTED FILE TO EXTERNAL SYSTEM",
					aSessionUser.getUserDisplayName(),
					null,
					t,
					0,
					0,
					0,
					lns,
					lns,
					lns,
					StringUtils.EMPTY,
					operationDuration,
					t != null);
		}

	}

}
