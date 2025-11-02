package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalCronosProvider}
 * </p>
 * <p>
 * Description: External CRONOS provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 12:00
 */
@Service
public class BCcExternalCronosProvider extends BCcExternalCommonProvider implements BCiExternalCronosProvider {

	@Autowired
	private BCiExternalCronosImportProvider importProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.CRONOS;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Collections.emptySet();
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = createExternalSystemConfigurationResolver();
		BCiExternalImportInitConfiguration<BCiExternalCronosImportResult> initConfiguration = importProvider.resolveImportInitConfiguration();

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalCronosConfiguration.getInputPath(),
				BCcExternalCronosConfiguration.getFilePattern(),
				BCcExternalCronosConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalCronosConfiguration.isUseTempDir(),
				BCcExternalCronosConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(aInputStream, aProgressHolder, aImportResult, aExternalSystemLogCommand) -> importProvider.importData(
						aSessionUser,
						externalSystemConfigurationResolver,
						aInputStream,
						aProgressHolder,
						aExternalSystemLogCommand, aImportResult),
				aImportResult -> scheduleAfterImportProcess(aImportResult.getExternalSystemLogId()),
				null);
	}

	private void scheduleAfterImportProcess(BCcDataId aExternalSystemLogId) {
		getTransactionalConcurrencyMediator().execute(() -> {
			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.PESSIMISTIC_WRITE);

			externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.AFTER_PROCESS_READY_TO_START);

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Schedule after import process.");
	}

	@Override
	public void executeAfterImportOperation(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		List<BCcDataId> externalSystemLogIdList = getTransactionalConcurrencyMediator().execute(() -> {
			List<BCcExternalSystemLogEO> externalSystemLogList = externalSystemDAO.getExternalSystemLogList(
					getExternalSystemId(),
					null, BCnExternalSystemOperationType.DATA_IMPORT,
					Set.of(BCnExternalSystemOperationState.AFTER_PROCESS_READY_TO_START, BCnExternalSystemOperationState.AFTER_PROCESS_RUNNING),
					null,
					null,
					null,
					null,
					null,
					null);

			List<BCcDataId> locExternalSystemLogIdList = new ArrayList<>();
			for (BCcExternalSystemLogEO externalSystemLogEO : externalSystemLogList) {
				externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.AFTER_PROCESS_RUNNING);
				locExternalSystemLogIdList.add(externalSystemLogEO.getExternalSystemLogId());
			}
			return locExternalSystemLogIdList;
		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "After proces init");

		if (externalSystemLogIdList.isEmpty()) {
			return;
		}

		final Map<BCcDataId, Integer> statisticsMap = getTransactionalConcurrencyMediator()
				.execute(
						() -> cronosDAO.getMarketMandantExternalCronosSaleCountMap(
								externalSystemLogIdList,
								true),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"After proces init");
		List<BCcDataId> marketMandantIdList = statisticsMap.entrySet().stream()
				.filter(e -> e.getValue() != null && e.getValue() > 0)
				.sorted(Comparator.<Map.Entry<BCcDataId, Integer>>comparingInt(Map.Entry::getValue).reversed())
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());

		final Map<BCcDataId, Set<BCcDataId>> externalSystemLogMarketMandantMap = getTransactionalConcurrencyMediator()
				.execute(
						() -> externalSystemDAO.getExternalSystemLogMarketMandantMap(externalSystemLogIdList),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"External system log market mandant analysis");

		Set<BCcDataId> usedExternalSystemLogIdSet = new HashSet<>();
		Set<BCcDataId> globalExternalSystemLogIdSet = externalSystemLogMarketMandantMap.values().stream()
				.flatMap(Collection::stream)
				.filter(e -> !usedExternalSystemLogIdSet.add(e))
				.collect(Collectors.toSet());
		externalSystemLogMarketMandantMap.entrySet().stream()
				.filter(e -> !statisticsMap.containsKey(e.getKey())).forEach(e -> globalExternalSystemLogIdSet.addAll(e.getValue()));

		getParallelStreamProvider().executeParallelOperations(
				marketMandantIdList,
				aMarketMandantId -> {
					Set<BCcDataId> externalSystemLogIdSet = externalSystemLogMarketMandantMap.get(aMarketMandantId);
					if (externalSystemLogIdSet == null) {
						externalSystemLogIdSet = Collections.emptySet();
					}
					importProvider.afterImport(aSessionUser, aMarketMandantId, externalSystemLogIdSet);
					updateExternalSystemLogOperationState(externalSystemLogIdSet, globalExternalSystemLogIdSet);
				},
				aMarketMandantId -> {
					int externalCronosSaleCount = BCsCommonUtils.coalesce(statisticsMap.get(aMarketMandantId), 0);
					return "Cronos after import " + aMarketMandantId + ". Processed external sale count - " + externalCronosSaleCount;

				});

		updateExternalSystemLogOperationState(globalExternalSystemLogIdSet, Collections.emptySet());
	}

	private void updateExternalSystemLogOperationState(
			Set<BCcDataId> aExternalSystemLogIdSet,
			Set<BCcDataId> aExcludedExternalSystemLogIdSet) {

		if (aExternalSystemLogIdSet.isEmpty()) {
			return;
		}

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		getTransactionalConcurrencyMediator().execute(() -> {

			for (BCcDataId externalSystemLogId : aExternalSystemLogIdSet) {
				if (aExcludedExternalSystemLogIdSet.contains(externalSystemLogId)) {
					continue;
				}

				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						externalSystemLogId,
						LockMode.PESSIMISTIC_WRITE);
				externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.AFTER_PROCESS_FINISHED);
			}

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Update of the external system log operation state!");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

}
