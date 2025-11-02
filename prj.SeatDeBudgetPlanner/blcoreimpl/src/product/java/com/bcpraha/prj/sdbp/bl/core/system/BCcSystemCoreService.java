package com.bcpraha.prj.sdbp.bl.core.system;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Consumer;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.common.taxation.BCcDefaultHardwiredTaxDataLoader;
import com.bcpraha.lib.customer.common.taxation.BCcTaxDataProvider;
import com.bcpraha.lib.customer.common.taxation.BCiTaxDataProvider;
import com.bcpraha.lib.customer.common.taxation.BCiTaxRate;
import com.bcpraha.lib.customer.common.taxation.BCiTaxRateDetail;
import com.bcpraha.lib.customer.common.taxation.BCnTaxType;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCcSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 508 $
 * @date 16.3.2013 21:00:27
 */
@Service
public class BCcSystemCoreService extends BCcCommonCoreService implements BCiSystemCoreService {

	private static final char TRANSACTION_CODE_DELIMITER = '-';

	private static final int CLEAN_DATA_BUFFER_SIZE = 100;

	private BCiTaxDataProvider<String> taxDataProvider;

	@PostConstruct
	protected void initTaxDataProvider() {
		taxDataProvider = new BCcTaxDataProvider<>(new BCcDefaultHardwiredTaxDataLoader());
	}

	@Override
	public BigDecimal getVatRate(Date aVatReferenceDate) {

		if (aVatReferenceDate == null) {
			throw new IllegalArgumentException("Cannot resolve VAT rate for unspecified reference date");
		}

		Collection<BCiTaxRateDetail<String>> taxDetailCollection = taxDataProvider.getDetailsToDate(
				BCcDefaultHardwiredTaxDataLoader.GERMANY_COUNTRY_CODE,
				BCnTaxType.VAT,
				BCiTaxRate.RATE_BASIC,
				aVatReferenceDate);
		if (taxDetailCollection.size() != 1) {
			throw new IllegalStateException("There have been found multiple or no tax rate details for date "
					+ aVatReferenceDate + ", details found: " + taxDetailCollection.size());
		}

		return taxDetailCollection.iterator().next().getRateDetailNumber();
	}

	@Override
	public void cleanDatabase(int aTemporaryDataMaxAge) {

		Date createEndDate = resolveCreateEndDate(aTemporaryDataMaxAge);

		cleanTemporaryDocuments(createEndDate);
		cleanTransactions(createEndDate);
		cleanPlanningTreeConfigurations(createEndDate);
	}

	/**
	 * Clean old transactions
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTransactions(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> systemDAO.getTransactionList(null, aCreateEndDate, aStartIndex, aRecordCount),
				systemDAO::deleteTransaction,
				CLEAN_DATA_BUFFER_SIZE);
	}

	/**
	 * Clean old temporary documents
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryDocuments(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> resourceDAO.getDocumentList(null, aCreateEndDate, null, true, aStartIndex, aRecordCount),
				resourceDAO::deleteDocument,
				CLEAN_DATA_BUFFER_SIZE);
	}

	/**
	 * Clean old planning tree configurations
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanPlanningTreeConfigurations(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCcDateRange createAtRange = BCcDateRange.of(null, aCreateEndDate);
		deleteInBuffer(
				(aStartIndex, aRecordCount) -> planningDAO.getPlanningTreeConfigurationList(
						null,
						true,
						createAtRange,
						aStartIndex,
						aRecordCount),
				planningDAO::deletePlanningTreeConfiguration,
				CLEAN_DATA_BUFFER_SIZE);
	}

	private <T extends BCcCommonPersistentEO> void deleteInBuffer(
			BiFunction<Integer, Integer, List<T>> aItemSupplier,
			Consumer<T> aItemConsumer,
			int aBufferSize) {

		deleteInBuffer(aItemSupplier, e -> {
			if (e == null) {
				return false;
			}
			aItemConsumer.accept(e);
			return true;
		}, aBufferSize);
	}

	private <T extends BCcCommonPersistentEO> void deleteInBuffer(
			BiFunction<Integer, Integer, List<T>> aItemSupplier,
			BCiTemporaryDataDeletionFunction<T> aItemConsumer,
			int aBufferSize) {

		Boolean cont;
		AtomicInteger skippedItemCounter = new AtomicInteger(0);

		do {
			final int curr = skippedItemCounter.get();
			cont = getTransactionalConcurrencyMediator().execute(
					() -> {
						List<T> list = aItemSupplier.apply(curr, aBufferSize);
						if (list.isEmpty()) {
							return false;
						}

						long skippedItemCount = list.stream().map(aItemConsumer::deleteTemporaryData).filter(e -> !e).count();
						skippedItemCounter.addAndGet(BCsCommonUtils.coalesce(skippedItemCount, 0L).intValue());

						return true;
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Buffered operation - startIndex: [" + curr + "], entryCount: [" + aBufferSize + "]");
		}
		while (Boolean.TRUE.equals(cont));
	}

	/**
	 * Resolves "create" end date
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveCreateEndDate(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * aTemporaryDataMaxAge);
		return endDate;
	}

	@FunctionalInterface
	private interface BCiTemporaryDataDeletionFunction<T extends BCcCommonPersistentEO> {

		/**
		 * @param aTemporaryData temporary data
		 * @return true if data are deleted or false if the record is skipped
		 */
		boolean deleteTemporaryData(T aTemporaryData);

	}

	@Override
	public String generateTransactionCode(BCnTransactionContext aTransactionContext, BCcDataId aDataId) {

		if (aTransactionContext == null) {
			throw new IllegalArgumentException("Missing the transaction context!");
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		String transactionCode = aTransactionContext.getItemCode()
				+ TRANSACTION_CODE_DELIMITER
				+ (aDataId == null ? "null" : aDataId.toString())
				+ TRANSACTION_CODE_DELIMITER
				+ BCsCommonUtils.formatDateTime(
				currentDate,
				"yyyyMMddhhmmssSSS",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		return transactionCode;
	}

	@Override
	public void validateTransactionCode(String aTransactionCode, BCnTransactionContext aTransactionContext, BCcDataId aDataId) {
		if (aTransactionCode == null) {
			throw new IllegalArgumentException("Missing the transaction code!");
		}
		if (aTransactionContext == null) {
			throw new IllegalArgumentException("Missing the transaction context!");
		}

		String[] values = StringUtils.split(aTransactionCode, TRANSACTION_CODE_DELIMITER);
		if (values.length != 3) {
			throw new IllegalArgumentException("Invalid transaction code!");
		}

		BCnTransactionContext parsedTransactionContext = BCnTransactionContext.findItem(values[0]);
		if (!BCsObjectUtils.objectsEqual(parsedTransactionContext, aTransactionContext)) {
			throw new IllegalArgumentException("Invalid transaction code (transaction context)!");
		}

		BCcDataId parsedDataId = "null".equals(values[1]) ? null : new BCcDataId(values[1]);
		if (!BCsObjectUtils.objectsEqual(parsedDataId, aDataId)) {
			throw new IllegalArgumentException("Invalid transaction code (dataId)!");
		}
	}

}
