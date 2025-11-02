package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: the protocol solicitation analysis car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.11.2023 23:34:00
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolSolicitationAnalysisCarModelItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol solicitation analysis car model list exporting
	 */
	BCnPermissionLevel getProtocolSolicitationAnalysisCarModelListExportPermissionLevel();

}
