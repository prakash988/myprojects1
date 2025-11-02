package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerContractAdvertisingSubsidyOTO}</p>
 * <p>Description: The customer contract advertising subsidy OTO</p>
 * <p>Copyright: Copyright (c) 2015 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 13. 10. 2015 9:39:07
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerContractAdvertisingSubsidyOTO extends BCiCustomerContractAdvertisingSubsidyTO, BCiOutputDataObject {

	/**
	 * @return the identifier of the customer contract advertising subsidy step
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE)	
	BCcDataId getCustomerContractAdvertisingSubsidyId();
	
	/**
	 * @return the number of already exported cars 
	 */
	@Nullable(false)
	Integer getExportedCarCount();
}
