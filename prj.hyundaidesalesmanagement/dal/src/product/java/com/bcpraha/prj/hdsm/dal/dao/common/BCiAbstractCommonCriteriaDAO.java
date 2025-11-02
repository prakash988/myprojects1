package com.bcpraha.prj.hdsm.dal.dao.common;

import org.springframework.orm.hibernate5.HibernateTemplate;

/**
 * <p>
 * Title: {@link BCiAbstractCommonCriteriaDAO}
 * </p>
 * <p>
 * Description: Common DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 12:57
 */
public interface BCiAbstractCommonCriteriaDAO {

	/**
	 * {@link HibernateTemplate#clear()}
	 */
	void clear();

	/**
	 * {@link HibernateTemplate#flush()}
	 */
	void flush();
}
