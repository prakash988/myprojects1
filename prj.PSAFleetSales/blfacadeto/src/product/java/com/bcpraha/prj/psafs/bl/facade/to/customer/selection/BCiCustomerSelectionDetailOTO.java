package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerSelectionDetailOTO}</p>
 * <p>Description: The customer selection detail OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 14. 8. 2014 11:08:10
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerSelectionDetailOTO extends BCiCustomerSelectionInfoOTO, BCiVersionable {

	/**
	 * @return the number of selected customers
	 */
	@Nullable(false)
	Integer getCustomerCount();

	/**
	 * @return the number of selected customer persons
	 */
	@Nullable(false)
	Integer getCustomerPersonCount();

	/**
	 * @return the name of the user who created the selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CREATE_USER_ID_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return the date of selection creation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CREATE_DATE_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the name of the user who changed the selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CHANGE_USER_ID_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return the date of selection changes
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CHANGE_DATE_NULLABLE)
	Date getChangedAt();

	/**
	 * @return the name of the user who exported the selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_BY_NULLABLE)
	String getExportedByUserName();

	/**
	 * @return the date of selection export
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_AT_NULLABLE)
	Date getExportedAt();
	
	/* Action securities */
	
	/**
	 * Indicates whether "customer selection" can be modified or not
	 * 
	 * @return permission level for the "customer selection" modification
	 */
	BCnPermissionLevel getCustomerSelectionModificationPermissionLevel();

	/**
	 * Indicates whether "customer selection" can be modified or not
	 * 
	 * @return permission level for the "customer selection" modification
	 */
	BCnPermissionLevel getCustomerSelectionDeletionPermissionLevel();
	
}
