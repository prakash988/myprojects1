package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeDetailOTO}
 * </p>
 * <p>
 * Description: promo code detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/4/2020 8:57 AM
 */
@PlTO
@BlTO
public interface BCiPromoCodeDetailOTO
		extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	BCcDataId getPromoCodeId();

	/**
	 * @return promo code group key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPromoCodeGroup();

	/**
	 * @return the identifier of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	String getPromoCode();

	/**
	 * @return the identifier of the promo code name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_LENGTH)
	String getPromoCodeName();

	/**
	 * @return the start date of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the state
	 */
	BCnDataLifecycleState getState();

	/**
	 * @return the dynamic list of sub sub channels
	 */
	List<BCiPromoCodeSubSubChannelOTO> getSubSubChannelList();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/* Action securities */

	/**
	 * Indicates whether "promo code" field can be modified or not
	 *
	 * @return permission level for promo code field modification
	 */
	BCnPermissionLevel getPromoCodeFieldPermissionLevel();

	/**
	 * Indicates whether "valid since" field can be modified or not
	 *
	 * @return permission level for valid since field modification
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * Indicates whether "valid until" field can be modified or not
	 *
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * Indicates whether "sub sub channel list" field can be modified or not
	 *
	 * @return permission level for sub sub channel list field modification
	 */
	BCnPermissionLevel getSubSubChannelListFieldPermissionLevel();

	/**
	 * Indicates whether "promo code" can be modified or not
	 *
	 * @return permission level for the "promo code" modification
	 */
	BCnPermissionLevel getPromoCodeModificationPermissionLevel();

	/**
	 * Indicates whether "promo code" can be modified or not
	 *
	 * @return permission level for the "promo code" modification
	 */
	BCnPermissionLevel getPromoCodeDeletionPermissionLevel();

}
