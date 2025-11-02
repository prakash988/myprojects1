package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiProtocolBusinessRuleValidatorResult}
 * </p>
 * <p>
 * Description: Protocol business rule validator result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.07.2021 10:59
 */
public interface BCiProtocolBusinessRuleValidatorResult {

	/**
	 * @return is valid
	 */
	boolean isValid();

	/**
	 * @return invalid rules
	 */
	List<BCiProtocolBusinessRuleValidationResult> getInvalidBusinessRuleList();

}
