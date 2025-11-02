package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationCommonStrategy}
 * </p>
 * <p>
 * Description: Protocol solicitation common strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 16:28
 */
public abstract class BCcProtocolSolicitationCommonStrategy extends BCcCommonTOResolver implements BCiProtocolSolicitationStrategy {

	protected abstract Date resolveReferenceDate();

	protected List<BCcProtocolEO> resolveProtocolList(BCcDataId aMarketMandantId, BCcDataId aCustomerId, Date aReferenceDate) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				aMarketMandantId,
				null,
				aCustomerId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aReferenceDate),
				BCcDateRange.of(aReferenceDate, null),
				null,
				null,
				BCnProtocolLevel.LOCAL,
				BCnProtocolSalesType.INDIRECT,
				BCnProtocolCarModelSetType.STANDARD,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.getOpenStates());
		return protocolList;
	}

	protected BCiProtocolSolicitationCarPoolData resolveLastSolicitationCarPoolData(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction();
		BCcCustomerEO customerEO = protocolSolicitationTransactionEO.getCustomer();

		Set<BCcCarBrandKey> carBrandKeySet = resolveDefaultCarBrandKeySet(aProtocolSolicitationEO);
		Set<BCcCarSegmentEO> carSegmentSet = resolveDefaultCarSegmentSet(aProtocolSolicitationEO);

		List<BCcProtocolRequestSolicitationEO> protocolRequestSolicitationList = protocolDAO.getProtocolRequestSolicitationList(
				aProtocolSolicitationEO.getMarketMandantId(),
				null,
				customerEO.getCustomerId(),
				null,
				null,
				true,
				null,
				null,
				true,
				1);

		Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> carCountMap = new HashMap<>();
		AtomicInteger totalCarCount = new AtomicInteger();
		if (!protocolRequestSolicitationList.isEmpty()) {
			BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolRequestSolicitationList.get(0);
			BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
			if (protocolSolicitationEO != null) {

				protocolSolicitationEO.getProtocolSolicitationCarPoolCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getCarPoolType(), e.getProtocolSolicitation().getCarPoolType()))
						.forEach(e -> {
							BCcCarBrandKey carBrandKey = new BCcCarBrandKey(e.getCarBrand(), e.getCarBrandName(), e.isOtherCarBrands());

							carSegmentSet.add(e.getCarSegment());
							carBrandKeySet.add(carBrandKey);
							carCountMap.put(Pair.of(carBrandKey, e.getCarSegment()), e.getCarCount());

							if (e.getCarCount() != null) {
								totalCarCount.addAndGet(e.getCarCount());
							}
						});

			}

		}

		BCcProtocolSolicitationCarPoolData carPoolData = new BCcProtocolSolicitationCarPoolData(
				carBrandKeySet,
				carSegmentSet,
				totalCarCount.get(),
				carCountMap);
		return carPoolData;
	}

	protected Set<BCcCarBrandKey> resolveDefaultCarBrandKeySet(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Integer year = BCsDateTimeUtils.createYearOfDate(
				aProtocolSolicitationEO.getReferenceDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		List<BCcCarBrandEO> sortedCarBrandList = carDAO.getSortedCarBrandList(aProtocolSolicitationEO.getMarketId(), year);
		Set<BCcCarBrandKey> carBrandKeySet = sortedCarBrandList.stream().map(BCcCarBrandKey::new).collect(Collectors.toSet());
		carBrandKeySet.add(new BCcCarBrandKey(null, null, true));

		return carBrandKeySet;
	}

	protected Set<BCcCarSegmentEO> resolveDefaultCarSegmentSet(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Integer year = BCsDateTimeUtils.createYearOfDate(
				aProtocolSolicitationEO.getReferenceDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		List<BCcCarSegmentEO> carSegmentList = carDAO.getSortedCarSegmentList(year, null, true);
		return new HashSet<>(carSegmentList);
	}

	protected List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> resolveRelevantCarModelList(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO) {

		if (aProtocolBaseConditionEO == null) {
			return Collections.emptyList();
		}

		List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> carModelList = aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.filter(e -> e.getProtocol() == null || BCsObjectUtils.objectsEqual(aProtocolEO, e.getProtocol()))
				.map(e -> Pair.of(e.getCarModel(), e))
				.collect(Collectors.toList());

		return carModelList;
	}

	protected static class BCcProtocolSolicitationBaseData implements BCiProtocolSolicitationBaseData {

		private final BCcMarketMandantEO marketMandant;
		private final BCnProtocolSolicitationType protocolSolicitationType;
		private final Date referenceDate;
		private final BCcProtocolTypeEO protocolType;
		private final BCcScoringGroupEO scoringGroup;
		private final BCcProtocolBaseConditionEO protocolBaseCondition;
		private final BCcProtocolEO protocol;
		private final BCcPromoCodeEO promoCode;
		private final boolean isForcedManualSolicitation;
		private final boolean isCarModelDataCommitRequired;

		protected BCcProtocolSolicitationBaseData(
				BCcMarketMandantEO aMarketMandant, BCnProtocolSolicitationType aProtocolSolicitationType,
				Date aReferenceDate, BCcProtocolTypeEO aProtocolType,
				BCcScoringGroupEO aScoringGroup,
				BCcProtocolBaseConditionEO aProtocolBaseCondition,
				BCcProtocolEO aProtocol,
				BCcPromoCodeEO aPromoCode,
				boolean aIsForcedManualSolicitation,
				boolean aIsCarModelDataCommitRequired) {
			marketMandant = aMarketMandant;
			protocolSolicitationType = aProtocolSolicitationType;
			referenceDate = aReferenceDate;
			protocolType = aProtocolType;
			scoringGroup = aScoringGroup;
			protocolBaseCondition = aProtocolBaseCondition;
			protocol = aProtocol;
			promoCode = aPromoCode;
			isForcedManualSolicitation = aIsForcedManualSolicitation;
			isCarModelDataCommitRequired = aIsCarModelDataCommitRequired;
		}

		@Override
		public BCcMarketMandantEO getMarketMandant() {
			return marketMandant;
		}

		@Override
		public BCnProtocolSolicitationType getProtocolSolicitationType() {
			return protocolSolicitationType;
		}

		@Override
		public Date getReferenceDate() {
			return referenceDate;
		}

		public BCcProtocolTypeEO getProtocolType() {
			return protocolType;
		}

		@Override
		public BCcScoringGroupEO getScoringGroup() {
			return scoringGroup;
		}

		@Override
		public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
			return protocolBaseCondition;
		}

		@Override
		public BCcProtocolEO getProtocol() {
			return protocol;
		}

		@Override
		public BCcPromoCodeEO getPromoCode() {
			return promoCode;
		}

		@Override
		public boolean isForcedManualSolicitation() {
			return isForcedManualSolicitation;
		}

		@Override
		public boolean isCarModelDataCommitRequired() {
			return isCarModelDataCommitRequired;
		}
	}

	protected static class BCcProtocolSolicitationCarPoolData implements BCiProtocolSolicitationCarPoolData {

		private final Set<BCcCarBrandKey> carBrandSet;
		private final Set<BCcCarSegmentEO> carSegmentSet;
		private final Integer totalCarCount;
		private final Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> carCountMap;

		protected BCcProtocolSolicitationCarPoolData(
				Set<BCcCarBrandKey> aCarBrandSet,
				Set<BCcCarSegmentEO> aCarSegmentSet,
				Integer aTotalCarCount, Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> aCarCountMap) {
			carBrandSet = aCarBrandSet;
			carSegmentSet = aCarSegmentSet;
			totalCarCount = aTotalCarCount;
			carCountMap = aCarCountMap;
		}

		@Override
		public Set<BCcCarBrandKey> getCarBrandSet() {
			return carBrandSet;
		}

		@Override
		public Set<BCcCarSegmentEO> getCarSegmentSet() {
			return carSegmentSet;
		}

		@Override
		public Integer getTotalCarCount() {
			return totalCarCount;
		}

		@Override
		public Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> getCarCountMap() {
			return carCountMap;
		}
	}
}
