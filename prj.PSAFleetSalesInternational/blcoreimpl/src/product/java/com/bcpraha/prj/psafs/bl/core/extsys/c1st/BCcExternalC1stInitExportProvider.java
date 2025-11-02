package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManagerSettings;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerAreaAssignment;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerPerson;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerRelation;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stProtocolDealerAccess;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitExportProvider}
 * </p>
 * <p>
 * Description: External C1st init export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2022 16:51
 */
@Service
public class BCcExternalC1stInitExportProvider extends BCcExternalCommonExportProvider implements BCiExternalC1stInitExportProvider {

	@Autowired
	private BCcExternalC1stInitCustomerExportProvider customerExportProvider;

	@Autowired
	private BCcExternalC1stInitCustomerAreaAssignmentExportProvider customerAreaAssignmentExportProvider;

	@Autowired
	private BCcExternalC1stInitCustomerPersonExportProvider customerPersonExportProvider;

	@Autowired
	private BCcExternalC1stInitCustomerRelationExportProvider customerRelationExportProvider;

	@Autowired
	private BCcExternalC1stInitProtocolExportProvider protocolExportProvider;

	@Autowired
	private BCcExternalC1stInitProtocolDealerAccessExportProvider protocolDealerAccessExportProvider;

	private static final int BUFFER_SIZE = 5000;

