package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterHistoryEO;

/**
 * <p>
 * Title: {@link BCcPlanningParameterTOResolver}
 * </p>
 * <p>
 * Description: Planning parameter TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.09.2021 13:49
 */
@Service
public class BCcPlanningParameterTOResolver extends BCcCommonTOResolver implements BCiPlanningParameterTOResolver {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Override
	public Long resolveAffectedCarCount(BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType, BCcDataId aPlanningParameterId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcPlanningParameterConditions planningParameterConditions = resolvePlanningParameterConditions(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);

		Long carCount = carDAO.getCarCount(
				planningParameterConditions.getValidityRange(),
				planningParameterConditions.getTransshipPointIdSet(),
				planningParameterConditions.getCarModelCodeSet(),
				planningParameterConditions.getCustomerCategorySet(),
				planningParameterConditions.getPrCodeSet(),
				planningParameterConditions.getNadinActionSet(),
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

		return carCount;
	}

	@Override
	public List<BCcDataId> resolveAffectedCarIdList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcPlanningParameterConditions planningParameterConditions = resolvePlanningParameterConditions(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);

		List<BCcDataId> carIdList = carDAO.getCarIdList(
				null,
				null,
				planningParameterConditions.getValidityRange(),
				null,
				null,
				planningParameterConditions.getTransshipPointIdSet(),
				planningParameterConditions.getCarModelCodeSet(),
				planningParameterConditions.getCustomerCategorySet(),
				null,
				planningParameterConditions.getPrCodeSet(),
				planningParameterConditions.getNadinActionSet(),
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

		return carIdList;
	}

	@Override
	public void updateChangedPlanningParameterDependentData(
			BCiSessionUser aSessionUser,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId,
			BCcProcessTask<BCcDataId> aProcessTask, BCiPlanningParameterResolver aPlanningParameterResolver) {

		BCcPlanningParameterConditions planningParameterConditions = getTransactionalConcurrencyMediator().execute(
				() -> resolveChangedConditions(
						aPlanningParameterDefinitionType,
						aPlanningParameterId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Parameter conditions");

		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Long carCount = getTransactionalConcurrencyMediator().execute(
				() -> carDAO.getCarCount(
						planningParameterConditions.getValidityRange(),
						planningParameterConditions.getTransshipPointIdSet(),
						planningParameterConditions.getCarModelCodeSet(),
						planningParameterConditions.getCustomerCategorySet(),
						planningParameterConditions.getPrCodeSet(),
						planningParameterConditions.getNadinActionSet(),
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
						null),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Car count");

		final BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, carCount);
		aProcessTask.setMessage(null);

		BCsConcurrencyUtils.executeInPagedBatch((BCcDataId aLastId, Integer aRecordCount) ->
						carDAO.getCarIdList(
								null,
								null,
								planningParameterConditions.getValidityRange(),
								null,
								null,
								planningParameterConditions.getTransshipPointIdSet(),
								planningParameterConditions.getCarModelCodeSet(),
								planningParameterConditions.getCustomerCategorySet(),
								null,
								planningParameterConditions.getPrCodeSet(),
								planningParameterConditions.getNadinActionSet(),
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
				aCarId -> {
					carCoreService.updateCarData(aSessionUser, aCarId, aPlanningParameterResolver);
					progressHolder.update();
				},
				1000,
				500, getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private BCcPlanningParameterConditions resolveChangedConditions(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType, BCcDataId aPlanningParameterId) {

		if (aPlanningParameterId == null) {
			return new BCcPlanningParameterConditions(null, null, null, null, null, null, null);
		}

		BCcPlanningParameterConditions planningParameterConditions = resolvePlanningParameterConditions(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);
		BCcPlanningParameterConditions planningParameterHistoryConditions = resolvePlanningParameterHistoryConditions(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);

		if (planningParameterHistoryConditions == null) {
			return planningParameterConditions;
		}

		BCcDateRange effectiveValidityRange = resolveEffectiveValidityRange(
				planningParameterConditions.getValidityRange(),
				planningParameterHistoryConditions.getValidityRange());

		Set<BCcDataId> transshipPointIdSet = resolveEffectiveCollections(
				planningParameterConditions.getTransshipPointIdSet(),
				planningParameterHistoryConditions.getTransshipPointIdSet(),
				HashSet::new);
		Set<Pair<BCnCarBrand, String>> carModelCodeSet = resolveEffectiveCollections(
				planningParameterConditions.getCarModelCodeSet(),
				planningParameterHistoryConditions.getCarModelCodeSet(),
				HashSet::new);
		Set<String> customerCategorySet = resolveEffectiveCollections(
				planningParameterConditions.getCustomerCategorySet(),
				planningParameterHistoryConditions.getCustomerCategorySet(),
				HashSet::new);
		Set<String> nadinActionSet = resolveEffectiveCollections(
				planningParameterConditions.getNadinActionSet(),
				planningParameterHistoryConditions.getNadinActionSet(),
				HashSet::new);
		Set<String> prCodeSet = resolveEffectiveCollections(
				planningParameterConditions.getPrCodeSet(),
				planningParameterHistoryConditions.getPrCodeSet(),
				HashSet::new);

		BCcPlanningParameterConditions effectivePlanningParameterConditions = new BCcPlanningParameterConditions(
				effectiveValidityRange != null ? effectiveValidityRange.getStartDate() : null,
				effectiveValidityRange != null ? effectiveValidityRange.getEndDate() : null,
				transshipPointIdSet,
				carModelCodeSet,
				customerCategorySet,
				prCodeSet,
				nadinActionSet);

		return effectivePlanningParameterConditions;
	}

	private BCcDateRange resolveEffectiveValidityRange(BCcDateRange aRange1, BCcDateRange aRange2) {

		if (aRange1 == null || aRange2 == null) {
			if (aRange1 == null) {
				return aRange2;
			}
			else {
				return aRange1;
			}
		}

		Date startDate;
		Date endDate;
		if (aRange1.getStartDate() == null || aRange2.getStartDate() == null) {
			startDate = null;
		}
		else {
			startDate = BCsCommonUtils.resolveMinValue(aRange1.getStartDate(), aRange2.getStartDate());
		}
		if (aRange1.getEndDate() == null || aRange2.getEndDate() == null) {
			endDate = null;
		}
		else {
			endDate = BCsCommonUtils.resolveMaxValue(aRange1.getEndDate(), aRange2.getEndDate());
		}
		return BCcDateRange.of(startDate, endDate);
	}

	private <T, S extends Collection<T>> S resolveEffectiveCollections(
			S aOriginalCollection,
			S aNewCollection,
			Supplier<S> aCollectionsSupplier) {

		if (aOriginalCollection == null || aOriginalCollection.isEmpty()) {
			return aNewCollection;
		}
		if (aNewCollection == null || aNewCollection.isEmpty()) {
			return aOriginalCollection;
		}

		S collection = aCollectionsSupplier.get();
		collection.addAll(aOriginalCollection);
		collection.addAll(aNewCollection);

		return collection;
	}

	private BCcPlanningParameterConditions resolvePlanningParameterConditions(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCcPlanningParameterConditions planningParameterConditions = processPlanningParameter(
				aPlanningParameterDefinitionType,
				aPlanningParameterId,
				this::resolvePlanningParameterConditions,
				this::resolvePlanningParameterConditions,
				this::resolvePlanningParameterConditions);

		return planningParameterConditions;
	}

	private BCcPlanningParameterConditions resolvePlanningParameterHistoryConditions(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCcPlanningParameterConditions planningParameterConditions = processPlanningParameter(
				aPlanningParameterDefinitionType,
				aPlanningParameterId,
				this::resolvePlanningParameterHistoryConditions,
				this::resolvePlanningParameterHistoryConditions,
				this::resolvePlanningParameterHistoryConditions);

		return planningParameterConditions;
	}

	private BCcPlanningParameterConditions resolvePlanningParameterConditions(BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {

		Set<Pair<BCnCarBrand, String>> carModelSet = aTransportPlanningParameterEO.getTransportPlanningParameterCarModelCollection().stream()
				.map(BCcTransportPlanningParameterCarModelEO::getCarModel)
				.map(e -> new ImmutablePair<>(e.getCarBrand(), e.getCarModelCode()))
				.collect(Collectors.toSet());

		Set<BCcDataId> transshipPointIdSet = null;
		if (aTransportPlanningParameterEO.getTransshipPoint() != null) {
			transshipPointIdSet = Set.of(aTransportPlanningParameterEO.getTransshipPoint().getTransshipPointId());
		}

		return new BCcPlanningParameterConditions(
				aTransportPlanningParameterEO.getValidSince(),
				aTransportPlanningParameterEO.getValidUntil(),
				transshipPointIdSet,
				carModelSet,
				null,
				null,
				null);
	}

	private BCcPlanningParameterConditions resolvePlanningParameterHistoryConditions(BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {

		BCcTransportPlanningParameterHistoryEO transportPlanningParameterHistoryEO = aTransportPlanningParameterEO.getTransportPlanningParameterHistoryCollection().stream()
				.sorted(Comparator.comparing(BCcTransportPlanningParameterHistoryEO::getChangedAt).reversed())
				.limit(2)
				.skip(1)
				.findFirst()
				.orElse(null);

		if (transportPlanningParameterHistoryEO == null) {
			return null;
		}

		Set<Pair<BCnCarBrand, String>> carModelCodeSet = transportPlanningParameterHistoryEO.getTransportPlanningParameterCarModelHistoryCollection().stream()
				.map(BCcTransportPlanningParameterCarModelHistoryEO::getCarModel)
				.map(e -> new ImmutablePair<>(e.getCarBrand(), e.getCarModelCode()))
				.collect(Collectors.toSet());

		Set<BCcDataId> transshipPointIdSet = null;
		if (transportPlanningParameterHistoryEO.getTransshipPoint() != null) {
			transshipPointIdSet = Set.of(transportPlanningParameterHistoryEO.getTransshipPoint().getTransshipPointId());
		}

		return new BCcPlanningParameterConditions(
				transportPlanningParameterHistoryEO.getValidSince(),
				transportPlanningParameterHistoryEO.getValidUntil(),
				transshipPointIdSet,
				carModelCodeSet,
				null,
				null,
				null);
	}

	private BCcPlanningParameterConditions resolvePlanningParameterConditions(BCcStockPlanningParameterEO aStockPlanningParameterEO) {

		Set<Pair<BCnCarBrand, String>> carModelCodeSet = aStockPlanningParameterEO.getStockPlanningParameterCarModelCollection().stream()
				.map(BCcStockPlanningParameterCarModelEO::getCarModel)
				.map(e -> new ImmutablePair<>(e.getCarBrand(), e.getCarModelCode()))
				.collect(Collectors.toSet());
		Set<String> customerCategorySet = customerCategoryCoreService.normalizeActiveCustomerCategoryData(
				aStockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection(),
				BCcStockPlanningParameterCustomerCategoryEO::getCustomerCategory,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> aCustomerCategoryInfo.getCustomerCategoryCode(),
				HashSet::new);

		return new BCcPlanningParameterConditions(
				aStockPlanningParameterEO.getValidSince(),
				aStockPlanningParameterEO.getValidUntil(),
				null,
				carModelCodeSet,
				customerCategorySet,
				null,
				null);
	}

	private BCcPlanningParameterConditions resolvePlanningParameterHistoryConditions(BCcStockPlanningParameterEO aStockPlanningParameterEO) {

		BCcStockPlanningParameterHistoryEO stockPlanningParameterHistoryEO = aStockPlanningParameterEO.getStockPlanningParameterHistoryCollection().stream()
				.sorted(Comparator.comparing(BCcStockPlanningParameterHistoryEO::getChangedAt).reversed())
				.limit(2)
				.skip(1)
				.findFirst()
				.orElse(null);

		if (stockPlanningParameterHistoryEO == null) {
			return null;
		}

		Set<Pair<BCnCarBrand, String>> carModelCodeSet = stockPlanningParameterHistoryEO.getStockPlanningParameterCarModelHistoryCollection().stream()
				.map(BCcStockPlanningParameterCarModelHistoryEO::getCarModel)
				.map(e -> new ImmutablePair<>(e.getCarBrand(), e.getCarModelCode()))
				.collect(Collectors.toSet());
		Set<String> customerCategorySet = customerCategoryCoreService.normalizeActiveCustomerCategoryData(
				stockPlanningParameterHistoryEO.getStockPlanningParameterCustomerCategoryHistoryCollection(),
				BCcStockPlanningParameterCustomerCategoryHistoryEO::getCustomerCategory,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> aCustomerCategoryInfo.getCustomerCategoryCode(),
				HashSet::new);

		return new BCcPlanningParameterConditions(
				stockPlanningParameterHistoryEO.getValidSince(),
				stockPlanningParameterHistoryEO.getValidUntil(),
				null,
				carModelCodeSet,
				customerCategorySet,
				null,
				null);
	}

	private BCcPlanningParameterConditions resolvePlanningParameterConditions(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		Set<String> customerCategorySet = customerCategoryCoreService.normalizeActiveCustomerCategoryData(
				aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection(),
				BCcCorrectionPlanningParameterCustomerCategoryEO::getCustomerCategory,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> aCustomerCategoryInfo.getCustomerCategoryCode(),
				HashSet::new);
		Set<String> prCodeSet = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterPrCodeCollection().stream().map(
				BCcCorrectionPlanningParameterPrCodeEO::getPrCode).collect(Collectors.toSet());
		Set<String> nadinActionSet = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream().map(e -> e.getExternalNadinActionDefinition().getNadinActionCode())
				.collect(Collectors.toSet());

		return new BCcPlanningParameterConditions(
				aCorrectionPlanningParameterEO.getValidSince(),
				aCorrectionPlanningParameterEO.getValidUntil(),
				null,
				null,
				customerCategorySet,
				prCodeSet,
				nadinActionSet);
	}

	private BCcPlanningParameterConditions resolvePlanningParameterHistoryConditions(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistoryEO = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterHistoryCollection().stream()
				.sorted(Comparator.comparing(BCcCorrectionPlanningParameterHistoryEO::getChangedAt).reversed())
				.limit(2)
				.skip(1)
				.findFirst()
				.orElse(null);

		if (correctionPlanningParameterHistoryEO == null) {
			return null;
		}

		Set<String> customerCategorySet = customerCategoryCoreService.normalizeActiveCustomerCategoryData(
				correctionPlanningParameterHistoryEO.getCorrectionPlanningParameterCustomerCategoryHistoryCollection(),
				BCcCorrectionPlanningParameterCustomerCategoryHistoryEO::getCustomerCategory,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> aCustomerCategoryInfo.getCustomerCategoryCode(),
				HashSet::new);
		Set<String> prCodeSet = correctionPlanningParameterHistoryEO.getCorrectionPlanningParameterPrCodeHistoryCollection().stream().map(
				BCcCorrectionPlanningParameterPrCodeHistoryEO::getPrCode).collect(Collectors.toSet());
		Set<String> nadinActionSet = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream().map(e -> e.getExternalNadinActionDefinition().getNadinActionCode())
				.collect(Collectors.toSet());

		return new BCcPlanningParameterConditions(
				correctionPlanningParameterHistoryEO.getValidSince(),
				correctionPlanningParameterHistoryEO.getValidUntil(),
				null,
				null,
				customerCategorySet,
				prCodeSet,
				nadinActionSet);
	}

	private <T> T processPlanningParameter(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId,
			Function<BCcTransportPlanningParameterEO, T> aTransportPlanningParameterProcessor,
			Function<BCcStockPlanningParameterEO, T> aStockPlanningParameterProcessor,
			Function<BCcCorrectionPlanningParameterEO, T> aCorrectionPlanningParameterEOTFunctionPlanningParameterProcessor) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		if (BCnPlanningParameterDefinitionType.TRANSPORT.equals(aPlanningParameterDefinitionType)) {
			BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			return aTransportPlanningParameterProcessor.apply(transportPlanningParameterEO);
		}
		if (BCnPlanningParameterDefinitionType.STOCK.equals(aPlanningParameterDefinitionType)) {
			BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			return aStockPlanningParameterProcessor.apply(stockPlanningParameterEO);
		}
		else if (BCnPlanningParameterDefinitionType.CORRECTION.equals(aPlanningParameterDefinitionType)) {
			BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			return aCorrectionPlanningParameterEOTFunctionPlanningParameterProcessor.apply(correctionPlanningParameterEO);
		}
		else {
			throw new IllegalArgumentException("Unsupported planning parameter type [" + aPlanningParameterDefinitionType + "]");
		}
	}

	@Override
	public BCiPlanningParameterCondition createPlanningParameterCondition(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		if (aPlanningParameterDefinitionType == null || aPlanningParameterId == null) {
			return new BCcPlanningParameterCondition(null, null, null);
		}

		if (BCnPlanningParameterDefinitionType.TRANSPORT.equals(aPlanningParameterDefinitionType)) {
			return new BCcPlanningParameterCondition(aPlanningParameterId, null, null);
		}
		if (BCnPlanningParameterDefinitionType.STOCK.equals(aPlanningParameterDefinitionType)) {
			return new BCcPlanningParameterCondition(null, aPlanningParameterId, null);
		}
		if (BCnPlanningParameterDefinitionType.CORRECTION.equals(aPlanningParameterDefinitionType)) {
			return new BCcPlanningParameterCondition(null, null, aPlanningParameterId);
		}

		throw new IllegalArgumentException("Unsupported definition type [" + aPlanningParameterDefinitionType + "]");
	}

	private static final class BCcPlanningParameterCondition implements BCiPlanningParameterCondition {

		private final BCcDataId transportPlanningParameterId;
		private final BCcDataId stockPlanningParameterId;
		private final BCcDataId correctionPlanningParameterId;

		private BCcPlanningParameterCondition(
				BCcDataId aTransportPlanningParameterId,
				BCcDataId aStockPlanningParameterId, BCcDataId aCorrectionPlanningParameterId) {
			transportPlanningParameterId = aTransportPlanningParameterId;
			stockPlanningParameterId = aStockPlanningParameterId;
			correctionPlanningParameterId = aCorrectionPlanningParameterId;
		}

		@Override
		public BCcDataId getTransportPlanningParameterId() {
			return transportPlanningParameterId;
		}

		@Override
		public BCcDataId getStockPlanningParameterId() {
			return stockPlanningParameterId;
		}

		@Override
		public BCcDataId getCorrectionPlanningParameterId() {
			return correctionPlanningParameterId;
		}
	}

	private static final class BCcPlanningParameterConditions {
		private final BCcDateRange validityRange;
		private final Set<BCcDataId> transshipPointIdSet;
		private final Set<Pair<BCnCarBrand, String>> carModelCodeSet;
		private final Set<String> customerCategorySet;
		private final Set<String> prCodeSet;
		private final Set<String> nadinActionSet;

		private BCcPlanningParameterConditions(
				Date aValidSince,
				Date aValidUntil,
				Set<BCcDataId> aTransshipPointIdSet,
				Set<Pair<BCnCarBrand, String>> aCarModelCodeSet,
				Set<String> aCustomerCategorySet,
				Set<String> aPrCodeSet,
				Set<String> aNadinActionSet) {

			validityRange = BCcDateRange.of(aValidSince, aValidUntil);
			transshipPointIdSet = aTransshipPointIdSet != null && aTransshipPointIdSet.isEmpty() ? null : aTransshipPointIdSet;
			carModelCodeSet = aCarModelCodeSet != null && aCarModelCodeSet.isEmpty() ? null : aCarModelCodeSet;
			customerCategorySet = aCustomerCategorySet != null && aCustomerCategorySet.isEmpty() ? null : aCustomerCategorySet;
			prCodeSet = aPrCodeSet != null && aPrCodeSet.isEmpty() ? null : aPrCodeSet;
			nadinActionSet = aNadinActionSet != null && aNadinActionSet.isEmpty() ? null : aNadinActionSet;
		}

		public BCcDateRange getValidityRange() {
			return validityRange;
		}

		public Set<BCcDataId> getTransshipPointIdSet() {
			return transshipPointIdSet;
		}

		public Set<Pair<BCnCarBrand, String>> getCarModelCodeSet() {
			return carModelCodeSet;
		}

		public Set<String> getCustomerCategorySet() {
			return customerCategorySet;
		}

		public Set<String> getPrCodeSet() {
			return prCodeSet;
		}

		public Set<String> getNadinActionSet() {
			return nadinActionSet;
		}
	}

}
