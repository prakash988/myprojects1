package com.bcpraha.prj.sdsc.bl.facade.to.admin.mail;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMailingListBrowseViewOTO}
 * </p>
 * <p>
 * Description: Mailing list browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2024 12:15
 */
@PlTO
public interface BCiMailingListBrowseViewOTO extends BCiBaseDataListOTO<BCiMailingListItemOTO> {

	/**
	 * @return mailing list item id
	 */
	BCcDataId getMailingListId();

	/* Action permissions */

	/**
	 * Indicates whether a new mailing list can be created or not
	 *
	 * @return permission level for the user mailing list creation
	 */
	BCnPermissionLevel getMailingListItemCreationPermissionLevel();

	/**
	 * Indicates whether a user mailing list can be exported
	 *
	 * @return permission level for the user mailing list export
	 */
	BCnPermissionLevel getMailingListExportPermissionLevel();

}
