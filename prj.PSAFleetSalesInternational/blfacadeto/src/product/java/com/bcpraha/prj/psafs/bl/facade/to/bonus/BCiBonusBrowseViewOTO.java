package com.bcpraha.prj.psafs.bl.facade.to.bonus;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;

/**
 * <p>
 * Title: {@link BCiBonusBrowseViewOTO}
 * </p>
 * <p>
 * Description: bonus browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:49 AM
 */
@PlTO
public interface BCiBonusBrowseViewOTO extends BCiBaseDataListOTO<BCiBonusItemOTO> {

	/**
	 * Indicates whether a new "bonus" can be created or not
	 *
	 * @return permission level for the "bonus" creation
	 */
	BCnPermissionLevel getBonusCreationPermissionLevel();

	/**
	 * @return permission level for exporting bonus list
	 */
	BCnPermissionLevel getBonusExportListPermissionLevel();

}
