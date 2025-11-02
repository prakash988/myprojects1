package com.bcpraha.prj.psafs.bl.facade.to.news;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;

/**
 * <p>
 * Title: {@link BCiNewsBrowseViewOTO}
 * </p>
 * <p>
 * Description: News browse view OTO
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
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiNewsBrowseViewOTO extends BCiBaseDataListOTO<BCiNewsItemOTO> {


	
	/* Action permissions */

	/**
	 * Indicates whether any "news" detail can be shown in general or not
	 *
	 * @return permission level for the "news" viewing
	 */
	BCnPermissionLevel getNewsViewingPermissionLevel();

	/**
	 * Indicates whether a new "news" can be created or not
	 *
	 * @return permission level for the "news" creation
	 */
	BCnPermissionLevel getNewsCreationPermissionLevel();

	/**
	 * Indicates whether any "news" can be modified in general or not
	 *
	 * @return permission level for the "news" modification
	 */
	BCnPermissionLevel getNewsModificationPermissionLevel();

	/**
	 * Indicates whether news list can be exported
	 *
	 * @return permission level for the news list export
	 */
	BCnPermissionLevel getNewsListExportPermissionLevel();

}
