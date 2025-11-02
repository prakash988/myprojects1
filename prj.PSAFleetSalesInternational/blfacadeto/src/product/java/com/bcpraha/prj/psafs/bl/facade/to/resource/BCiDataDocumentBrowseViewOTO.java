package com.bcpraha.prj.psafs.bl.facade.to.resource;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDataDocumentItemOTO;

/**
 * <p>
 * Title: {@link BCiDataDocumentBrowseViewOTO}
 * </p>
 * <p>
 * Description: Data document browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev: 133 $
 * @date 5.6.2013 10:26:28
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
