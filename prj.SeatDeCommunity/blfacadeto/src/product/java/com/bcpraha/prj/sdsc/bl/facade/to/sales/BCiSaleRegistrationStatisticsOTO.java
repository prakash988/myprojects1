package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>Title: {@link BCiSaleRegistrationStatisticsOTO}</p>
 * <p>Description: Sale registration statistics TO</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1523 $
 * @date 23.1.2011 23:32:35
 */
@PlTO
public interface BCiSaleRegistrationStatisticsOTO extends BCiOutputDataObject {

	/**
	 * Gets list of statistics items.
	 *
	 * @return list of statistics items
	 */
	@Valid
	List<BCiSaleRegistrationStatisticsItemOTO> getItemList();

	/**
	 * Gets permission level for force validation data
	 *
	 * @return permission level for force validation data
	 */
	BCnPermissionLevel getSaleRegistrationForceValidationDataViewingPermissionLevel();
}
