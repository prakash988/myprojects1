package com.bcpraha.prj.psafs.bl.common.car;

import java.util.Collection;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeCondition}
 * </p>
 * <p>
 * Description: Car model attribute condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2020 12:51
 */
public interface BCiCarModelAttributeCondition {

	/**
	 * Gets includeCodeSet
	 *
	 * @return value of includeCodeSet
	 */
	Collection<String> getIncludeCodeCollection();

	/**
	 * Gets excludeCodeSet
	 *
	 * @return value of excludeCodeSet
	 */
	Collection<String> getExcludeCodeCollection();

}
