package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupBaseDataOTO}
 * </p>
 * <p>
 * Description: Scoring group base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 10:05
 */
@PlTO
@BlTO
public interface BCiScoringGroupBaseDataOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the scoring group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_NULLABLE)
	BCcDataId getScoringGroupId();

	/**
	 * @return scoring group code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_LENGTH)
	String getScoringGroupCode();

	/**
	 * @return scoring group name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_LENGTH)
	String getScoringGroupName();

	/**
	 * @return car model set key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCarModelSet();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return scoring group state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.STATE_NULLABLE)
	BCnScoringGroupState getScoringGroupState();

	/**
	 * @return solicitation order
	 */
	@Min(1)
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SOLICITATION_ORDER_NULLABLE)
	Integer getSolicitationOrder();

	/**
	 * @return is automatic scoring allowed
	 */
	boolean isAutomaticScoringAllowed();

	/**
	 * @return is automatic scoring allowed for default level
	 */
	boolean isAutomaticProtocolApprovalForDefaultLevelAllowed();

	/**
	 * @return the min forced manual solicitation scoring point threshold
	 */
	BigDecimal getMinForcedManualSolicitationScoringPointThreshold();

	/**
	 * @return promo code selection type list
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> getPromoCodeSelectionTypeList();

	/**
	 * @return default protocol validity type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	BCnProtocolValidityType getDefaultProtocolValidityType();

	/**
	 * @return protocol type item OTO
	 */
	@Valid
	List<BCiScoringGroupProtocolTypeItemOTO> getProtocolTypeList();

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

	/**
	 * @return maximal protocol type count
	 */
	Integer getMaximalProtocolTypeCount();

	/* Field permission */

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
	 * Indicates whether "protocol type list" field can be modified or not
	 *
	 * @return permission level for "protocol type list" field modification
	 */
	BCnPermissionLevel getProtocolTypeListFieldPermissionLevel();

	/**
	 * Indicates whether "car model set" field can be modified or not
	 *
	 * @return permission level for "car model set" field modification
	 */
	BCnPermissionLevel getCarModelSetFieldPermissionLevel();

	/**
	 * Indicates whether "is automatic scoring allowed" field can be modified or not
	 *
	 * @return permission level for "is automatic scoring allowed" field modification
	 */
	BCnPermissionLevel getIsAutomaticScoringAllowedFieldPermissionLevel();

	/* Action permission */

	/**
	 * Indicates whether "scoring group" can be modified or not
	 *
	 * @return permission level for the "scoring group" modification
	 */
	BCnPermissionLevel getScoringGroupBaseDataModificationPermissionLevel();

}
