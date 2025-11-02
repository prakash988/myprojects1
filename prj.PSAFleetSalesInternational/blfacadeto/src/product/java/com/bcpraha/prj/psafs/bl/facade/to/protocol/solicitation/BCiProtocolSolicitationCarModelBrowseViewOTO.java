package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:35
 */
@PlTO
public interface BCiProtocolSolicitationCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolSolicitationCarModelItemOTO> {

	/**
	 * @return message
	 */
	String getMessage();

	/**
	 * @return summary item for other models
	 */
	BCiProtocolSolicitationCarModelItemOTO getProtocolSolicitationOtherCarModelsItem();

	/**
	 * @return the permission level for the protocol solicitation car model list exporting
	 */
	BCnPermissionLevel getProtocolSolicitationCarModelListExportPermissionLevel();

}
