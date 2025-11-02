package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolMarginAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Margin Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:27
 */
public class BCcProtocolMarginAuthorizationBusinessRule extends BCcAbstractProtocolMarginAuthorizationBusinessRule<BCcProtocolEO>
		implements BCiProtocolBusinessRule {

	/**
	 * Constructs {@link BCcAbstractProtocolMarginAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcProtocolMarginAuthorizationBusinessRule(BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {
		super(aProtocolAuthorizationHelper);
	}

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolEO aProtocolEO) {
		return aProtocolEO;
	}

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedMarginMap(BCcProtocolEO aProtocolEO) {
		Map<BCiCarModelEO, BigDecimal> carModelRequestedMarginMap = aProtocolEO.getProtocolCarModelCollection().stream()
				.filter(aProtocolCarModelEO ->
						!aProtocolCarModelEO.isDeleted()
								&& aProtocolCarModelEO.getProfitabilityStudyCarModel() != null
								&& aProtocolCarModelEO.getProfitabilityStudyCarModel().getEstimatedRbcvPerCarPercentage() != null)
				.collect(Collectors.toMap(
						aProtocolCarModelEO -> aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel(),
						(BCcProtocolCarModelEO aProtocolCarModelEO) -> aProtocolCarModelEO.getProfitabilityStudyCarModel().getEstimatedRbcvPerCarPercentage(),
						BinaryOperator.minBy(Comparator.naturalOrder())));

		return carModelRequestedMarginMap;
	}
}
