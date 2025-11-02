package com.bcpraha.prj.psafs.bl.core.admin;

import java.util.Set;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCcCarModelSecurityCondition}
 * </p>
 * <p>
 * Description: Car model security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.01.2023 14:04
 */
public class BCcCarModelSecurityCondition extends BCcGeneralMarketMandantSecurityCondition implements BCiCarModelSecurityCondition {

	private final Set<BCnCarModelDefinitionType> carModelDefinitionTypeSet;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCarModelDefinitionTypeSet car model definition type list
	 */
	public BCcCarModelSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			Set<BCnCarModelDefinitionType> aCarModelDefinitionTypeSet) {
		super(aMarketMandantCondition);
		carModelDefinitionTypeSet = aCarModelDefinitionTypeSet;
	}

	@Override
	public Set<BCnCarModelDefinitionType> getCarModelDefinitionTypeSet() {
		return carModelDefinitionTypeSet;
	}
}
