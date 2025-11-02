package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerBusinessTypeOTO}
 * </p>
 * <p>
 * Description: The customer business type OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 19.02.2021 22:30
 */
@PlTO
public interface BCiCustomerBusinessTypeOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return Indicates the default value for the leaser flag. If the value is NOT NULL, the leaser flag needs to be changed when this item is selected
	 */
	Boolean getIsLeaser();

	/**
	 * @return the permission level for the leaser field
	 */
	BCnPermissionLevel getLeaserFieldPermissionLevel();

}
