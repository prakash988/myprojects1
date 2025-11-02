package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiChangedCustomerContractITO}</p>
 * <p>Description: Changed customer contract ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 15. 1. 2014 19:37:33
 * @version $Rev$
 *
 */
@PlTO
public interface BCiChangedCustomerContractITO extends BCiCustomerContractITO, BCiVersionable {

	/**
	 * @return the identifier of the customer contract 
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_NULLABLE)
	BCcDataId getCustomerContractId();
	
}
