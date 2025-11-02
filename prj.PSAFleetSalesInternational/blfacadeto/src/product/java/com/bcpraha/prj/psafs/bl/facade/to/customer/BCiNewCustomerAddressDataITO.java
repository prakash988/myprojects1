package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiNewCustomerAddressDataITO}</p>
 * <p>Description: New customer address data ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@PlTO
public interface BCiNewCustomerAddressDataITO extends BCiCustomerAddressDataITO {

	/**
	 * @return customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

}
