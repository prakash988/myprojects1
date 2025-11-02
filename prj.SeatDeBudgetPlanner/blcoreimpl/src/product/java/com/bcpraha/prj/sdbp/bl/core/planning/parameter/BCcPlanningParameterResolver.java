package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcCorrectionPlanningParameterCache;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcCorrectionPlanningParameterCacheValue;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcStockPlanningParameterCache;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcStockPlanningParameterCacheValue;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcTransportPlanningParameterCache;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache.BCcTransportPlanningParameterCacheValue;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;

/**
 * <p>
 * Title: {@link BCcPlanningParameterResolver}
 * </p>
 * <p>
 * Description: Planning Parameter Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.09.2021 15:58
 */
@Component
@Scope(value = "prototype")
public class BCcPlanningParameterResolver implements BCiPlanningParameterResolver {

	@Autowired
	private BCiDaoManager daoManager;

	private BCcStockPlanningParameterCache stockPlanningParameterCache = null;
	private BCcTransportPlanningParameterCache transportPlanningParameterCache = null;
	private BCcCorrectionPlanningParameterCache correctionPlanningParameterCache = null;

	private final Map<Pair<BCnCarBrand, String>, BCcDataId> carModelMap = new HashMap<>();
	private final Map<String, BCcDataId> customerCategoryMap = new HashMap<>();

	/**
	 * Constructs {@link BCcPlanningParameterResolver}
	 */
	public BCcPlanningParameterResolver() {
	}

	@Override
	public BCiPlanningParameter resolvePlanningParameter(
			BCnCarBrand aCarBrand,
			String aCarLineCode,
			String aCarModelCode,
			String aCarModelExtensionCode,
			String aCustomerCategoryCode,
			BCcDataId aTransshipPointId,
			List<String> aPrCodeList,
			List<String> aNadinActionList,
			Date aRelevantDate) {

		BCcDataId carModelId = null;
		if (aCarBrand != null && aCarLineCode != null) {
			Pair<BCnCarBrand, String> carModelIdent = ImmutablePair.of(aCarBrand, aCarLineCode);
			carModelId = carModelMap.get(carModelIdent);
			if (carModelId == null) {

				if (!carModelMap.containsKey(carModelIdent)) {
					BCiCarDAO carDAO = daoManager.getCarDAO();

					BCcCarModelEO carModelEO = carDAO.findCarModel(aCarBrand, aCarLineCode);
					carModelId = carModelEO == null ? null : carModelEO.getCarModelId();
					carModelMap.put(carModelIdent, carModelId);
				}
			}
		}

		BCcDataId customerCategoryId = null;
		if (aCustomerCategoryCode != null) {
			customerCategoryId = customerCategoryMap.get(aCustomerCategoryCode);
			if (customerCategoryId == null) {

				if (!customerCategoryMap.containsKey(aCustomerCategoryCode)) {
					BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

					BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();
					BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = customerDAO.findEffectiveCustomerCategoryStructure(
							customerCategoryStructureEO.getCustomerCategoryStructureId(),
							aCustomerCategoryCode);
					customerCategoryId =
							effectiveCustomerCategoryStructureEO == null ? null : effectiveCustomerCategoryStructureEO.getCustomerCategoryId();
					customerCategoryMap.put(aCustomerCategoryCode, customerCategoryId);
				}
			}
		}

		return resolvePlanningParameter(
				carModelId,
				aCarModelCode,
				aCarModelExtensionCode,
				customerCategoryId,
				aTransshipPointId,
				aPrCodeList,
				aNadinActionList,
				aRelevantDate);
	}

