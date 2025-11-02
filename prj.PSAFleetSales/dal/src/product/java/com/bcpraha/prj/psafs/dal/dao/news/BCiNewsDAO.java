package com.bcpraha.prj.psafs.dal.dao.news;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;

/**
 * <p>
 * Title: {@link BCiNewsDAO}
 * </p>
 * <p>
 * Description: News DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.2.2013 14:43:21
 */
public interface BCiNewsDAO extends BCiCommonDAO {

	/**
	 * Gets news
	 *
	 * @param aNewsId Identifier of the news
	 * @param aLockMode Lock mode
	 * @return news
	 */
	BCcNewsEO getNews(BCcDataId aNewsId, LockMode aLockMode);

	/**
	 * Inserts news
	 *
	 * @param aNewsEO News EO
	 * @return inserted news
	 */
	BCcNewsEO insertNews(BCcNewsEO aNewsEO);

	/**
	 * Deletes news
	 *
	 * @param aNewsEO News EO
	 */
	void deleteNews(BCcNewsEO aNewsEO);

	/**
	 * Inserts news document
	 *
	 * @param aNewsDocumentEO News document EO
	 * @return inserted news document
	 */
	BCcNewsDocumentEO insertNewsDocument(BCcNewsDocumentEO aNewsDocumentEO);

	/**
	 * Deletes news document
	 *
	 * @param aNewsDocumentEO News document EO
	 */
	void deleteNewsDocument(BCcNewsDocumentEO aNewsDocumentEO);

	/**
	 * Deletes news user role
	 *
	 * @param aNewsUserRoleEO News user role EO
	 */
	void deleteNewsUserRole(BCcNewsUserRoleEO aNewsUserRoleEO);

	/**
	 * Get list of currently filtered news.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aNewsManagingUserId user ID used for selection of news that belong to said user (either
	 * 		he created them or his is the last modification)
	 * @param aUserRole Optional, identifies the user role for which the news has to be selected
	 * @param aOnlyActive If <code>true</code>, only active news are selected
	 * @param aDisplayDate Display date for the news - only news which are valid for this date are
	 * 		selected
	 * @param aDataFilter retail car data filter
	 * @return "news"  list
	 */
	List<BCiNewsItemOTO> getNewsItemList(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get  total count of available news.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aNewsManagingUserId user ID used for selection of news that belong to said user (either
	 * 		he created them or his is the last modification)
	 * @param aUserRole Optional, identifies the user role for which the news has to be selected
	 * @param aOnlyActive If <code>true</code>, only active news are selected
	 * @param aDisplayDate Display date for the news - only news which are valid for this date are
	 * 		selected
	 * @param aDataFilter retail car data filter
	 * @return "news" count
	 */
	Long getNewsCount(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of news.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aUserRole Optional, identifies the user role for which the news has to be selected
	 * @param aOnlyActive If <code>true</code>, only active news are selected
	 * @param aDisplayDate Display date for the news - only news which are valid for this date are
	 * 		selected
	 * @return "news" list
	 */
	List<BCcNewsEO> getNewsList(BCcDataId aMandantId, BCnUserRole aUserRole, boolean aOnlyActive, Date aDisplayDate);

}