	@Override
	public BCcDataId exportInternalInitData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			boolean aOnlyActiveOrApprovedProtocols,
			BCcProcessTask<?> aProcessTask) {

		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"c1st, ",
				null,
				null);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Set<BCnProtocolState> protocolStateSet = aOnlyActiveOrApprovedProtocols
				? Set.of(BCnProtocolState.ACTIVE, BCnProtocolState.RELEASED)
				: null;
		BCcDataId documentId = null;

		BCcExportFileHolder<BCiC1stCustomer> customerExportHolder = new BCcExportFileHolder<>();
		BCcExportFileHolder<BCiC1stCustomerAreaAssignment> customerAreaAssignmentExportHolder = new BCcExportFileHolder<>();
		BCcExportFileHolder<BCiC1stCustomerPerson> customerPersonExportHolder = new BCcExportFileHolder<>();
		BCcExportFileHolder<BCiC1stCustomerRelation> customerRelationExportHolder = new BCcExportFileHolder<>();
		BCcExportFileHolder<BCiC1stProtocol> protocolExportHolder = new BCcExportFileHolder<>();
		BCcExportFileHolder<BCiC1stProtocolDealerAccess> protocolDealerAccessExportHolder = new BCcExportFileHolder<>();
		File resultFile = null;
		try {
			customerExportHolder.init(temporaryFileManager, customerExportProvider);
			customerAreaAssignmentExportHolder.init(temporaryFileManager, customerAreaAssignmentExportProvider);
			customerPersonExportHolder.init(temporaryFileManager, customerPersonExportProvider);
			customerRelationExportHolder.init(temporaryFileManager, customerRelationExportProvider);
			protocolExportHolder.init(temporaryFileManager, protocolExportProvider);
			protocolDealerAccessExportHolder.init(temporaryFileManager, protocolDealerAccessExportProvider);

			BCiProgressHolder progressHolder;
			if (aProcessTask != null) {
				Long count = getTransactionalConcurrencyMediator().execute(
						() -> {
							Long customerCount = customerDAO.countCustomers(
									null,
									aMarketId,
									aCustomerCareType,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null);

							Long protocolCount = protocolDAO.getProtocolCount(aMarketId, null, aCustomerCareType, protocolStateSet, null);
							Long sum = Stream.of(customerCount, protocolCount).filter(Objects::nonNull).reduce(Long::sum).orElse(0L);
							return sum;
						},
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Count data");
				progressHolder = new BCcProgressHolder(aProcessTask, (count / BUFFER_SIZE) + 1);
			}
			else {
				progressHolder = null;
			}

			BCsConcurrencyUtils.processedPagedBatch(
					(BCcDataId aLastId, Integer aRecordCount) -> customerDAO.getCustomerIdList(
							null,
							aMarketId,
							null,
							null,
							aCustomerCareType,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							aLastId,
							aRecordCount),
					aCustomerList -> {

						List<BCcCustomerEO> customerList = customerDAO.getCustomerList(aCustomerList);
						customerExportProvider.exportData(
								customerExportHolder.getOutputStream(),
								customerExportHolder.getCsvSerializer(),
								customerList);

						for (BCcCustomerEO customerEO : customerList) {
							customerAreaAssignmentExportProvider.exportData(
									customerAreaAssignmentExportHolder.getOutputStream(),
									customerAreaAssignmentExportHolder.getCsvSerializer(),
									customerEO);
						}

						List<BCcCustomerPersonEO> customerPersonList = customerDAO.resolveCustomerPersonList(
								null,
								null,
								aCustomerList,
								null,
								null,
								null,
								null,
								null,
								null,
								true,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null);
						customerPersonExportProvider.exportData(
								customerPersonExportHolder.getOutputStream(),
								customerPersonExportHolder.getCsvSerializer(),
								customerPersonList);

						List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
								null,
								null,
								aCustomerList,
								null,
								null,
								currentDate,
								null);
						customerRelationExportProvider.exportData(
								customerRelationExportHolder.getOutputStream(),
								customerRelationExportHolder.getCsvSerializer(),
								customerRelationList);

						if (progressHolder != null) {
							progressHolder.update();
						}

					},
					10000,
					BUFFER_SIZE,
					getTransactionalConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

			BCsConcurrencyUtils.processedPagedBatch(
					(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolIdList(
							aMarketId,
							null,
							aCustomerCareType,
							protocolStateSet,
							null,
							aLastId,
							aRecordCount),
					aProtocolIdList -> {

						List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(aProtocolIdList);
						protocolExportProvider.exportData(
								protocolExportHolder.getOutputStream(),
								protocolExportHolder.getCsvSerializer(),
								protocolList);

						List<BCcProtocolDealerAccessEO> protocolDealerAccessList = protocolList.stream()
								.filter(e -> BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(e.getProtocolDealerAccessType()))
								.flatMap(e -> e.getProtocolDealerAccessCollection().stream()).
								filter(e -> !e.isDeleted())
								.collect(Collectors.toList());
						protocolDealerAccessExportProvider.exportData(
								protocolDealerAccessExportHolder.getOutputStream(),
								protocolDealerAccessExportHolder.getCsvSerializer(),
								protocolDealerAccessList);

						if (progressHolder != null) {
							progressHolder.update();
						}
					},
					10000,
					BUFFER_SIZE,
					getTransactionalConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

			resultFile = createResultFile(
					temporaryFileManager,
					customerExportHolder,
					customerAreaAssignmentExportHolder,
					customerPersonExportHolder,
					customerRelationExportHolder,
					protocolExportHolder,
					protocolDealerAccessExportHolder);
			documentId = uploadResultFile(resultFile);
		}
		catch (Throwable aException) {
			getLogger().error("Export failed", aException);
		}
		finally {
			customerExportHolder.close();
			customerAreaAssignmentExportHolder.close();
			customerPersonExportHolder.close();
			customerRelationExportHolder.close();
			protocolExportHolder.close();
			protocolDealerAccessExportHolder.close();

			if (resultFile != null) {
				FileUtils.deleteQuietly(resultFile);
			}
		}

		return documentId;
	}

	@Override
	protected BCcTemporaryFileManagerSettings createTemporaryFileManagerSettings(
			String aFilePrefix, String aInitDirectory) {
		BCcTemporaryFileManagerSettings temporaryFileManagerSettings = new BCcTemporaryFileManagerSettings(
				aFilePrefix,
				"c1stinit",
				System.getProperty("java.io.tmpdir"),
				false,
				true,
				true,
				true,
				false,
				false,
				false);
		return temporaryFileManagerSettings;
	}

	private File createResultFile(BCiTemporaryFileManager aTemporaryFileManager, BCcExportFileHolder<?>... aExportFileHolders)
			throws IOException {

		File tempFile = aTemporaryFileManager.createTemporaryFile();
		if (aExportFileHolders == null || aExportFileHolders.length < 1) {
			return tempFile;
		}

		try (FileOutputStream fos = new FileOutputStream(tempFile);
				ZipOutputStream zos = new ZipOutputStream(fos)) {

			for (BCcExportFileHolder<?> exportFileHolder : aExportFileHolders) {
				File file = exportFileHolder.getFile();
				zos.putNextEntry(new ZipEntry(exportFileHolder.getFileName()));
				Files.copy(file.toPath(), zos);
			}

		}
		return tempFile;
	}

	private BCcDataId uploadResultFile(File aFile) {

		return getTransactionalConcurrencyMediator().execute(() -> {
			BCcDocumentEO documentEO = null;
			if (aFile != null) {
				try {
					byte[] bytes = FileUtils.readFileToByteArray(aFile);
					BCiDocumentOTO newDocumentOTO = createDocumentOTO(bytes, "zip");
					documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDocumentOTO, false);
				}
				catch (IOException aE) {
					getLogger().error("Exported file cant be stored in DB", aE);
				}
			}

			return documentEO != null ? documentEO.getDocumentId() : null;

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "C1st export file uplaod");

	}

	private static class BCcExportFileHolder<T> {

		private OutputStream outputStream = null;
		private File file = null;
		private BCiCsvSerializer<T> csvSerializer = null;
		private String fileName = null;

		public void init(BCiTemporaryFileManager aTemporaryFileManager, BCiExternalC1stInitCommonExportProvider<T, ?> aProvider)
				throws IOException {

			file = aTemporaryFileManager.createTemporaryFile();
			outputStream = new BufferedOutputStream(new FileOutputStream(file));
			csvSerializer = aProvider.initializeExport(outputStream);
			fileName = aProvider.resolveExportName();
		}

		public void close() {
			if (outputStream != null) {
				BCsStreamUtils.closeStream(outputStream);
			}
			if (file != null) {
				FileUtils.deleteQuietly(file);
			}
		}

		public OutputStream getOutputStream() {
			return outputStream;
		}

		public File getFile() {
			return file;
		}

		public BCiCsvSerializer<T> getCsvSerializer() {
			return csvSerializer;
		}

		public String getFileName() {
			return fileName;
		}
	}

}
