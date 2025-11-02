package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;

/**
 * <p>
 * Title: {@link BCiCustomerDealerAccessDataITO}
 * </p>
 * <p>
 * Description: Customer dealer access data ITO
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
@BlTO
public interface BCiCustomerDealerAccessDataITO extends BCiInputDataObject {

	/**
	 * @return the customer dealer access type
	 */
	@Nullable(false)
	BCnCustomerDealerAccessType getCustomerDealerAccessType();

	/**
	 * @return the list of selected dealers. It make sense only if the customer dealer access type is {@link BCnCustomerDealerAccessType#ACCESSIBLE_FOR_PARTICULAR_DEALERS}
	 */
	@Nullable(false)
	List<BCcDataId> getDealerList();
	
}
