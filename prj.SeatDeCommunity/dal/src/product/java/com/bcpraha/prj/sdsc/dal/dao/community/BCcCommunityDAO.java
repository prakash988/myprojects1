package com.bcpraha.prj.sdsc.dal.dao.community;

import org.springframework.stereotype.Repository;

import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.BCcKeywordEO;
import com.bcpraha.prj.sdsc.dal.eo.community.BCcgKeywordEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommunityDAO}
 * </p>
 * <p>
 * Description: Community DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.08.2017 15:35
 */
@Repository
public class BCcCommunityDAO extends BCcCommonDAO implements BCiCommunityDAO {

	@Override
	public BCcKeywordEO findKeyword(String aKeyword) {
		BCcgKeywordEOMetadata keywordMetadata = BCcgKeywordEOMetadata.bCcKeywordEO1;
		HibernateQuery<BCcKeywordEO> query = createDetachedQueryFrom(keywordMetadata);

		query.where(keywordMetadata.keyword.likeIgnoreCase(aKeyword));

		BCcKeywordEO keywordEO = findUniqueByQuery(query, false);

		return keywordEO;
	}

	@Override
	public BCcKeywordEO insertKeyword(BCcKeywordEO aKeywordEO) {
		BCcKeywordEO keywordEO = insertData(aKeywordEO, true);

		return keywordEO;
	}

}
