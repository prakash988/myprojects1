package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;

/**
 * <p>
 * Title: {@link BCiProtocolBusinessRuleMessageOTO}
 * </p>
 * <p>
 * Description: Protocol business rule message OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2021 12:11
 */
@PlTO
public interface BCiProtocolBusinessRuleMessageOTO extends BCiMessageOTO {

	/**
	 * @return is skippable
	 */
	boolean isSkippable();

	/**
	 * @return rule type
	 */
	BCnProtocolBusinessRuleType getRuleType();

}
