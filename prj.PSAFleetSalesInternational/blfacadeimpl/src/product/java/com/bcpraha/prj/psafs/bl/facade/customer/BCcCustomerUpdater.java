package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Consumer;

import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermStateCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolStateCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.common.BCiTransactionalOptimisticConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;

/**
 * <p>
 * Title: {@link BCcCustomerUpdater}
 * </p>
 * <p>
 * Description: Update customer updater
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2023 12:25
 */
@Component
public class BCcCustomerUpdater {

	private final Logger log = LoggerFactory.getLogger(BCcCustomerUpdater.class);

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	@Autowired
	private BCiTransactionalOptimisticConcurrencyMediator transactionalOptimisticConcurrencyMediator;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * @param aSessionUser session user
	 * @param aUpdateAllCustomers update all customers
	 */
	public void updateCustomers(BCiSessionUser aSessionUser, boolean aUpdateAllCustomers) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiCustomerPageLoader fullCustomerLoader = createFullCustomerLoader(currentDate);

		List<BCiCustomerPageLoader> customerPageLoaders = new ArrayList<>();
		customerPageLoaders.add(createCustomerLoaderForOutdatedProtocols(currentDate));
		customerPageLoaders.add(createCustomerLoaderForOutdatedCustomerPayments(currentDate));
		customerPageLoaders.add(createCustomerLoaderForInvalidCustomerRelations(currentDate));
		customerPageLoaders.add(createCustomerLoaderForOutdatedScoringReferenceProtocolRequestSolicitations(currentDate));
		if (aUpdateAllCustomers) {
			customerPageLoaders.add(fullCustomerLoader);
		}

