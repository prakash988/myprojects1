package com.bcpraha.prj.psafs.bl.core.admin;

import java.util.Set;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCiCarModelSecurityCondition}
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
 * @date 05.01.2023 14:02
 */
public interface BCiCarModelSecurityCondition extends BCiGeneralMarketMandantSecurityCondition {

	/**
	 * @return car model definition type
	 */
	Set<BCnCarModelDefinitionType> getCarModelDefinitionTypeSet();

}
