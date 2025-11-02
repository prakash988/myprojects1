package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureDetailOTO}
 * </p>
 * <p>
 * Description: Customer category structure detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7 /24/2023 1:12 PM
 */
@PlTO
public interface BCiCustomerCategoryStructureDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets customer category structure id.
	 *
	 * @return customer category structure id
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	BCcDataId getCustomerCategoryStructureId();

	/**
	 * @return transaction id (not null in create mode)
	 */
	@Nullable(true)
	BCcDataId getTransactionId();

	/**
	 * Gets customer structure state.
	 *
	 * @return customer structure state
	 */
	BCnCustomerCategoryStructureState getCustomerCategoryStructureState();

	/**
	 * Gets customer structure name.
	 *
	 * @return customer structure name
	 */
	String getCustomerStructureName();

	/**
	 * @return customer structure version
	 */
	String getCustomerStructureVersion();

	/**
	 * Gets customer category group description list.
	 *
	 * @return customer category group description list
	 */
	@Valid
	List<BCiCustomerCategoryKpiDescriptionOTO> getCustomerCategoryKpiDescriptionList();

	/**
	 * Gets processing type description list.
	 *
	 * @return processing type description list
	 */
	@Valid
	List<BCiProcessingTypeDescriptionOTO> getProcessingTypeDescriptionList();

	/**
	 * Gets customer category structure member list.
	 *
	 * @return customer category structure item list
	 */
	@Valid
	List<BCiCustomerCategoryStructureMemberItemOTO> getCustomerCategoryStructureMemberList();

	/* Permissions */

	/**
	 * Gets customer category structure copying permission level.
	 *
	 * @return the customer category structure copying permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureCopyingPermissionLevel();

	/**
	 * Gets customer category structure modification permission level.
	 *
	 * @return the customer category structure modification permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureModificationPermissionLevel();

	/**
	 * Gets customer category structure deletion permission level.
	 *
	 * @return the customer category structure deletion permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureDeletionPermissionLevel();

	/**
	 * Gets customer category structure planning level modification permission level
	 *
	 * @return customer category structure planning level modification permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructurePlanningLevelModificationPermissionLevel();

}
