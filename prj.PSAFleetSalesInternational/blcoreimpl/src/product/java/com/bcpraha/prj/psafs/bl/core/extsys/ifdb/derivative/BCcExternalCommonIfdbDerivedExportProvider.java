package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FileUtils;
import org.hibernate.LockMode;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiCsvModifier;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbExportMetadata;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonIfdbDerivedExportProvider}
 * </p>
 * <p>
 * Description: External common ifdb derived export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 15:08
 */
public abstract class BCcExternalCommonIfdbDerivedExportProvider extends BCcExternalCommonExportProvider
		implements BCiExternalCommonIfdbDerivedExportProvider {

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand,
			Map<BCiExternalIfdbExportMetadata, File> aIfdbExportFileMap) {

		Set<BCnIfdbDataType> supportedIfdbDataTypeSet = getSupportedIfdbDataTypeSet();

		boolean relevantFileExist = aIfdbExportFileMap.keySet().stream().anyMatch(e -> supportedIfdbDataTypeSet.contains(e.getDataType()));
		if (!relevantFileExist) {
			return null;
		}

		String outputPath = getOutputPath();
		if (StringUtils.isEmpty(outputPath)) {
			return null;
		}

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExportType,
				0,
				null);

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(externalSystemLogId, LockMode.NONE);
		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				externalSystemLogEO.getExternalSystem().getExternalSystemId(),
				aMarketMandantId);

		if (externalSystemConfigurationEO == null || !externalSystemConfigurationEO.isExportProcessingSupported() || StringUtils.isEmpty(
				externalSystemConfigurationEO.getExportFileNamePattern())) {
			return null;
		}
		File file;
		try {
			file = exportData(
					externalSystemLogEO,
					getOutputPath(),
					externalSystemConfigurationEO.getExportFileNamePattern(),
					supportedIfdbDataTypeSet,
					aIfdbExportFileMap);
		}
		catch (IOException aE) {
			throw new RuntimeException("Export failed!", aE);
		}

		BCiDocumentOTO documentOTO = updateExternalSystemExportLog(
				externalSystemLogEO.getExternalSystemLogId(),
				file,
				0,
				"zip");

		BCcExternalDefaultExportResult exportResult = new BCcExternalDefaultExportResult(
				externalSystemLogEO.getExternalSystemLogId(),
				documentOTO,
				0);

		return exportResult;
	}

	private File exportData(
			BCcExternalSystemLogEO aExternalSystemLogEO,
			String aOutputPath,
			String aFileNamePattern,
			Set<BCnIfdbDataType> aSupportedIfdbDataTypeSet,
			Map<BCiExternalIfdbExportMetadata, File> aIfdbExportFileMap)
			throws IOException {

		File file = createExportFile(aOutputPath, aFileNamePattern);

		try (FileOutputStream fos = new FileOutputStream(file);
				ZipOutputStream zos = new ZipOutputStream(fos)) {

			for (Map.Entry<BCiExternalIfdbExportMetadata, File> entry : aIfdbExportFileMap.entrySet()) {
				BCiExternalIfdbExportMetadata exportMetadata = entry.getKey();
				if (!aSupportedIfdbDataTypeSet.contains(exportMetadata.getDataType())) {
					continue;
				}

				copyExternalSystemLogItemData(aExternalSystemLogEO, exportMetadata.getExternalSystemLogItemId());

				File fileEntry = entry.getValue();
				zos.putNextEntry(new ZipEntry(exportMetadata.getExportName()));

				BCiCsvModifier csvModifier = resolveCsvModifier(exportMetadata.getDataType());
				if (csvModifier == null) {
					Files.copy(fileEntry.toPath(), zos);
				}
				else {
					try (InputStream inputStream = FileUtils.openInputStream(fileEntry)) {
						csvModifier.processCsvData(inputStream, zos);
					}
				}
			}
		}

		return file;
	}

	protected BCiCsvModifier resolveCsvModifier(BCnIfdbDataType aIfdbDataType) {
		return null;
	}

	private void copyExternalSystemLogItemData(BCcExternalSystemLogEO aExternalSystemLogEO, BCcDataId aExternalSystemLogItemId) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcExternalSystemLogItemEO externalSystemLogItemEO = externalSystemDAO.getExternalSystemLogItem(
				aExternalSystemLogItemId,
				LockMode.NONE);

		createExternalSystemLogItem(
				aExternalSystemLogEO.getExternalSystemLogId(),
				externalSystemLogItemEO.getMarketMandantId(),
				externalSystemLogItemEO.getDataContextCode(),
				externalSystemLogItemEO.getProcessedRecordCount());

	}

	protected abstract Set<BCnIfdbDataType> getSupportedIfdbDataTypeSet();

	protected abstract String getOutputPath();

}
