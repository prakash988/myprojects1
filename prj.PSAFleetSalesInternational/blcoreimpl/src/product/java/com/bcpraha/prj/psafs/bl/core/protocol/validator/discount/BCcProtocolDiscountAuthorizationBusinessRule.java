package com.bcpraha.prj.psafs.bl.core.protocol.validator.discount;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Discount Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:12
 */
public class BCcProtocolDiscountAuthorizationBusinessRule extends BCcAbstractProtocolDiscountAuthorizationBusinessRule<BCcProtocolEO>
		implements BCiProtocolBusinessRule {

	/**
	 * Constructs {@link BCcAbstractProtocolDiscountAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcProtocolDiscountAuthorizationBusinessRule(BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {
		super(aProtocolAuthorizationHelper);
	}

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolEO aProtocolEO) {
		return aProtocolEO;
	}

	@Override
	protected Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedDiscountMap(BCcProtocolEO aProtocolEO) {

		Map<BCiCarModelEO, BigDecimal> carModelRequestedDiscountMap = aProtocolEO.getProtocolCarModelCollection().stream()
			.filter(e -> !e.isDeleted())
			.filter(e -> e.getDiscount() != null)
			.collect(Collectors.toMap(
					e -> e.getProtocolBaseConditionCarModel().getCarModel(),
					BCcProtocolCarModelEO::getDiscount,
					BinaryOperator.maxBy(Comparator.naturalOrder())));

		return carModelRequestedDiscountMap;
	}
}
