package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCarBrandConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car brand configuration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 11:51
 */
@PlTO
public interface BCiCarBrandConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiCarBrandConfigurationItemOTO>,
		BCiMarketContextAwareOTO {

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * @return External CarPool Car Brand Code Label
	 */
	String getExternalCarPoolCarBrandCodeLabel();

	/**
	 * Gets car brand creation permission level.
	 *
	 * @return the car brand creation permission level
	 */
	BCnPermissionLevel getCarBrandCreationPermissionLevel();

	/**
	 * Gets car brand configuration creation permission level.
	 *
	 * @return the car brand configuration creation permission level
	 */
	BCnPermissionLevel getCarBrandConfigurationCreationPermissionLevel();

	/**
	 * Gets car brand configuration modification permission level.
	 *
	 * @return the car brand configuration modification permission level
	 */
	BCnPermissionLevel getCarBrandConfigurationModificationPermissionLevel();

	/**
	 * Gets car brand configuration copying permission level.
	 *
	 * @return the car brand configuration copying permission level
	 */
	BCnPermissionLevel getCarBrandConfigurationCopyingPermissionLevel();

	/**
	 * Gets external car brand data viewing permisssion level
	 *
	 * @return external car brand data viewing permisssion level
	 */
	BCnPermissionLevel getExternalCarBrandDataViewingPermissionLevel();

}
