package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiScoringGroupITO}
 * </p>
 * <p>
 * Description: Scoring group ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 10:03
 */
@PlTO
public interface BCiScoringGroupITO extends BCiInputDataObject {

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
	BCcDataId getCarModelSetId();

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
	 * @return promo code selection type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType();

	/**
	 * @return default protocol validity type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	BCnProtocolValidityType getDefaultProtocolValidityType();

	/**
	 * @return protocol type id list
	 */
	@Valid
	List<BCiScoringGroupProtocolTypeITO> getProtocolTypeList();

}
