package com.bcpraha.prj.hdsm.bl.core.system;

import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;

/**
 * <p>
 * Title: {@link BCiNachrichtCore}
 * </p>
 * <p>
 * Description: BCiNachrichtCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:36 AM
 */
public interface BCiNachrichtCore {
	/**
	 * @return get message home nachricht
	 */
	String getHomeNachricht();

	/**
	 * @return get nachricht
	 */
	BCiNachrichtOTO getNachricht();

	/**
	 * @param aNachrichtITO save nachricht
	 */
	void saveNachricht(BCiNachrichtITO aNachrichtITO);
}
