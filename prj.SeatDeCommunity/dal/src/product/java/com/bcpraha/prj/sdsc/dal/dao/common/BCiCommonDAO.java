package com.bcpraha.prj.sdsc.dal.dao.common;

import com.bcpraha.common.spring.orm.hibernate.BCiAbstractCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;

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
public interface BCiCommonDAO extends BCiAbstractCommonDAO<BCcCommonEO> {

	/**
	 * Init hibernate search indexes
	 */
	void initFullTextIndex();

}