	@Override
	public BCiPlanningParameter resolvePlanningParameter(
			BCcDataId aCarModelId,
			String aCarModelCode,
			String aCarModelExtensionCode,
			BCcDataId aCustomerCategoryId,
			BCcDataId aTransshipPointId,
			List<String> aPrCodeList,
			List<String> aNadinActionList,
			Date aRelevantDate) {

		if (stockPlanningParameterCache == null) {
			initCache();
		}
		BCcStockPlanningParameterCacheValue stockPlanningParameterCacheValue = stockPlanningParameterCache.getStockPlanningParameter(
				aCarModelId,
				aCustomerCategoryId,
				aRelevantDate);
		BCcTransportPlanningParameterCacheValue transportPlanningParameterCacheValue = transportPlanningParameterCache.getTransportPlanningParameter(
				aCarModelId,
				aTransshipPointId,
				aRelevantDate);
		List<BCcCorrectionPlanningParameterCacheValue> correctionPlanningParameterList = correctionPlanningParameterCache.getCorrectionPlanningParameterList(
				aCustomerCategoryId,
				aPrCodeList,
				aNadinActionList,
				aCarModelCode,
				aCarModelExtensionCode,
				aRelevantDate);

		return resolvePlanningParameter(
				stockPlanningParameterCacheValue,
				transportPlanningParameterCacheValue,
				correctionPlanningParameterList);
	}

	private void initCache() {
		stockPlanningParameterCache = createStockPlanningParameterCache();
		transportPlanningParameterCache = createTransportPlanningParameterCache();
		correctionPlanningParameterCache = createCorrectionPlanningParameterCache();
	}

	private BCcStockPlanningParameterCache createStockPlanningParameterCache() {

		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		List<BCcStockPlanningParameterEO> stockPlanningParameterList = planningParameterDAO.getStockPlanningParameterList(true);

		List<BCcDateRange> stockParameterDateRangeList = getParameterDateRangeList(
				stockPlanningParameterList,
				BCcStockPlanningParameterEO::getValidSince,
				BCcStockPlanningParameterEO::getValidUntil);

		return new BCcStockPlanningParameterCache(
				stockParameterDateRangeList,
				aKey -> resolveStockPlanningParameterCacheValue(planningParameterDAO.findStockPlanningParameter(
						aKey.getCarModelId(),
						aKey.getCustomerCategoryId(),
						aKey.getRelevantDate(),
						true)),
				aKey -> resolveStockPlanningParameterCacheValue(
						planningParameterDAO.findStockPlanningParameter(aKey.getCarModelId(), null, aKey.getRelevantDate(), true)),
				aKey -> resolveStockPlanningParameterCacheValue(
						planningParameterDAO.findStockPlanningParameter(null, null, aKey.getRelevantDate(), true)),
				aKey -> resolveStockPlanningParameterCacheValue(
						planningParameterDAO.getDefaultStockPlanningParameter()));
	}

	private BCcTransportPlanningParameterCache createTransportPlanningParameterCache() {

		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		List<BCcTransportPlanningParameterEO> transportPlanningParameterList = planningParameterDAO.getTransportPlanningParameterList(
				true);

		List<BCcDateRange> transportParameterDateRangeList = getParameterDateRangeList(
				transportPlanningParameterList,
				BCcTransportPlanningParameterEO::getValidSince,
				BCcTransportPlanningParameterEO::getValidUntil);

		return new BCcTransportPlanningParameterCache(
				transportParameterDateRangeList,
				aKey -> resolveTransportPlanningParameterCacheValue(
						planningParameterDAO.findTransportPlanningParameter(
								aKey.getCarModelId(),
								aKey.getTransshipPointId(),
								aKey.getRelevantDate(),
								true)),
				aKey -> resolveTransportPlanningParameterCacheValue(
						planningParameterDAO.findTransportPlanningParameter(aKey.getCarModelId(), null, aKey.getRelevantDate(), true)),
				aKey -> resolveTransportPlanningParameterCacheValue(
						planningParameterDAO.findTransportPlanningParameter(null, null, aKey.getRelevantDate(), true)),
				aKey -> resolveTransportPlanningParameterCacheValue(
						planningParameterDAO.getDefaultTransportPlanningParameter()));
	}

