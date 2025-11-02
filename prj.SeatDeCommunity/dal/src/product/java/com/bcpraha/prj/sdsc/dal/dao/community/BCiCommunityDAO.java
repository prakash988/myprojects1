package com.bcpraha.prj.sdsc.dal.dao.community;

import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.BCcKeywordEO;

/**
 * <p>
 * Title: {@link BCiCommunityDAO}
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
 * @date 24.08.2017 15:34
 */
public interface BCiCommunityDAO extends BCiCommonDAO {

	/**
	 * Tries to find the Keyword entity by the string keyword
	 *
	 * @param aKeyword string search pattern
	 * @return BCcKeywordEO
	 */
	BCcKeywordEO findKeyword(String aKeyword);

	/**
	 * Inserts a GalleryKeyWord
	 *
	 * @param aKeywordEO new BCcKeywordEO
	 * @return inserted BCcKeywordEO
	 */
	BCcKeywordEO insertKeyword(BCcKeywordEO aKeywordEO);
}
