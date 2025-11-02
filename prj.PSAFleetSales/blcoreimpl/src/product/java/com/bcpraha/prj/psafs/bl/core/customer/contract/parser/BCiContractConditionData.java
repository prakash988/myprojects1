package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiContractConditionBonusValue;

/**
 * <p>
 * Title: {@link BCiContractConditionData}
 * </p>
 * <p>
 * Description: Contract condition data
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
 * @date Jul 18, 2014 2:01:44 PM
 */
public interface BCiContractConditionData<T extends BCiCarModelKey> {

	/**
	 * @param aContractTypeName contract type name
	 * @param aCarModelKey car model key
	 * @param aDependentValue dependent value
	 * @param aBonus bonus
	 * @param aActionCode action code
	 * @param aActionBonus action bonus
	 * @param aDefault is default?
	 */
	void put(
			String aContractTypeName,
			T aCarModelKey,
			Double aDependentValue,
			Double aBonus,
			String aActionCode,
			Double aActionBonus,
			boolean aDefault);

	/**
	 * @param aContractNameType contract type name
	 * @param aCarModelKey car model
	 * @param aDependentValue dependent value
	 * @param aBonus bonus
	 * @param aActionCode action code
	 * @param aActionBonus action bonus
	 * @param aDefault is default?
	 */
	void put(
			String aContractNameType,
			T aCarModelKey,
			BigDecimal aDependentValue,
			BigDecimal aBonus,
			String aActionCode,
			BigDecimal aActionBonus,
			boolean aDefault);

	/**
	 * @param aContractNameType contract type name
	 * @param aCarModelKey model name
	 * @param aDependentValue default dependent value
	 */
	void putDefaultDependentValue(String aContractNameType, T aCarModelKey, Double aDependentValue);

	/**
	 * Puts car model set code
	 *
	 * @param aContractTypeName contract type name
	 * @param aCarModelSetCode car model set code
	 */
	void putCarModelSetCode(String aContractTypeName, String aCarModelSetCode);

	/**
	 * @return the conditions map (contract type -&gt; car model -&gt; dependent value -&gt; bonus)
	 */
	Map<String, Map<T, Map<BigDecimal, BCiContractConditionBonusValue>>> getConditionMap();

	/**
	 * @param aContractNameType contract type name
	 * @param aCarModelKey model
	 * @return action code
	 */
	String getActionCode(String aContractNameType, T aCarModelKey);

	/**
	 * Gets car model set code
	 *
	 * @param aContractTypeName contract type name
	 * @return car models et code
	 */
	String getCarModelSetCode(String aContractTypeName);

	/**
	 * @return car model key class
	 */
	Class<T> getCarModelKeyClass();

}