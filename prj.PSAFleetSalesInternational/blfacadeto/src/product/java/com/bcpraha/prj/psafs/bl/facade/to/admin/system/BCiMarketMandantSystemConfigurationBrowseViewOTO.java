package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Market Mandant System Configuration Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 9:40
 */
@PlTO
public interface BCiMarketMandantSystemConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiMarketMandantSystemConfigurationItemOTO> {

	/**
	 * Indicates whether a list of market mandant system configurations can be exported
	 *
	 * @return permission level for the market mandant system configuration list exporting
	 */
	BCnPermissionLevel getMarketMandantSystemConfigurationListExportPermissionLevel();
}
