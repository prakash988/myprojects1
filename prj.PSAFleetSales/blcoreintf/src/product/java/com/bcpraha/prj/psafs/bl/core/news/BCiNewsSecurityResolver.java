package com.bcpraha.prj.psafs.bl.core.news;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiNewsSecurityResolver}
 * </p>
 * <p>
 * Description: News security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.2.2013 18:55:13
 * @version $Rev$
 */
public interface BCiNewsSecurityResolver extends BCiCommonSecurityResolver<BCnNewsSecurityAction> {

	/**
	 * Resolves permission level for news overview viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for news overview viewing
	 */
	BCnPermissionLevel resolveNewsOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);
	
	/**
	 * Resolves permission level for news list viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for news list viewing
	 */
	BCnPermissionLevel resolveNewsListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for news list exporting
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for news list export
	 */
	BCnPermissionLevel resolveNewsListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for news viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aNewsId Identifier of the news or <code>null</code> for all news
	 * @param aDisplayDate the date when the news is displayed
	 * @return permission level for news viewing
	 */
	BCnPermissionLevel resolveNewsViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId, Date aDisplayDate);

	/**
	 * Resolves permission level for news document viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aNewsId Identifier of the news or <code>null</code> for all news
	 * @param aDisplayDate the date when the news is displayed
	 * @return permission level for news document viewing
	 */
	BCnPermissionLevel resolveNewsDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId, Date aDisplayDate);

	/**
	 * Resolves permission level for all news viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for all news viewing
	 */
	BCnPermissionLevel resolveAllNewsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for news creation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for news creation
	 */
	BCnPermissionLevel resolveNewsCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for news modification
	 * 
	 * @param aSessionUser Session user
	 * @param aNewsId Identifier of the news
	 * @return permission level for news modification
	 */
	BCnPermissionLevel resolveNewsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId);

	/**
	 * Resolves permission level for News deletion
	 * 
	 * @param aSessionUser Session user
	 * @param aNewsId Identifier of the news
	 * @return permission level for News deletion
	 */
	BCnPermissionLevel resolveNewsDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId);

	/**
	 * Resolves security condition for news list
	 * 
	 * @param aSessionUser Session user
	 * @param aWriteableAccess is writable access?
	 * @return data parameters for news list
	 */
	BCiNewsSecurityCondition resolveNewsSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);
}
