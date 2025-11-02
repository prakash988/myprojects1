package com.bcpraha.prj.sdbp.bl.facade.to.resource;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDataDocumentItemOTO;

/**
 * <p>
 * Title: {@link BCiDataDocumentBrowseViewOTO}
 * </p>
 * <p>
 * Description: Data document browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 28.2.2017 22:08:28
 * @version $Rev: 133 $
 */
public interface BCiDataDocumentBrowseViewOTO<T extends BCiDataDocumentItemOTO> extends BCiBaseDataListOTO<T> {

	/* Action permissions */

	/**
	 * Indicates whether a new "document of a data" can be created or not
	 * 
	 * @return permission level for the "document of a data" creation
	 */
	BCnPermissionLevel getDataDocumentCreationPermissionLevel();

	/**
	 * Indicates whether a document of a data list can be exported
	 * 
	 * @return permission level for the "document of a data" list export
	 */
	BCnPermissionLevel getDataDocumentListExportPermissionLevel();

}