		processCustomers(customerPageLoaders, aDataId -> this.updateCustomer(aSessionUser, aDataId, currentDate));
		if (!aUpdateAllCustomers) {
			getLog().info("Customer simple update started!");
			processCustomers(List.of(fullCustomerLoader), aDataId -> this.updateSimpleCustomerData(aSessionUser, aDataId, currentDate));
		}
	}

	private void processCustomers(List<BCiCustomerPageLoader> aCustomerPageLoaders, Consumer<BCcDataId> aCustomerUpdater) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCcDataId> marketIdList = systemDAO.getMarketIdList();

		List<BCcCustomerUpdateBatchConfiguration> customerUpdateBatchConfigurationList = resolveBatchConfigurations();

		for (BCiCustomerPageLoader customerPageLoader : aCustomerPageLoaders) {
			getLog().info("Customer update [" + customerPageLoader.getPageLoaderDescription() + "] started!");
			parallelStreamProvider.executeParallelOperations(marketIdList, aMarketId -> {

						for (BCcCustomerUpdateBatchConfiguration customerUpdateBatchConfiguration : customerUpdateBatchConfigurationList) {
							executeInSkippablePagedBatch(
									(BCcDataId aLastId, Integer aRecordCount) -> customerPageLoader.loadNextPage(
											aMarketId,
											aLastId,
											customerUpdateBatchConfiguration.getMasterCustomerRelationMinCount(),
											customerUpdateBatchConfiguration.getMasterCustomerRelationMaxCount(),
											customerUpdateBatchConfiguration.getProtocolMinCount(),
											customerUpdateBatchConfiguration.getProtocolMaxCount(),
											aRecordCount),
									aCustomerUpdater,
									customerUpdateBatchConfiguration.getPageSize(),
									customerUpdateBatchConfiguration.getBufferSize(),
									transactionalOptimisticConcurrencyMediator,
									BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
						}
					},
					aMarketId -> "Customer update. Market [" + aMarketId + "]. Data description [" + customerPageLoader.getPageLoaderDescription()
							+ "]!");
			getLog().info("Customer update [" + customerPageLoader.getPageLoaderDescription() + "] finished!");
		}
	}

	private void updateCustomer(BCiSessionUser aSessionUser, BCcDataId aCustomerId, Date aUpdateDate) {
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		if (customerEO.getCustomerDataRecalculatedAt() != null && !customerEO.getCustomerDataRecalculatedAt().before(aUpdateDate)) {
			return;
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		protocolCoreService.updateCustomerProtocols(modificationContext, aCustomerId, true);
		customerDAO.flush();

		protocolCoreService.updateCustomerScoringReferenceProtocolRequestSolicitation(aSessionUser, aCustomerId);
		customerCoreService.updateCustomerRelations(aCustomerId);

		boolean customerChanged = customerCoreService.updateCustomerType(aCustomerId, false, true);
		customerChanged = customerCoreService.updateCustomerResponsibleUsers(aCustomerId) || customerChanged;
		customerChanged = customerCoreService.updateCustomerCarPoolProfileData(aCustomerId, null) || customerChanged;
		customerChanged = customerCoreService.normalizeCustomerData(aCustomerId) || customerChanged;
		customerChanged = customerCoreService.updateCustomerEmail(aSessionUser, aCustomerId, true) || customerChanged;
		customerChanged = customerCoreService.updateCustomerPaymentTerm(aSessionUser, aCustomerId) || customerChanged;

		customerEO.setCustomerDataRecalculatedAt(modificationContext.getModificationDate());
		if (customerChanged) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, aCustomerId);
		}
	}

	private void updateSimpleCustomerData(BCiSessionUser aSessionUser, BCcDataId aCustomerId, Date aUpdateDate) {
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		if (customerEO.getCustomerDataRecalculatedAt() != null && !customerEO.getCustomerDataRecalculatedAt().before(aUpdateDate)) {
			return;
		}
		protocolCoreService.updateCustomerProtocolStatistics(aSessionUser, customerEO.getCustomerId());
	}

	private BCiCustomerPageLoader createFullCustomerLoader(Date aCurrentDate) {
		return new BCiCustomerPageLoader() {
			@Override
			public List<BCcDataId> loadNextPage(
					BCcDataId aMarketId,
					BCcDataId aLastId,
					Integer aMasterCustomerRelationMinCount,
					Integer aMasterCustomerRelationMaxCount,
					Integer aProtocolMinCount,
					Integer aProtocolMaxCount,
					Integer aRecordCount) {

				return daoManager.getCustomerDAO().getCustomerIdList(
						null,
						aMarketId,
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
						aCurrentDate,
						null,
						null,
						aMasterCustomerRelationMinCount,
						aMasterCustomerRelationMaxCount,
						aProtocolMinCount,
						aProtocolMaxCount,
						null,
						null,
						null,
						aLastId,
						aRecordCount);
			}

			@Override
			public String getPageLoaderDescription() {
				return "All customers";
			}
		};
	}

	private BCiCustomerPageLoader createCustomerLoaderForOutdatedProtocols(Date aCurrentDate) {

		List<BCiProtocolStateCondition> protocolStateConditionList = List.of(
				new BCcProtocolStateCondition(
						BCcDateRange.of(null, aCurrentDate),
						null,
						Set.of(BCnProtocolState.RELEASED)),
				new BCcProtocolStateCondition(
						BCcDateRange.of(null, aCurrentDate),
						BCcDateRange.of(aCurrentDate, null),
						Set.of(BCnProtocolState.RELEASED, BCnProtocolState.EXPIRED)),
				new BCcProtocolStateCondition(
						null,
						BCcDateRange.of(null, aCurrentDate),
						Set.of(BCnProtocolState.RELEASED, BCnProtocolState.ACTIVE)));

		return new BCiCustomerPageLoader() {
			@Override
			public List<BCcDataId> loadNextPage(
					BCcDataId aMarketId,
					BCcDataId aLastId,
					Integer aMasterCustomerRelationMinCount,
					Integer aMasterCustomerRelationMaxCount,
					Integer aProtocolMinCount,
					Integer aProtocolMaxCount,
					Integer aRecordCount) {

				return daoManager.getCustomerDAO().getCustomerIdList(
						null,
						aMarketId,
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
						aCurrentDate,
						null,
						protocolStateConditionList,
						aMasterCustomerRelationMinCount,
						aMasterCustomerRelationMaxCount,
						aProtocolMinCount,
						aProtocolMaxCount,
						null,
						null,
						null,
						aLastId, aRecordCount);
			}

			@Override
			public String getPageLoaderDescription() {
				return "Outdated protocols";
			}
		};
	}

	private BCiCustomerPageLoader createCustomerLoaderForInvalidCustomerRelations(Date aCurrentDate) {

		return new BCiCustomerPageLoader() {
			@Override
			public List<BCcDataId> loadNextPage(
					BCcDataId aMarketId,
					BCcDataId aLastId,
					Integer aMasterCustomerRelationMinCount,
					Integer aMasterCustomerRelationMaxCount,
					Integer aProtocolMinCount,
					Integer aProtocolMaxCount,
					Integer aRecordCount) {

				return daoManager.getCustomerDAO().getCustomerIdList(
						null,
						aMarketId,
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
						aCurrentDate,
						null,
						null,
						aMasterCustomerRelationMinCount,
						aMasterCustomerRelationMaxCount,
						aProtocolMinCount, aProtocolMaxCount,
						true,
						null,
						null,
						aLastId,
						aRecordCount);
			}

			@Override
			public String getPageLoaderDescription() {
				return "Invalid customer relations";
			}
		};
	}

	private BCiCustomerPageLoader createCustomerLoaderForOutdatedCustomerPayments(Date aCurrentDate) {

		List<BCiCustomerPaymentTermStateCondition> customerPaymentTermStateConditionList = List.of(
				new BCcCustomerPaymentTermStateCondition(
						BCcDateRange.of(aCurrentDate, null),
						null,
						Set.of(BCnCustomerPaymentTermState.RELEASED)),
				new BCcCustomerPaymentTermStateCondition(
						BCcDateRange.of(null, aCurrentDate),
						BCcDateRange.of(aCurrentDate, null),
						Set.of(BCnCustomerPaymentTermState.RELEASED, BCnCustomerPaymentTermState.EXPIRED)),
				new BCcCustomerPaymentTermStateCondition(
						null,
						BCcDateRange.of(null, aCurrentDate),
						Set.of(BCnCustomerPaymentTermState.RELEASED, BCnCustomerPaymentTermState.ACTIVE)));

		return new BCiCustomerPageLoader() {
			@Override
			public List<BCcDataId> loadNextPage(
					BCcDataId aMarketId,
					BCcDataId aLastId,
					Integer aMasterCustomerRelationMinCount,
					Integer aMasterCustomerRelationMaxCount,
					Integer aProtocolMinCount,
					Integer aProtocolMaxCount,
					Integer aRecordCount) {

				return daoManager.getCustomerDAO().getCustomerIdList(
						null,
						aMarketId,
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
						aCurrentDate,
						customerPaymentTermStateConditionList,
						null,
						aMasterCustomerRelationMinCount,
						aMasterCustomerRelationMaxCount,
						aProtocolMinCount, aProtocolMaxCount,
						null,
						null,
						null,
						aLastId,
						aRecordCount);
			}

			@Override
			public String getPageLoaderDescription() {
				return "Outdated payment terms";
			}
		};
	}

	private BCiCustomerPageLoader createCustomerLoaderForOutdatedScoringReferenceProtocolRequestSolicitations(Date aCurrentDate) {

		return new BCiCustomerPageLoader() {
			@Override
			public List<BCcDataId> loadNextPage(
					BCcDataId aMarketId,
					BCcDataId aLastId,
					Integer aMasterCustomerRelationMinCount,
					Integer aMasterCustomerRelationMaxCount,
					Integer aProtocolMinCount,
					Integer aProtocolMaxCount,
					Integer aRecordCount) {

				return daoManager.getCustomerDAO().getCustomerIdList(
						null,
						aMarketId,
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
						aCurrentDate,
						null,
						null,
						aMasterCustomerRelationMinCount,
						aMasterCustomerRelationMaxCount,
						aProtocolMinCount, aProtocolMaxCount,
						null,
						aCurrentDate,
						null,
						aLastId,
						aRecordCount);
			}

			@Override
			public String getPageLoaderDescription() {
				return "Outdated scoring references";
			}
		};
	}

	/* will be moved to libs */
	private <T> void executeInSkippablePagedBatch(
			BiFunction<T, Integer, List<T>> aPageLoader,
			Consumer<T> aConsumer,
			int aPageSize,
			int aBufferSize,
			BCiTransactionalConcurrencyMediator aTransactionalConcurrencyMediator,
			BCiTransactionalConcurrencyMediator.BCnCommandType aCommandType) {

		AtomicReference<T> lastIdReference = new AtomicReference<>(null);
		boolean availableData = true;
		while (availableData) {

			List<T> dataPage = aTransactionalConcurrencyMediator.execute(
					() -> aPageLoader.apply(lastIdReference.get(), aPageSize),
					aCommandType,
					"PAGE LOADING");

			if (!dataPage.isEmpty()) {
				executeInSkippableBatch(dataPage, aBuffer -> {
					for (T dataId : aBuffer) {
						aConsumer.accept(dataId);
					}
				}, aBufferSize, aTransactionalConcurrencyMediator, aCommandType);
				T lastId = dataPage.get(dataPage.size() - 1);
				lastIdReference.set(lastId);
			}
			if (aPageSize > dataPage.size()) {
				availableData = false;
			}
		}
	}

	private <T> void executeInSkippableBatch(
			Collection<T> aDataSet,
			Consumer<List<T>> aFunction,
			int aBufferSize,
			BCiTransactionalConcurrencyMediator aTransactionalConcurrencyMediator,
			BCiTransactionalConcurrencyMediator.BCnCommandType aCommandType) {

		Consumer<List<T>> command = (aBuffer) -> {
			try {
				aTransactionalConcurrencyMediator.execute(
						() -> aFunction.accept(aBuffer),
						aCommandType,
						"BATCH OPERATION");
			}
			catch (Throwable aBatchException) {
				getLog().error("Batch processing failed. Records will be processed one at a time", aBatchException);

				for (T item : aBuffer) {
					try {
						aTransactionalConcurrencyMediator.execute(
								() -> aFunction.accept(List.of(item)),
								aCommandType,
								"BATCH OPERATION");

					}
					catch (Throwable aRecordException) {
						getLog().error("Record processing failed. Record will be skipped [" + item + "]!", aRecordException);
					}

				}
			}
		};

		List<T> buffer = new ArrayList<>(aBufferSize);
		for (T data : aDataSet) {
			buffer.add(data);

			if (buffer.size() >= aBufferSize) {
				command.accept(buffer);
				buffer.clear();
			}
		}

		if (!buffer.isEmpty()) {
			command.accept(buffer);
		}
	}

	/**
	 * @return the log
	 */
	protected Logger getLog() {
		return this.log;
	}

	/**
	 * Creates modification context
	 *
	 * @param aSessionUser session user
	 * @return modification context
	 */
	protected BCcDataModificationContext createModificationContext(BCiSessionUser aSessionUser) {
		return new BCcDataModificationContext(aSessionUser, daoManager);
	}

	private List<BCcCustomerUpdateBatchConfiguration> resolveBatchConfigurations() {
		List<BCcCustomerUpdateBatchConfiguration> customerUpdateBatchConfigurationList = List.of(
				/* Stand alone customers */
				new BCcCustomerUpdateBatchConfiguration(
						null,
						1,
						null,
						10,
						600,
						100),
				new BCcCustomerUpdateBatchConfiguration(
						null,
						1,
						11,
						40,
						600,
						30),
				new BCcCustomerUpdateBatchConfiguration(
						null,
						1,
						41,
						60,
						600,
						15),


				/* Small master/slave customers */
				new BCcCustomerUpdateBatchConfiguration(
						2,
						10,
						null,
						20,
						600,
						25),
				new BCcCustomerUpdateBatchConfiguration(
						2,
						10,
						21,
						50,
						600,
						15),


				/* Medium master/slave customers */
				new BCcCustomerUpdateBatchConfiguration(
						11,
						50,
						null,
						20,
						600,
						10),

				/* The rest */
				new BCcCustomerUpdateBatchConfiguration(
						null,
						null,
						null,
						null,
						600,
						1));

		return customerUpdateBatchConfigurationList;
	}

	private interface BCiCustomerPageLoader {

		List<BCcDataId> loadNextPage(
				BCcDataId aMarketId,
				BCcDataId aLastId,
				Integer aMasterCustomerRelationMinCount,
				Integer aMasterCustomerRelationMaxCount,
				Integer aProtocolMinCount,
				Integer aProtocolMaxCount,
				Integer aRecordCount);

		String getPageLoaderDescription();

	}

	private static class BCcProtocolStateCondition implements BCiProtocolStateCondition {

		private final BCcDateRange validSince;
		private final BCcDateRange validUntil;
		private final Collection<BCnProtocolState> protocolStateCollection;

		public BCcProtocolStateCondition(
				BCcDateRange aValidSince,
				BCcDateRange aValidUntil,
				Collection<BCnProtocolState> aProtocolStateCollection) {
			validSince = aValidSince;
			validUntil = aValidUntil;
			protocolStateCollection = aProtocolStateCollection;
		}

		@Override
		public BCcDateRange getValidSince() {
			return validSince;
		}

		@Override
		public BCcDateRange getValidUntil() {
			return validUntil;
		}

		@Override
		public Collection<BCnProtocolState> getProtocolStateCollection() {
			return protocolStateCollection;
		}

	}

	private static final class BCcCustomerPaymentTermStateCondition implements BCiCustomerPaymentTermStateCondition {

		private final BCcDateRange validSince;
		private final BCcDateRange validUntil;
		private final Collection<BCnCustomerPaymentTermState> customerPaymentTermStateCollection;

		/**
		 * @param aValidSince valid since
		 * @param aValidUntil valid until
		 * @param aCustomerPaymentTermStateCollection customer payment term state collection
		 */
		private BCcCustomerPaymentTermStateCondition(
				BCcDateRange aValidSince,
				BCcDateRange aValidUntil,
				Collection<BCnCustomerPaymentTermState> aCustomerPaymentTermStateCollection) {
			validSince = aValidSince;
			validUntil = aValidUntil;
			customerPaymentTermStateCollection = aCustomerPaymentTermStateCollection;
		}

		@Override
		public BCcDateRange getValidSince() {
			return validSince;
		}

		@Override
		public BCcDateRange getValidUntil() {
			return validUntil;
		}

		@Override
		public Collection<BCnCustomerPaymentTermState> getCustomerPaymentTermStateCollection() {
			return customerPaymentTermStateCollection;
		}
	}

	private static final class BCcCustomerUpdateBatchConfiguration {

		private final Integer masterCustomerRelationMinCount;
		private final Integer masterCustomerRelationMaxCount;
		private final Integer protocolMinCount;
		private final Integer protocolMaxCount;
		private final Integer pageSize;
		private final Integer bufferSize;

		private BCcCustomerUpdateBatchConfiguration(
				Integer aMasterCustomerRelationMinCount,
				Integer aMasterCustomerRelationMaxCount,
				Integer aProtocolMinCount,
				Integer aProtocolMaxCount,
				Integer aPageSize,
				Integer aBufferSize) {
			masterCustomerRelationMinCount = aMasterCustomerRelationMinCount;
			masterCustomerRelationMaxCount = aMasterCustomerRelationMaxCount;
			protocolMinCount = aProtocolMinCount;
			protocolMaxCount = aProtocolMaxCount;
			pageSize = aPageSize;
			bufferSize = aBufferSize;
		}

		private Integer getMasterCustomerRelationMinCount() {
			return masterCustomerRelationMinCount;
		}

		private Integer getMasterCustomerRelationMaxCount() {
			return masterCustomerRelationMaxCount;
		}

		private Integer getProtocolMinCount() {
			return protocolMinCount;
		}

		private Integer getProtocolMaxCount() {
			return protocolMaxCount;
		}

		private Integer getPageSize() {
			return pageSize;
		}

		private Integer getBufferSize() {
			return bufferSize;
		}
	}

}
