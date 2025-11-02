package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;


/**
 * <p>Title: {@link BCiCustomerInterestOTO}</p>
 * <p>Description: Customer interest OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.8.2014 15:14:39
 * @version $Rev: 154 $
 *
 */
@PlTO
public interface BCiCustomerInterestOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the customer person interest
	 */
	@Nullable(value=BCcgTOConstraintMetadata.DCU_CUSTOMER_CUSTOMER_INTEREST_ENTITY.CUSTOMER_CUSTOMER_INTEREST_ID_NULLABLE)
	BCcDataId getCustomerInterestId();
	
	/**
	 * @return name of the group
	 */
	@Nullable(value=BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_NULLABLE)
	@Size(max=BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_LENGTH)
	String getInterestName();

	/**
	 * @return <code>true</code> if the customer interest is selected or not; otherwise <code>false</code>
	 */
	boolean isSelected();
}
