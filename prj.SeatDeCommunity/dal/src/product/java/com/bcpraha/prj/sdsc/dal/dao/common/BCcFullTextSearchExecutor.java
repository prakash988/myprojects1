package com.bcpraha.prj.sdsc.dal.dao.common;

import com.bcpraha.common.spring.orm.hibernate.BCcQueryDslTemplate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFullTextSearchExecutor}
 * </p>
 * <p>
 * Description: BCcQdslFullTextSearchExecutor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 15.11.2023 9:56
 */
public class BCcFullTextSearchExecutor extends BCcAbstractQuerydslFullTextSearchExecutor {

	private final BCcQueryDslTemplate queryDslTemplate;

	/**
	 * @param aQueryDslTemplate query dsl template
	 */
	public BCcFullTextSearchExecutor(BCcQueryDslTemplate aQueryDslTemplate) {
		super();
		queryDslTemplate = aQueryDslTemplate;
	}

	@Override
	protected BCcQueryDslTemplate getQueryDslTemplate() {
		return queryDslTemplate;
	}
}
