package com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2019;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupra2019EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition "Spring 2018" evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 13. 4. 2017 16:45:16
 */
public abstract class BCcSalesCompetitionCupra2019EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private static final Map<String, Set<Set<String>>> VALID_CAR_MODEL_PREFIX_MAP;

	static {

		VALID_CAR_MODEL_PREFIX_MAP = Map.of(
				"KN2", Collections.emptySet(),
				"KH76", Collections.emptySet(),
				"KJ1", Stream.of(
						Stream.of("PBX", "PMN").collect(Collectors.toSet()),
						Stream.of("PBX", "PML").collect(Collectors.toSet()))
						.collect(Collectors.toSet()),
				"KJ7", Stream.of(
						Stream.of("PBX", "RNB", "P3A").collect(Collectors.toSet()),
						Stream.of("PBX", "RNA", "P3A").collect(Collectors.toSet()),
						Stream.of("PBX", "PML", "P3A").collect(Collectors.toSet())
				).collect(Collectors.toSet()));
	}

	/**
	 * Constructs {@link BCcSalesCompetitionCupra2019EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupra2019EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected BCnUserRole[] getRequiredUserRoles() {
		return REQUIRED_USER_ROLES;
	}

	@Override
	protected String getRemainingPointsToWinLabel() {
		return "Zu Platz 5 fehlen";
	}

	@Override
	protected boolean isCoinsSupported() {
		return true;
	}

	@Override
	protected boolean isCoinsVisible() {
		return true;
	}

	@Override
	protected boolean isLotterySupported() {
		return true;
	}

	@Override
	protected boolean isLotteryTicketVisible() {
		return false;
	}

	@Override
	protected boolean isEarlierSaleRegistrationValid() {
		return false;
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {

		Set<String> validCustomerCategorySet = resolveValidCustomerCategorySet();

		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();
		Set<String> carLineCodesWithoutLimitation = new HashSet<>();

		for (Map.Entry<String, Set<Set<String>>> entry : VALID_CAR_MODEL_PREFIX_MAP.entrySet()) {
			Set<Set<String>> prCodeCombinationSet = entry.getValue();
			if (prCodeCombinationSet.isEmpty()) {
				carLineCodesWithoutLimitation.add(entry.getKey());
			}
			else {
				for (Set<String> prCodeSet : prCodeCombinationSet) {
					restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
							new BCcgdSaleRegistrationValidityRestrictionOTO(),
							getGlobalSellingStartDate(),
							getGlobalSellingEndDate(),
							null,
							new HashSet<>(validCustomerCategorySet),
							Collections.singleton(entry.getKey()),
							null,
							prCodeSet,
							null));
				}
			}
		}

		if (!carLineCodesWithoutLimitation.isEmpty()) {
			restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
					new BCcgdSaleRegistrationValidityRestrictionOTO(),
					getGlobalSellingStartDate(),
					getGlobalSellingEndDate(),
					null,
					new HashSet<>(validCustomerCategorySet),
					carLineCodesWithoutLimitation,
					null,
					null,
					null));
		}

		return restrictionSet;
	}

	@Override
	protected boolean resolveIsCarModelValid(
			BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		String carModelCode = aSaleRegistrationEO.getCarModelCode();
		if (carModelCode == null) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, null);
			return false;
		}

		Set<Set<String>> requiredPrCodeCombinationSet = resolveRequiredPrCodeCombinationSet(carModelCode);
		if (requiredPrCodeCombinationSet == null) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
			return false;
		}

		if (requiredPrCodeCombinationSet.isEmpty()) {
			return true;
		}

		String[] carPrCodeList = aSaleRegistrationEO.getCarPrCodeList();
		if (carPrCodeList == null || carPrCodeList.length < 1) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
			return false;
		}

		Set<String> carPrCodeSet = Stream.of(carPrCodeList).map(StringUtils::upperCase).collect(Collectors.toSet());

		boolean validPrCode = requiredPrCodeCombinationSet.stream().anyMatch(carPrCodeSet::containsAll);
		if (!validPrCode) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
			return false;
		}

		return true;
	}

	private Set<Set<String>> resolveRequiredPrCodeCombinationSet(String aCarModelCode) {
		Set<Map.Entry<String, Set<Set<String>>>> entrySet = VALID_CAR_MODEL_PREFIX_MAP.entrySet();

		Set<Set<String>> prCodeCombinationSet = entrySet.stream()
				.filter(e -> StringUtils.startsWith(aCarModelCode, e.getKey()))
				.sorted(Comparator.comparing((Map.Entry<String, Set<Set<String>>> aItem) -> aItem.getKey().length()).reversed())
				.map(Map.Entry::getValue)
				.findFirst()
				.orElse(null);

		return prCodeCombinationSet;
	}

	protected abstract Set<String> resolveValidCustomerCategorySet();

	@Override
	protected Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		Integer points = resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);

		return points;
	}

	@Override
	protected Integer calculateSaleRegistrationCoins(BCcSaleRegistrationEO aSaleRegistrationEO) {
		if (!isCoinsSupported()) {
			return null;
		}

		return 1;
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupra2019SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupra2019SlotMachineLotteryProvider.BEAN_NAME);
	}

}
