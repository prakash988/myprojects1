package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerInterestITO}
 * </p>
 * <p>
 * Description: Changed customer interest ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 13.8.2014 19:36:12
 * @version $Rev: 526 $
 */

@PlTO
public interface BCiChangedCustomerInterestITO extends BCiInputDataObject, BCiVersionable {


	/**
	 * Gets identifier of the customer interest
	 * 
	 * @return identifier of the customer interest
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_NULLABLE)
	BCcDataId getCustomerInterestId();

	/**
	 * @return the identifier of the customer interest group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_GROUP_ID_NULLABLE)
	BCcDataId getCustomerInterestGroupId();	
	
	/**
	 * @return the customer interest name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_LENGTH)
	String getCustomerInterestName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();	
	
}
