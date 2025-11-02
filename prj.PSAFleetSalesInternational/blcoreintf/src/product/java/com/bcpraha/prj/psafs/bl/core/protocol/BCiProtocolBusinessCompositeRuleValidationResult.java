package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiProtocolBusinessCompositeRuleValidationResult}
 * </p>
 * <p>
 * Description: Protocol Business Composite Rule Validation Result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.07.2022 9:33
 */
public interface BCiProtocolBusinessCompositeRuleValidationResult {

	/**
	 * @return is valid
	 */
	boolean isValid();

	/**
	 * Gets validation result list
	 *
	 * @return validation result list
	 */
	List<BCiProtocolBusinessRuleValidationResult> getValidationResultList();

	/**
	 * Gets invalid validation result list
	 *
	 * @return invalid validation result list
	 */
	List<BCiProtocolBusinessRuleValidationResult> getInvalidValidationResultList();

}
