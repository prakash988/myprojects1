package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryDataITO}
 * </p>
 * <p>
 * Description: Customer subsidiary data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 2.5.2014 8:40:37
 * @version $Rev$
 */
@BlTO
public interface BCiCustomerSubsidiaryDataITO extends BCiInputDataObject {

	/**
	 * @return the list of selected customer subsidiaries. 
	 */
	@Nullable(false)
	List<BCcDataId> getCustomerSubsidiaryList();

	/**
	 * @return identifier of the external customer subsidiary document
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	BCcDataId getExternalCustomerSubsidiaryDocumentId();
	
}
