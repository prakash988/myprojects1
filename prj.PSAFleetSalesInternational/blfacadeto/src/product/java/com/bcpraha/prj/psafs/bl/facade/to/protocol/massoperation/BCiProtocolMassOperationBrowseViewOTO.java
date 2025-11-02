package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol mass operation browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.06.2023 16:24
 */
@PlTO
public interface BCiProtocolMassOperationBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolMassOperationItemOTO> {

	/**
	 * Indicates whether "protocol operation descriptor list" can be viewed or not
	 *
	 * @return permission level for the "protocol operation descriptor list" viewing
	 */
	BCnPermissionLevel getViewProtocolOperationDescriptorListPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassOperationListExportPermissionLevel();

	/**
	 * @return the permission level for creation of protocol mass modification creation
	 */
	BCnPermissionLevel getProtocolMassModificationCreationPermissionLevel();

}