	private BCcCorrectionPlanningParameterCache createCorrectionPlanningParameterCache() {

		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		List<BCcCorrectionPlanningParameterEO> customerCategoryCorrectionPlanningParameterList = planningParameterDAO.getCorrectionPlanningParameterList(
				true,
				BCnPlanningParameterDiscriminator.CUSTOMER_CATEGORY);
		List<BCcDateRange> customerCategoryCorrectionParameterDateRangeList = getParameterDateRangeList(
				customerCategoryCorrectionPlanningParameterList,
				BCcCorrectionPlanningParameterEO::getValidSince,
				BCcCorrectionPlanningParameterEO::getValidUntil);

		List<BCcCorrectionPlanningParameterEO> nadinActionCorrectionPlanningParameterList = planningParameterDAO.getCorrectionPlanningParameterList(
				true,
				BCnPlanningParameterDiscriminator.NADIN_ACTION);
		List<BCcDateRange> nadinActionCorrectionParameterDateRangeList = getParameterDateRangeList(
				nadinActionCorrectionPlanningParameterList,
				BCcCorrectionPlanningParameterEO::getValidSince,
				BCcCorrectionPlanningParameterEO::getValidUntil);

		List<BCcCorrectionPlanningParameterEO> prCodeCorrectionPlanningParameterList = planningParameterDAO.getCorrectionPlanningParameterList(
				true,
				BCnPlanningParameterDiscriminator.PR_CODE);
		List<BCcDateRange> prCodeCorrectionParameterDateRangeList = getParameterDateRangeList(
				prCodeCorrectionPlanningParameterList,
				BCcCorrectionPlanningParameterEO::getValidSince,
				BCcCorrectionPlanningParameterEO::getValidUntil);

		List<BCcCorrectionPlanningParameterEO> carModelCorrectionPlanningParameterList = planningParameterDAO.getCorrectionPlanningParameterList(
				true,
				BCnPlanningParameterDiscriminator.CAR_MODEL);
		List<BCcDateRange> carModelCorrectionParameterDateRangeList = getParameterDateRangeList(
				carModelCorrectionPlanningParameterList,
				BCcCorrectionPlanningParameterEO::getValidSince,
				BCcCorrectionPlanningParameterEO::getValidUntil);

		return new BCcCorrectionPlanningParameterCache(
				customerCategoryCorrectionParameterDateRangeList,
				nadinActionCorrectionParameterDateRangeList,
				prCodeCorrectionParameterDateRangeList,
				carModelCorrectionParameterDateRangeList,
				aKey -> resolveCorrectionPlanningParameterCacheValue(planningParameterDAO.findCorrectionPlanningParameter(
						BCnPlanningParameterDiscriminator.CUSTOMER_CATEGORY,
						aKey.getType(),
						aKey.getCustomerCategoryId(),
						null,
						null,
						null,
						null,
						aKey.getRelevantDate(),
						true)),
				aKey -> resolveCorrectionPlanningParameterCacheValue(planningParameterDAO.findCorrectionPlanningParameter(
						BCnPlanningParameterDiscriminator.NADIN_ACTION,
						aKey.getType(),
						null,
						aKey.getNadinAction(),
						null,
						null,
						null,
						aKey.getRelevantDate(),
						true)),
				aKey -> resolveCorrectionPlanningParameterCacheValue(planningParameterDAO.findCorrectionPlanningParameter(
						BCnPlanningParameterDiscriminator.PR_CODE,
						aKey.getType(),
						null,
						null,
						aKey.getPrCode(),
						null,
						null,
						aKey.getRelevantDate(),
						true)),
				aKey -> resolveCorrectionPlanningParameterCacheValue(planningParameterDAO.findCorrectionPlanningParameter(
						BCnPlanningParameterDiscriminator.CAR_MODEL,
						aKey.getType(),
						null,
						null,
						null,
						aKey.getCarModelCode(),
						aKey.getCarModelExtensionCode(),
						aKey.getRelevantDate(),
						true)));
	}

