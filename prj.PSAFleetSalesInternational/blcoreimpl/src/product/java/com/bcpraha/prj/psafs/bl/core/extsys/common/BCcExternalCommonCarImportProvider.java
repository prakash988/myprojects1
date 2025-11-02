package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonCarImportProvider}
 * </p>
 * <p>
 * Description: External common car import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.01.2023 11:36
 */
public abstract class BCcExternalCommonCarImportProvider extends BCcExternalCommonImportProvider {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	private final Logger log = LoggerFactory.getLogger(BCcExternalCommonCarImportProvider.class);

	protected void updateCarModelSets(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		List<Integer> yearList = resolveCarModelSetYearList(aSessionUser, aMarketMandantId);
		for (Integer year : yearList) {
			List<BCcDataId> carModelSetIdList = getTransactionalConcurrencyMediator().execute(
					() -> BCsCommonUtils.logExecutionTime(() -> getCarCoreService().updateImportedCarModelSets(
									aSessionUser,
									aMarketMandantId,
									year),
							"Update imported car model sets [" + aMarketMandantId + "," + year + "]", getLog()),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Updates imported car model sets");

			for (BCcDataId carModelSetId : carModelSetIdList) {
				getTransactionalConcurrencyMediator().execute(
						() -> getProtocolCoreService().updateProtocolBaseConditionCarModels(
								aMarketMandantId,
								carModelSetId),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Updates customer contract conditions for [" + carModelSetId + "]");
			}
		}
	}

	private List<Integer> resolveCarModelSetYearList(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {

		List<Integer> carModelSetYearList = getTransactionalConcurrencyMediator().execute(
				() -> {
					BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

					return carModelDAO.getCarModelSetYearList(
							aMarketMandantId,
							BCnCarModelType.IMPORT,
							BCnProtocolState.ACTIVE);

				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "GEOS Import");

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);

		List<Integer> yearList = Stream.of(carModelSetYearList.stream(), Stream.of(currentYear))
				.flatMap(Function.identity())
				.distinct()
				.sorted()
				.collect(Collectors.toList());

		return yearList;

	}

	protected void updateCarModels(BCcDataId aMarketMandantId, Collection<BCcDataId> aExternalSystemLogIdCollection) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		Set<BCcDataId> relevantCarModelIdSet = getTransactionalConcurrencyMediator().execute(
				() -> {
					List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(aMarketMandantId);
					List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
							aMarketMandantId,
							null,
							null,
							aExternalSystemLogIdCollection,
							null,
							null);

					Set<BCcDataId> carModelIdSet = BCsCommonUtils.logExecutionTime(() -> carModelHelper.resolveRelevantCarModels(
									carModelList,
									externalCarModelVersionList,
									aCarModelEO -> !aCarModelEO.isCarModelVersionDataGenerated() || !aCarModelEO.isCarModelOptionDataGenerated()),
							"Resolve relevant car models", log);

					log.info("Car model update [" + aMarketMandantId + "]. Relevant car model version count : [" + externalCarModelVersionList.size()
							+ "][Relevant car model count :" + carModelIdSet.size() + "]");

					return carModelIdSet;
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"GEOS Import - Update car models");

		Set<BCcDataId> carModelIdSetWithUpdatedOptions = new HashSet<>();
		executeInSkippableBatch(relevantCarModelIdSet, aBuffer -> aBuffer.forEach(e -> {
					BCcCarModelEO carModelEO = carModelDAO.getCarModel(e, LockMode.NONE);
					boolean updateProtocolBaseConditionOptions = carCoreService.updateCarModelVersionsAndOptions(
							carModelEO.getCarModelId(),
							false);
					if (updateProtocolBaseConditionOptions) {
						carModelIdSetWithUpdatedOptions.add(carModelEO.getCarModelId());
					}
				}),
				100,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

		executeInSkippableBatch(
				carModelIdSetWithUpdatedOptions,
				aBuffer -> protocolCoreService.updateProtocolBaseConditionOptions(aBuffer),
				100,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	/* HPTASK simon.kohout 22.02.2023 16:28 move to BCsConcurrencyUtils */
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
				log.error("Batch processing failed. Records will be processed one at a time", aBatchException);

				for (T item : aBuffer) {
					try {
						aTransactionalConcurrencyMediator.execute(
								() -> aFunction.accept(List.of(item)),
								aCommandType,
								"BATCH OPERATION");

					}
					catch (Throwable aRecordException) {
						log.error("Record processing failed. Record will be skipped [" + item + "]!", aRecordException);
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

		if (buffer.size() > 0) {
			command.accept(buffer);
		}
	}

	/**
	 * @return car core
	 */
	protected final BCiCarCoreService getCarCoreService() {
		return carCoreService;
	}

	/**
	 * @return car model helper
	 */
	protected final BCcCarModelHelper getCarModelHelper() {
		return carModelHelper;
	}

	/**
	 * @return protocol core service
	 */
	protected final BCiProtocolCoreService getProtocolCoreService() {
		return protocolCoreService;
	}

	/**
	 * @return get log
	 */
	protected final Logger getLog() {
		return log;
	}

}
