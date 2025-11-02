package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationItemOTO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car bonus application browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 3. 2014 9:58:28
 */
@PlTO
public interface BCiCarBonusApplicationBrowseViewOTO extends BCiBaseDataListOTO<BCiCarBonusApplicationItemOTO> {

	/**
	 * @return number of page where the record was found
	 */
	Integer getPage();

	/* Action permissions */

	/**
	 * Indicates whether a car bonus application list can be exported
	 *
	 * @return permission level for the car bonus application list export
	 */
	BCnPermissionLevel getCarBonusApplicationListExportPermissionLevel();

	/**
	 * Indicates whether a car bonus application report can be generated
	 *
	 * @return permission level for the car bonus application report can be generated
	 */
	BCnPermissionLevel getCarBonusApplicationReportGenerationPermissionLevel();

}
