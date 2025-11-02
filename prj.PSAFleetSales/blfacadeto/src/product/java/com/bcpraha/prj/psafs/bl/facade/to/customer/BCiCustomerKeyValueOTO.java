package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerKeyValueOTO}</p>
 * <p>Description: Key value objects for customers.</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 22. 4. 2014 8:28:48
 * @version $Rev$
 *
 */

@PlTO
public interface BCiCustomerKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the number of the business customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	String getBusinessCustomerNumber();
	
	/**
	 * @return the name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_LENGTH)
	String getCustomerName();

}