	private <PlanningParameter> List<BCcDateRange> getParameterDateRangeList(
			List<PlanningParameter> aPlanningParameterList,
			Function<PlanningParameter, Date> aValidSinceGetter,
			Function<PlanningParameter, Date> aValidUntilGetter) {

		Set<Pair<Date, Boolean>> dateSet = new HashSet<>();

		for (PlanningParameter planningParameter : aPlanningParameterList) {
			if (aValidSinceGetter.apply(planningParameter) != null) {
				dateSet.add(new ImmutablePair<>(BCsCommonUtils.normalizeValidSince(aValidSinceGetter.apply(planningParameter)), true));
			}
			if (aValidUntilGetter.apply(planningParameter) != null) {
				dateSet.add(new ImmutablePair<>(BCsCommonUtils.normalizeValidUntil(aValidUntilGetter.apply(planningParameter)), false));
			}
		}

		if (dateSet.isEmpty()) {
			return Collections.singletonList(null);
		}

		List<BCcDateRange> ret = new ArrayList<>();

		List<Pair<Date, Boolean>> sortedDateList = dateSet.stream()
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList());

		Date firstDate = sortedDateList.get(0).getLeft();
		boolean isFirstSince = sortedDateList.get(0).getRight();

		firstDate = isFirstSince
				? BCsCommonUtils.normalizeValidUntil(firstDate, -1)
				: firstDate;

		ret.add(BCcDateRange.of(null, firstDate));

		for (int i = 0; i < sortedDateList.size() - 1; i++) {
			Date currDate = sortedDateList.get(i).getLeft();
			boolean isCurrSince = sortedDateList.get(i).getRight();

			Date nextDate = sortedDateList.get(i + 1).getLeft();
			boolean isNextSince = sortedDateList.get(i + 1).getRight();

			if (!isCurrSince && isNextSince && currDate != null && nextDate != null) {
				if (BCsCommonUtils.daysCountBetween(currDate, nextDate) == 1) {
					continue;
				}
			}

			Date periodValidSince = isCurrSince
					? currDate
					: BCsCommonUtils.normalizeValidSince(currDate, 1);
			Date periodValidUntil = isNextSince
					? BCsCommonUtils.normalizeValidUntil(nextDate, -1)
					: nextDate;

			ret.add(BCcDateRange.of(periodValidSince, periodValidUntil));
		}

		Date lastDate = sortedDateList.get(sortedDateList.size() - 1).getLeft();
		boolean isLastSince = sortedDateList.get(sortedDateList.size() - 1).getRight();

		lastDate = isLastSince
				? lastDate
				: BCsCommonUtils.normalizeValidSince(lastDate, 1);

		ret.add(BCcDateRange.of(lastDate, null));

