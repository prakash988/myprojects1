package com.bcpraha.prj.hdsm.dal.dao.system;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcNachrichtEO;

/**
 * <p>
 * Title: {@link BCiNachrichtDAO}
 * </p>
 * <p>
 * Description: BCiNachrichtDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:43 AM
 */
public interface BCiNachrichtDAO extends BCiCommonDAO {
	/**
	 * @return get message home nachricht
	 */
	String getHomeNachricht();

	/**
	 * @return get nachricht
	 */
	BCcNachrichtEO getNachricht();

	/**
	 * @param aNachrichtEO save nachricht
	 */
	void saveNachricht(BCcNachrichtEO aNachrichtEO);
}
