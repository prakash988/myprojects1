package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;


/**
 * <p>Title: {@link BCiChangedCustomerPersonITO}</p>
 * <p>Description: Changed customer person ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.10.2013 20:54:08
 * @version $Rev$
 *
 */
@PlTO
public interface BCiChangedCustomerPersonITO extends BCiCustomerPersonITO, BCiVersionable {

	/**
	 * @return the identifier of the customer person
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	BCcDataId getCustomerPersonId();
	
}
