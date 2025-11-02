package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationFilterOTO}
 * </p>
 * <p>
 * Description: Protocol authorization filter OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.12.2021 9:50
 */
@PlTO
public interface BCiProtocolAuthorizationFilterOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO {

	/**
	 * @return protocol authorization type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_TYPE_NULLABLE)
	BCnProtocolAuthorizationType getProtocolAuthorizationType();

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
	 * @return the protocol level
	 */
	@NotNull
	BCnProtocolAuthorizationProtocolLevel getProtocolLevel();

	/**
	 * @return the type of the restriction value (percentage / amount)
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionType getRestrictionType();

	/**
	 * @return true, if only active promo codes are considered
	 */
	boolean isOnlyActivePromoCodes();

	/**
	 * @return true, if unused promo codes are also considered
	 */
	boolean isUnusedPromoCodesIncluded();

	/**
	 * @return is protocol base condition filter active
	 */
	boolean isProtocolBaseConditionFilterActive();

	/**
	 * @return base condition reference date
	 */
	Date getProtocolBaseConditionReferenceDate();

	/**
	 * @return the currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return export type
	 */
	@NotNull
	BCnProtocolAuthorizationExportType getExportType();

	/**
	 * @return filter field permission level
	 */
	BCnPermissionLevel getProtocolBaseConditionReferenceDateFieldPermissionLevel();

}
