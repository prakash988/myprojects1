package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerInterestDataOTO}
 * </p>
 * <p>
 * Description: Customer dealer access data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 27. 11. 2013 8:40:37
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiCustomerInterestDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return list of customer interest groups
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerInterestGroupOTO> getCustomerInterestGroupList();

	/* Action securities */

	/**
	 * Indicates whether "customer interest data" can be modified or not
	 * 
	 * @return permission level for the "customer interest data" modification
	 */
	BCnPermissionLevel getCustomerInterestDataModificationPermissionLevel();

}
