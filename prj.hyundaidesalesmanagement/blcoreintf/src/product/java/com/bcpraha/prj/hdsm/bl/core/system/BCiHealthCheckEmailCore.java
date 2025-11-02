package com.bcpraha.prj.hdsm.bl.core.system;

/**
 * <p>
 * Title: {@link BCiHealthCheckEmailCore}
 * </p>
 * <p>
 * Description: BCiHealthCheckEmailCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 09.09.2020 14:26
 */
public interface BCiHealthCheckEmailCore {
	/**
	 * @param message
	 */
	void sendEmails(String message) throws Exception;
}
