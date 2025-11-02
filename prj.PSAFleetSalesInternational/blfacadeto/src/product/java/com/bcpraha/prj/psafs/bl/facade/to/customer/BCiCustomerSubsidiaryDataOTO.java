package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryDataOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 2.5.2014 13:59:37
 */
@PlTO
@BlTO
@Deprecated
public interface BCiCustomerSubsidiaryDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	boolean isLeaser();

	/**
	 * @return the list of customer's subsidiaries
	 */
	@Valid
	@Nullable(value = false)
	List<BCiCustomerSubsidiaryItemOTO> getCustomerSubsidiaryList();

	/**
	 * @return external customer's subsidiaries - document descriptor
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getExternalCustomerSubsidiaryDocument();


	/* Action securities */

	/**
	 * Indicates whether "customer subsidiary data" can be modified or not
	 *
	 * @return permission level for the "customer subsidiary data" modification
	 */
	BCnPermissionLevel getCustomerSubsidiaryDataModificationPermissionLevel();

}
