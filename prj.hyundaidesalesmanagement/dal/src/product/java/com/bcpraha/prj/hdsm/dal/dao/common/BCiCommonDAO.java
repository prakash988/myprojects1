package com.bcpraha.prj.hdsm.dal.dao.common;

import com.bcpraha.common.spring.orm.hibernate.BCiAbstractCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;

/**
 * <p>
 * Title: {@link BCiCommonDAO}
 * </p>
 * <p>
 * Description: Common DAO
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 20:32:10
 * @version $Rev: 17 $
 */
public interface BCiCommonDAO extends BCiAbstractCommonDAO {

	/**
	 * Clears session
	 */
	void clear();

	/**
	 * Flushes data
	 */
	void flush();

	/**
	 * Remove object from cache.
	 * 
	 * @param aCommonEO object to be removed
	 */
	void evict(BCcCommonEO aCommonEO);

}