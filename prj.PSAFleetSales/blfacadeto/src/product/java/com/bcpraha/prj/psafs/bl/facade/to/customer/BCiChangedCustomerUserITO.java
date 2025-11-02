package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerUserITO}
 * </p>
 * <p>
 * Description: Changed customer user ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 6.12.2015 19:00:08
 * @version $Rev: 584 $
 */
@PlTO
public interface BCiChangedCustomerUserITO extends BCiCustomerUserITO, BCiVersionable {

	/**
	 * @return the identifier of the customer user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_NULLABLE)
	BCcDataId getCustomerUserId();

}
