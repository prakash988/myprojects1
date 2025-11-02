package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import javax.validation.constraints.Size;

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
 * Title: {@link BCiPromoCodeGroupDetailOTO}
 * </p>
 * <p>
 * Description: promo code group detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/2/2020 1:25 PM
 */
@PlTO
@BlTO
public interface BCiPromoCodeGroupDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the promo code group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	BCcDataId getPromoCodeGroupId();

	/**
	 * @return the identifier of the promo code group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_LENGTH)
	String getPromoCodeGroupName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/* Action securities */

	/**
	 * Indicates whether "promo code group" can be modified or not
	 *
	 * @return permission level for the "promo code group" modification
	 */
	BCnPermissionLevel getPromoCodeGroupModificationPermissionLevel();

	/**
	 * Indicates whether "promo code group" can be modified or not
	 *
	 * @return permission level for the "promo code group" modification
	 */
	BCnPermissionLevel getPromoCodeGroupDeletionPermissionLevel();

}
