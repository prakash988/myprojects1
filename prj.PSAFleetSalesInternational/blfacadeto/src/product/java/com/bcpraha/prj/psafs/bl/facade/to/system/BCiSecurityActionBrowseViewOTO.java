package com.bcpraha.prj.psafs.bl.facade.to.system;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;

/**
 * <p>
 * Title: {@link BCiSecurityActionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Security Action Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18.04.2023 08:47
 */
@PlTO
public interface BCiSecurityActionBrowseViewOTO extends BCiBaseDataListOTO<BCiSecurityActionItemOTO> {


	/**
	 * @return Application version
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getApplicationVersion();


	/**
	 * @return permission level for security action list export
	 */
	BCnPermissionLevel getSecurityActionListExportPermissionLevel();
}
