package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import com.bcpraha.prj.psafs.bl.core.protocol.BCcProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.BCcProtocolBaseConditionBonusValue;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.BCiProtocolBaseConditionBonusValue;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionData}
 * </p>
 * <p>
 * Description: Protocol base condition data implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jul 18, 2014 11:23:53 AM
 */
public class BCcProtocolBaseConditionData<T extends BCiCarModelKey> implements BCiProtocolBaseConditionData<T> {

	private final Map<String, Map<T, BCiProtocolBaseConditionBonusValue>> conditionsMap = new LinkedHashMap<>();
	private final Map<String, String> carModelSetCodeMap = new HashMap<>();

	private final Class<T> carModelKeyClass;

	/**
	 * @param aCarModelKeyClass car model key class
	 */
	public BCcProtocolBaseConditionData(Class<T> aCarModelKeyClass) {
		carModelKeyClass = aCarModelKeyClass;
	}

	@Override
	public void put(
			String aProtocolTypeName,
			T aCarModelKey,
			Double aDiscount,
			Double aDealerRestMargin,
			Double aDealerRestMarginAmount) {

		BigDecimal dependentValue = aDiscount != null ? BigDecimal.valueOf(aDiscount).setScale(
				BCcProtocolCoreService.BIG_DECIMAL_SCALE,
				RoundingMode.HALF_UP) : null;
		BigDecimal dealerRestMargin = null;
		if (aDealerRestMargin != null) {
			dealerRestMargin = BigDecimal.valueOf(aDealerRestMargin).setScale(BCcProtocolCoreService.BIG_DECIMAL_SCALE, RoundingMode.HALF_UP);
		}
		BigDecimal dealerRestMarginAmount = null;
		if (aDealerRestMarginAmount != null) {
			dealerRestMarginAmount = BigDecimal.valueOf(aDealerRestMarginAmount).setScale(
					BCcProtocolCoreService.BIG_DECIMAL_SCALE,
					RoundingMode.HALF_UP);
		}

		put(
				aProtocolTypeName,
				aCarModelKey,
				dependentValue,
				dealerRestMargin,
				dealerRestMarginAmount
		);
	}

	@Override
	public void put(
			String aProtocolNameType,
			T aCarModelKey,
			BigDecimal aDiscount,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount) {

		Map<T, BCiProtocolBaseConditionBonusValue> map = conditionsMap.computeIfAbsent(
				aProtocolNameType,
				k -> new LinkedHashMap<>());

		map.put(aCarModelKey, new BCcProtocolBaseConditionBonusValue(aDiscount, aDealerRestMargin, aDealerRestMarginAmount));
	}

	@Override
	public void putCarModelSetCode(String aProtocolTypeName, String aCarModelSetCode) {
		if (aCarModelSetCode != null) {
			carModelSetCodeMap.put(aProtocolTypeName, aCarModelSetCode);
		}
	}

	@Override
	public Map<String, Map<T, BCiProtocolBaseConditionBonusValue>> getConditionMap() {
		return conditionsMap;
	}

	@Override
	public String getCarModelSetCode(String aProtocolTypeName) {

		String carModelSetCode = carModelSetCodeMap.get(aProtocolTypeName);
		return carModelSetCode;
	}

	@Override
	public Class<T> getCarModelKeyClass() {
		return carModelKeyClass;
	}

}
