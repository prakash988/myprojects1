package com.bcpraha.prj.psafs.bl.core.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;

/**
 * <p>
 * Title: {@link BCiProtocolBusinessRuleValidationResult}
 * </p>
 * <p>
 * Description: Protocol business rule validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2021 12:30
 */
public interface BCiProtocolBusinessRuleValidationResult {

	/**
	 * @return is valid
	 */
	boolean isValid();

	/**
	 * @return rule type
	 */
	BCnProtocolBusinessRuleType getRuleType();

	/**
	 * @return is validation rule skippable
	 */
	boolean isSkippable();

	/**
	 * @return get message
	 */
	String getMessage();

	/**
	 * @param aMessage message
	 */
	void appendMessage(String aMessage);

}
