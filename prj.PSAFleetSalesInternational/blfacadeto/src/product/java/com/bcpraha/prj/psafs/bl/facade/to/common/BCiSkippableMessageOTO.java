package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSkippableMessageOTO}
 * </p>
 * <p>
 * Description: Chained message OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2023 15:49
 */
@PlTO
public interface BCiSkippableMessageOTO extends BCiMessageOTO {

	/**
	 * @return is skippable
	 */
	boolean isSkippable();

	/**
	 * @return message code
	 */
	String getMessageCode();

}
