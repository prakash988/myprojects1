package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;

/**
 * <p>
 * Title: {@link BCiCustomerDealerAccessDataOTO}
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
public interface BCiCustomerDealerAccessDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the customer dealer access type
	 */
	@Nullable(value = false)
	BCnCustomerDealerAccessType getCustomerDealerAccessType();

	/**
	 * @return the list of selected dealers. It make sense only if the customer dealer access type is
	 *         {@link BCnCustomerDealerAccessType#ACCESSIBLE_FOR_PARTICULAR_DEALERS}
	 */
	@Valid
	@Nullable(value = false)
	List<BCiDealerInfoOTO> getDealerList();

	/* Action securities */

	/**
	 * Indicates whether "customer dealer access data" can be modified or not
	 * 
	 * @return permission level for the "customer dealer access data" modification
	 */
	BCnPermissionLevel getCustomerDealerAccessDataModificationPermissionLevel();

}
