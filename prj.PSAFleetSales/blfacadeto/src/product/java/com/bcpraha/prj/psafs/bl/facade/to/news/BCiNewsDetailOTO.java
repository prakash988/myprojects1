package com.bcpraha.prj.psafs.bl.facade.to.news;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;



/**
 * <p>Title: {@link BCiNewsDetailOTO}</p>
 * <p>Description: News detail OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 21.3.2013 13:47:05
 * @version $Rev$
 *
 */
@PlTO
public interface BCiNewsDetailOTO extends BCiNewsInfoOTO, BCiVersionable {

	/* Action permissions */
	
	/**
	 * Indicates whether "news" can be modified or not
	 * @return permission level for the "news" modification
	 */
	BCnPermissionLevel getNewsModificationPermissionLevel();

	/**
	 * Indicates whether "news" can be deleted or not
	 * @return permission level for the "news" deletion
	 */
	BCnPermissionLevel getNewsDeletionPermissionLevel();
	
}
