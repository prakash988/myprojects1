package com.bcpraha.prj.psafs.bl.facade.to.admin.benefit;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;

/**
 * <p>
 * Title: {@link BCiBenefitBrowseViewOTO}
 * </p>
 * <p>
 * Description: Benefit Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:11
 */
@PlTO
public interface BCiBenefitBrowseViewOTO extends BCiBaseDataListOTO<BCiBenefitItemOTO> {

	/**
	 * Indicates whether a new benefit can be created or not
	 *
	 * @return permission level for the benefit  creation
	 */
	BCnPermissionLevel getBenefitCreationPermissionLevel();

	/**
	 * Indicates whether a list of benefit s can be exported
	 *
	 * @return permission level for the benefit list exporting
	 */
	BCnPermissionLevel getBenefitListExportPermissionLevel();
}
