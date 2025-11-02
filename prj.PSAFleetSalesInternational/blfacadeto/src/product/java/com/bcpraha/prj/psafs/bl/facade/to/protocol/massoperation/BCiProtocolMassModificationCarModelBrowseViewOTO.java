package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model Rule Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 17.05.2024 9:35
 */
@PlTO
public interface BCiProtocolMassModificationCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolMassModificationCarModelItemOTO> {

	/**
	 * @return export permission
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelListExportPermissionLevel();

	/**
	 * @return export permission
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelModificationPermissionLevel();

}
