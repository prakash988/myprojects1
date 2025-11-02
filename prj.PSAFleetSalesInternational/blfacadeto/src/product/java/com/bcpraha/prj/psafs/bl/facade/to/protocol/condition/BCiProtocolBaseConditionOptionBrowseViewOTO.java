package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionOptionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol base condition option browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2022 9:26
 */
@PlTO
public interface BCiProtocolBaseConditionOptionBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolBaseConditionOptionItemOTO> {

	/**
	 * @return the permission level for the protocol base condition option list exporting
	 */
	BCnPermissionLevel getProtocolBaseConditionOptionListExportPermissionLevel();

}
