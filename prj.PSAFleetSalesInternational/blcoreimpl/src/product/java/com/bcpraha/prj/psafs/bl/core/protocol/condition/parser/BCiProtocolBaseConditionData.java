package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.prj.psafs.bl.core.protocol.condition.BCiProtocolBaseConditionBonusValue;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionData}
 * </p>
 * <p>
 * Description: Protocol base condition data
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
public interface BCiProtocolBaseConditionData<T extends BCiCarModelKey> {

	/**
	 * @param aProtocolTypeName protocol type name
	 * @param aCarModelKey car model key
	 * @param aDiscount dependent value
	 * @param aDealerRestMargin dealer rest margin %
	 * @param aDealerRestMarginAmount dealer rest margin amount
	 */
	void put(
			String aProtocolTypeName,
			T aCarModelKey,
			Double aDiscount,
			Double aDealerRestMargin,
			Double aDealerRestMarginAmount);

	/**
	 * @param aProtocolNameType protocol type name
	 * @param aCarModelKey car model
	 * @param aDiscount dependent value
	 * @param aDealerRestMargin dealer rest margin %
	 * @param aDealerRestMarginAmount dealer rest margin amount
	 */
	void put(
			String aProtocolNameType,
			T aCarModelKey,
			BigDecimal aDiscount,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount);

	/**
	 * Puts car model set code
	 *
	 * @param aProtocolTypeName protocol type name
	 * @param aCarModelSetCode car model set code
	 */
	void putCarModelSetCode(String aProtocolTypeName, String aCarModelSetCode);

	/**
	 * @return the conditions map (contract type -&gt; car model -&gt; dependent value -&gt; bonus)
	 */
	Map<String, Map<T, BCiProtocolBaseConditionBonusValue>> getConditionMap();

	/**
	 * Gets car model set code
	 *
	 * @param aProtocolTypeName protocol type name
	 * @return car models et code
	 */
	String getCarModelSetCode(String aProtocolTypeName);

	/**
	 * @return car model key class
	 */
	Class<T> getCarModelKeyClass();

}