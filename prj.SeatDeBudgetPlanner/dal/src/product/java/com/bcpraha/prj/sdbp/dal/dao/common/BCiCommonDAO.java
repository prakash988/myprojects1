package com.bcpraha.prj.sdbp.dal.dao.common;

import java.util.Collection;

import com.bcpraha.common.spring.orm.hibernate.BCiAbstractCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;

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
 * @version $Rev: 17 $
 * @date 1.2.2013 20:32:10
 */
public interface BCiCommonDAO extends BCiAbstractCommonDAO {

	/**
	 * Inits metadata
	 */
	void initMetadata();

	/**
	 * Clears com.bcpraha.prj.sdbp.bl.facade.session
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

	/**
	 * Removes the objects from the cache
	 *
	 * @param aDataCollection the collection of EOs
	 */
	void evict(Collection<BCcCommonEO> aDataCollection);

}