		return ret;
	}

	private BCcStockPlanningParameterCacheValue resolveStockPlanningParameterCacheValue(
			BCcStockPlanningParameterEO aStockPlanningParameterEO) {

		if (aStockPlanningParameterEO == null) {
			return null;
		}

		return new BCcStockPlanningParameterCacheValue(
				aStockPlanningParameterEO.getStockPlanningParameterId(),
				aStockPlanningParameterEO.getStockInDays(),
				aStockPlanningParameterEO.getValidSince(),
				aStockPlanningParameterEO.getValidUntil());
	}

	private BCcTransportPlanningParameterCacheValue resolveTransportPlanningParameterCacheValue(
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {

		if (aTransportPlanningParameterEO == null) {
			return null;
		}

		return new BCcTransportPlanningParameterCacheValue(
				aTransportPlanningParameterEO.getTransportPlanningParameterId(),
				aTransportPlanningParameterEO.getTransitInDays(),
				aTransportPlanningParameterEO.getTransshipInDays(),
				aTransportPlanningParameterEO.getTransitToDealerInDays(),
				aTransportPlanningParameterEO.getValidSince(),
				aTransportPlanningParameterEO.getValidUntil());
	}

	private BCcCorrectionPlanningParameterCacheValue resolveCorrectionPlanningParameterCacheValue(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		if (aCorrectionPlanningParameterEO == null) {
			return null;
		}

		return new BCcCorrectionPlanningParameterCacheValue(
				aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId(),
				aCorrectionPlanningParameterEO.getPlanningParameterType(),
				aCorrectionPlanningParameterEO.getCorrectionInDays(),
				aCorrectionPlanningParameterEO.getValidSince(),
				aCorrectionPlanningParameterEO.getValidUntil());
	}

	private BCiPlanningParameter resolvePlanningParameter(
			BCcStockPlanningParameterCacheValue aStockPlanningParameterCacheValue,
			BCcTransportPlanningParameterCacheValue aTransportPlanningParameterCacheValue,
			List<BCcCorrectionPlanningParameterCacheValue> aCorrectionPlanningParameter) {

		int stockInDays = aStockPlanningParameterCacheValue.getStockInDays();
		int transitInDays = aTransportPlanningParameterCacheValue.getTransitInDays();
		int transshipInDays = aTransportPlanningParameterCacheValue.getTransshipInDays();
		int transitToDealerInDays = aTransportPlanningParameterCacheValue.getTransitToDealerInDays();

		List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> stockInDaysCorrectionList = new ArrayList<>();
		List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> transitInDaysCorrectionList = new ArrayList<>();
		List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> transshipInDaysCorrectionList = new ArrayList<>();
		List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> transitToDealerInDaysCorrectionList = new ArrayList<>();

		for (BCcCorrectionPlanningParameterCacheValue correctionPlanningParameterCacheValue : aCorrectionPlanningParameter) {
			BCiPlanningParameter.BCiPlanningParameterCorrectionValue correctionValue = new BCcPlanningParameterCorrectionValue(
					correctionPlanningParameterCacheValue.getCorrectionValue(),
					correctionPlanningParameterCacheValue.getCorrectionPlanningParameterId());

			switch (correctionPlanningParameterCacheValue.getPlanningParameterType()) {
			case STOCK:
				stockInDaysCorrectionList.add(correctionValue);
				break;
			case TRANSIT:
				transitInDaysCorrectionList.add(correctionValue);
				break;
			case TRANSSHIP:
				transshipInDaysCorrectionList.add(correctionValue);
				break;
			case TRANSIT_TO_DEALER:
				transitToDealerInDaysCorrectionList.add(correctionValue);
				break;
			default:
				throw new IllegalStateException(
						"Unknown planning parameter type: " + correctionPlanningParameterCacheValue.getPlanningParameterType());
			}
		}

		BCcPlanningParameterValue stockPlanningParameterValue = new BCcPlanningParameterValue(
				stockInDays,
				BCnPlanningParameterDefinitionType.STOCK,
				aStockPlanningParameterCacheValue.getStockPlanningParameterId(),
				stockInDaysCorrectionList);

		BCcPlanningParameterValue transitPlanningParameterValue = new BCcPlanningParameterValue(
				transitInDays,
				BCnPlanningParameterDefinitionType.TRANSPORT,
				aTransportPlanningParameterCacheValue.getTransportPlanningParameterId(),
				transitInDaysCorrectionList);

		BCcPlanningParameterValue transshipPlanningParameterValue = new BCcPlanningParameterValue(
				transshipInDays,
				BCnPlanningParameterDefinitionType.TRANSPORT,
				aTransportPlanningParameterCacheValue.getTransportPlanningParameterId(),
				transshipInDaysCorrectionList);

		BCcPlanningParameterValue transitToDealerPlanningParameterValue = new BCcPlanningParameterValue(
				transitToDealerInDays,
				BCnPlanningParameterDefinitionType.TRANSPORT,
				aTransportPlanningParameterCacheValue.getTransportPlanningParameterId(),
				transitToDealerInDaysCorrectionList);

		return new BCcPlanningParameter(
				stockPlanningParameterValue,
				transitPlanningParameterValue,
				transshipPlanningParameterValue,
				transitToDealerPlanningParameterValue);
	}

}
