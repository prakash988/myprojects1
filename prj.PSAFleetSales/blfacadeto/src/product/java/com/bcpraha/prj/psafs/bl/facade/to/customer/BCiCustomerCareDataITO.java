package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCareDataITO}
 * </p>
 * <p>
 * Description: Customer care data ITO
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
public interface BCiCustomerCareDataITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the identifier of the responsible dealer person for the customer
	 */
	@Nullable(value=BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.RESPONSIBLE_DEALER_PERSON_ID_NULLABLE)
	BCcDataId getResponsibleDealerPersonId();
	
	/**
	 * @return the identifier of the preferred KAM sales area
	 */
	@Nullable(value=BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	BCcDataId getPreferredKamSalesAreaId();

	/**
	 * @return the customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return the customer classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	BCcDataId getCustomerClassificationId();

}
