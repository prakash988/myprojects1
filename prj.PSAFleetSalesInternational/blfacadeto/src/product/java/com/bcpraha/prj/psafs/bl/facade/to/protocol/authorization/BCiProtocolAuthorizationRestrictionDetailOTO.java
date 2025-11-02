package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionDetailOTO}
 * </p>
 * <p>
 * Description: The protocol authorization discount detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.10.2021 17:33
 */
@PlTO
public interface BCiProtocolAuthorizationRestrictionDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the protocol authorization restriction
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE)
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return the protocol authorization level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCnMandant getMandant();

	/**
	 * @return the protocol authorization level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_NULLABLE)
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return the protocol behavior
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_BEHAVIOR_NULLABLE)
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return the promo code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROMO_CODE_ID_NULLABLE)
	String getPromoCode();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the car model name
	 */
	String getCarLineName();

	/**
	 * @return the car utilization
	 */
	String getCarUtilization();

	/**
	 * @return the restriction type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_TYPE_NULLABLE)
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return the restriction value
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_NULLABLE)
	BigDecimal getRestrictionValue();

	/**
	 * @return the currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return minimal restriction value
	 */
	BigDecimal getMinimalRestrictionValue();

	/**
	 * @return maximal restriction value
	 */
	BigDecimal getMaximalRestrictionValue();

	/**
	 * @return protocol authorization restriction conflict list
	 */
	List<BCiProtocolAuthorizationRestrictionConflictOTO> getProtocolAuthorizationRestrictionConflictList();

	/* Field securities */

	/**
	 * Indicates whether "car model code" field can be visible or not
	 *
	 * @return permission level for the car model code field
	 */
	BCnPermissionLevel getCarModelCodeFieldPermissionLevel();

	/**
	 * Indicates whether "car model name" field can be visible or not
	 *
	 * @return permission level for the car model name field
	 */
	BCnPermissionLevel getCarModelNameFieldPermissionLevel();

	/**
	 * Indicates whether "car line name" field can be visible or not
	 *
	 * @return permission level for the car line name field
	 */
	BCnPermissionLevel getCarLineNameFieldPermissionLevel();

	/**
	 * Indicates whether "car utilization" field can be visible or not
	 *
	 * @return permission level for the car utilization field
	 */
	BCnPermissionLevel getCarUtilizationFieldPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "protocol authorization restriction" can be modified or not
	 *
	 * @return permission level for the "protocol authorization restriction" modification
	 */
	BCnPermissionLevel getProtocolAuthorizationRestrictionModificationPermissionLevel();

	/**
	 * @return the permission level for showing the protocol authorization restriction history list
	 */
	BCnPermissionLevel getViewProtocolAuthorizationRestrictionHistoryListPermissionLevel();

}
