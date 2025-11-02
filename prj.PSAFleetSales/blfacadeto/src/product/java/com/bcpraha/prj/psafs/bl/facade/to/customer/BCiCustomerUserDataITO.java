package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerUserDataITO}
 * </p>
 * <p>
 * Description: Customer user data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 8.12.2015 13:14:37
 * @version $Rev$
 */
public interface BCiCustomerUserDataITO extends BCiInputDataObject {

	/**
	 * @return the maximal number of customer users that could be created
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_NULLABLE)
	Integer getMaximalCustomerUserCount();	
	
}
