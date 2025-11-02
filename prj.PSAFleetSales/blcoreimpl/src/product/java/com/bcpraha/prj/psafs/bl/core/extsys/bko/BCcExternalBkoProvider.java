package com.bcpraha.prj.psafs.bl.core.extsys.bko;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.healthmarketscience.jackcess.Database;
import com.healthmarketscience.jackcess.DatabaseBuilder;
import com.healthmarketscience.jackcess.util.MemFileChannel;

/**
 * <p>
 * Title: {@link BCcExternalBkoProvider}
 * </p>
 * <p>
 * Description: External BKO provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 11. 2. 2014 16:22:01
 */
@Service
public class BCcExternalBkoProvider extends BCcExternalCommonProvider implements BCiExternalBkoProvider {

	private static final String DATA_EXTENSION = "mdb";
	private static final int DEFAULT_DATA_CHUNK_SIZE = 500;

	@Autowired
	private BCiExternalBkoExportProvider bkoExportProvider;

	/**
	 * @return generated file name
	 */
	public static String generateTransferName() {
		return "Transfer_" + System.currentTimeMillis();
	}

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "BKOAP";
		case CITROEN:
			return "BKOAC";
		case DS:
			return "BKOAD";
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
		throw new UnsupportedOperationException("Method importExternalData not supported.");
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			final BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			final BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		long startMillis = System.currentTimeMillis();

		Integer configChunkSize = BCcExternalBkoConfiguration.getDataChunkSize();
		int dataChunkSize = configChunkSize == null ? DEFAULT_DATA_CHUNK_SIZE : configChunkSize;

		Long customerCount = customerDAO.countCustomers(
				aSessionUser.getCurrentMandantId(),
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
				null);
		Long dealerCount = dealerDAO.countDealers(aSessionUser.getCurrentMandantId(), null, null, null, null, null, null, null, null);

		// This value is approximate (+-2)
		long total = ((customerCount == null ? 0 : customerCount) + (dealerCount == null ? 0 : dealerCount))
				/ dataChunkSize + 1;
		BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, total);

		BCiDocumentOTO documentOTO;

		String templateName = BCcExternalBkoConfiguration.getTemplateName();
		if (StringUtils.isEmpty(templateName)) {
			documentOTO = bkoExportProvider.createDocumentOTO(new byte[0], DATA_EXTENSION);
		}
		else {
			InputStream is = null;
			FileChannel fc = null;
			ByteArrayOutputStream baos = null;

			final BCcDataId externalSystemId = getExternalSystemId(aSessionUser.getCurrentMandant());
			BCcDataId mandantId = aSessionUser.getCurrentMandantId();
			int entryCount = 0;

			Throwable t = null;

			try {

				// Load the stream, initialize the file channel, set the db up and open it
				is = BCsStreamUtils.loadStream(null, templateName, true);
				fc = MemFileChannel.newChannel(is);

				DatabaseBuilder dbb = new DatabaseBuilder();
				dbb.setChannel(fc);
				dbb.setFileFormat(BCcExternalBkoConfiguration.getFileFormat());
				dbb.setAutoSync(false);

				final Database db = dbb.open();
				final List<BCcDataId> idBuffer = new LinkedList<>();

				// TODO: Handle exceptions when retrying failed transaction - the DB data can be inserted
				// duplicately leading to more exceptions

				// Export customer data
				List<BCcDataId> customerIdList = customerDAO.resolveCustomerIdList(
						mandantId,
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
						null);
				for (final BCcDataId customerId : customerIdList) {
					idBuffer.add(customerId);
					if (idBuffer.size() == dataChunkSize) {
						progressHolder.update();
						entryCount += flushCustomerBuffer(idBuffer, db, externalSystemId);
					}
				}

				progressHolder.update();
				entryCount += flushCustomerBuffer(idBuffer, db, externalSystemId);

				getLogger().info("Customer data has been exported!");

				// Export dealer data
				List<BCcDataId> dealerIdList = dealerDAO.resolveDealerIdList(mandantId, null, null, null, null, null, null, null, null);
				for (final BCcDataId dealerId : dealerIdList) {
					idBuffer.add(dealerId);
					if (idBuffer.size() == dataChunkSize) {
						progressHolder.update();
						entryCount += flushDealerBuffer(idBuffer, db, externalSystemId);
					}
				}

				progressHolder.update();
				entryCount += flushDealerBuffer(idBuffer, db, externalSystemId);

				getLogger().info("Dealer data has been exported!");

				// Return the db file as a byte[]
				db.close();

				byte[] buffer = new byte[4096];
				ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
				baos = new ByteArrayOutputStream();
				// CSOFF: ALL
				for (int length; (length = fc.read(byteBuffer)) != -1; ) {
					// CSON: ALL
					baos.write(buffer, 0, length);
					byteBuffer.clear();
				}

				logExternalSystemOperation(
						externalSystemId,
						aSessionUser.getUserId(),
						BCnExternalSystemOperationType.DATA_EXPORT,
						null,
						entryCount,
						null);

				documentOTO = bkoExportProvider.createDocumentOTO(baos.toByteArray(), DATA_EXTENSION);
			}
			catch (IOException e) {
				t = e;
				throw new BCxInvalidDataException("There was a problem with IO operations. See inner exception for details...", e);
			}
			catch (Throwable e) {
				t = e;
				throw new BCxInvalidDataException("The export failed! See inner exception for details...", e);
			}
			finally {
				String[] lns = new String[0];
				long endMillis = System.currentTimeMillis();
				String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);

				sendNotificationEmail(
						aSessionUser.getCurrentMandant(),
						"BKO EXPORT",
						aSessionUser.getUserDisplayName(),
						null,
						t,
						entryCount,
						lns,
						StringUtils.EMPTY,
						operationDuration,
						t != null);

				BCsStreamUtils.closeStream(is);
				BCsStreamUtils.closeStream(fc);
				BCsStreamUtils.closeStream(baos);
			}
		}

		return documentOTO == null ? bkoExportProvider.createDocumentOTO(new byte[0], DATA_EXTENSION) : documentOTO;
	}

	private int flushCustomerBuffer(final List<BCcDataId> aBuffer, final Database aDb, final BCcDataId aExternalSystemId) throws Throwable {

		int result = bkoExportProvider.exportCustomerBatch(aBuffer, aDb, aExternalSystemId);
		aBuffer.clear();

		return result;
	}

	private int flushDealerBuffer(final List<BCcDataId> aBuffer, final Database aDb, final BCcDataId aExternalSystemId) throws Throwable {

		int result = bkoExportProvider.exportDealerBatch(aBuffer, aDb, aExternalSystemId);
		aBuffer.clear();

		return result;
	}
}
