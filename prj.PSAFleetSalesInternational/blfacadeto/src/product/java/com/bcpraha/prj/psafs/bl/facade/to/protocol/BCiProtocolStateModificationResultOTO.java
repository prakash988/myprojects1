package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolStateModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol state modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2022 16:57
 */
@PlTO
public interface BCiProtocolStateModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return business rule message list
	 */
	List<BCiProtocolBusinessRuleMessageOTO> getBusinessRuleMessageList();

}
