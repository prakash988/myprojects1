package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

import com.bcpraha.prj.psafs.bl.core.customer.BCcCustomerContractConditionCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCcContractConditionBonusValue;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiContractConditionBonusValue;

/**
 * <p>
 * Title: {@link BCcContractConditionData}
 * </p>
 * <p>
 * Description: Contact condition data implementation.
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
public class BCcContractConditionData<T extends BCiCarModelKey> implements BCiContractConditionData<T> {

	private final Map<String, Map<T, Map<BigDecimal, BCiContractConditionBonusValue>>> conditionsMap = new LinkedHashMap<>();
	private final Map<String, Map<T, String>> carModelActionCodeMap = new HashMap<>();
	private final Map<String, String> carModelSetCodeMap = new HashMap<>();

	private final Class<T> carModelKeyClass;

	/**
	 * @param aCarModelKeyClass car model key class
	 */
	public BCcContractConditionData(Class<T> aCarModelKeyClass) {
		carModelKeyClass = aCarModelKeyClass;
	}

	@Override
	public void put(
			String aContractTypeName,
			T aCarModelKey,
			Double aDependentValue,
			Double aBonus,
			String aActionCode,
			Double aActionBonus,
			boolean aDefault) {

		BigDecimal dependentValue = new BigDecimal(aDependentValue).setScale(
				BCcCustomerContractConditionCoreService.BIG_DECIMAL_SCALE,
				RoundingMode.HALF_UP);
		BigDecimal bonus = null;
		if (aBonus != null) {
			bonus = new BigDecimal(aBonus).setScale(BCcCustomerContractConditionCoreService.BIG_DECIMAL_SCALE, RoundingMode.HALF_UP);
		}
		BigDecimal actionBonus = null;
		if (aActionBonus != null) {
			actionBonus = new BigDecimal(aActionBonus).setScale(BCcCustomerContractConditionCoreService.BIG_DECIMAL_SCALE, RoundingMode.HALF_UP);
		}

		put(aContractTypeName, aCarModelKey, dependentValue, bonus, aActionCode, actionBonus, aDefault);
	}

	@Override
	public void put(
			String aContractNameType,
			T aCarModelKey,
			BigDecimal aDependentValue,
			BigDecimal aBonus,
			String aActionCode,
			BigDecimal aActionBonus,
			boolean aDefault) {

		Map<T, Map<BigDecimal, BCiContractConditionBonusValue>> map = conditionsMap.computeIfAbsent(
				aContractNameType,
				k -> new LinkedHashMap<>());

		Map<BigDecimal, BCiContractConditionBonusValue> map2 = map.computeIfAbsent(aCarModelKey, k -> new TreeMap<>());
		map2.put(aDependentValue, new BCcContractConditionBonusValue(aBonus, aActionBonus, aDefault));

		Map<T, String> map3 = carModelActionCodeMap.computeIfAbsent(aContractNameType, k -> new HashMap<>());
		map3.put(aCarModelKey, aActionCode);

	}

	@Override
	public void putDefaultDependentValue(String aContractNameType, T aCarModelKey, Double aDependentValue) {

		if (aDependentValue == null) {
			return;
		}

		Map<T, Map<BigDecimal, BCiContractConditionBonusValue>> map = conditionsMap.get(aContractNameType);
		if (map == null) {
			return;
		}

		Map<BigDecimal, BCiContractConditionBonusValue> map2 = map.get(aCarModelKey);
		if (map2 == null) {
			return;
		}

		BigDecimal dependentValue = new BigDecimal(aDependentValue).setScale(
				BCcCustomerContractConditionCoreService.BIG_DECIMAL_SCALE,
				RoundingMode.HALF_UP);
		BCiContractConditionBonusValue bonusValue = map2.get(dependentValue);
		if (bonusValue != null) {
			bonusValue.setDefault(true);
		}
	}

	@Override
	public void putCarModelSetCode(String aContractTypeName, String aCarModelSetCode) {
		if (aCarModelSetCode != null) {
			carModelSetCodeMap.put(aContractTypeName, aCarModelSetCode);
		}
	}

	@Override
	public Map<String, Map<T, Map<BigDecimal, BCiContractConditionBonusValue>>> getConditionMap() {
		return conditionsMap;
	}

	@Override
	public String getActionCode(String aContractNameType, T aCarModelKey) {

		Map<T, String> map = carModelActionCodeMap.get(aContractNameType);
		if (map != null) {
			return map.get(aCarModelKey);
		}
		return null;
	}

	@Override
	public String getCarModelSetCode(String aContractTypeName) {

		String carModelSetCode = carModelSetCodeMap.get(aContractTypeName);
		return carModelSetCode;
	}

	@Override
	public Class<T> getCarModelKeyClass() {
		return carModelKeyClass;
	}

}
