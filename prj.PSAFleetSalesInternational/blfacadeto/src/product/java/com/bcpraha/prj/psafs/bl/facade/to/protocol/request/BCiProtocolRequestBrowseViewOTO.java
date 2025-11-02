package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestBrowseViewOTO}
 * </p>
 * <p>
 * Description: protocol request browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/17/2020 12:01 AM
 */
@PlTO
public interface BCiProtocolRequestBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolRequestItemOTO> {

	/**
	 * @return responsible user
	 */
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/* Action securities */

	/**
	 * @return the permission level for the protocol request list exporting
	 */
	BCnPermissionLevel getProtocolRequestListExportPermissionLevel();

}
