package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol accounting definition browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 13:15
 */
@PlTO
public interface BCiProtocolAccountingDefinitionBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolAccountingDefinitionItemOTO> {

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionListExportPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionDataImportPermissionLevel();

}
