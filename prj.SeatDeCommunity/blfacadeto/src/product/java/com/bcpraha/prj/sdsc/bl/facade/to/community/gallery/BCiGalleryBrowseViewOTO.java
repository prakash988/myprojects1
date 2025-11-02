package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiGalleryBrowseViewOTO}
 * </p>
 * <p>
 * Description: Gallery browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2019 15:20
 */
@PlTO
public interface BCiGalleryBrowseViewOTO extends BCiBaseDataListOTO<BCiGalleryItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "gallery" can be created or not
	 *
	 * @return permission level for the "gallery" creation
	 */
	BCnPermissionLevel getGalleryCreationPermissionLevel();

}
