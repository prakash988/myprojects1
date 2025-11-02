package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseDataOTO}
 * </p>
 * <p>
 * Description: The protocol base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.09.2020 13:37
 */
@PlTO
@BlTO
public interface BCiProtocolBaseDataOTO extends BCiMarketMandantContextAwareOTO, BCiOpportunityAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the identifier of the associated customer
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return protocol base condition id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return the protocol code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_NULLABLE)
	String getProtocolCode();

	/**
	 * @return the protocol owner area (and responsible user)
	 */
	BCiAreaAssigmentOTO getProtocolOwnerArea();

	/**
	 * @return the valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the protocol type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * @return the list of promo codes
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	List<BCiProtocolPromoCodeOTO> getPromoCodeList();

	/**
	 * @return the protocol level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCnProtocolSalesType getSalesType();

	/**
	 * @return the protocol buyback type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCnProtocolBuybackType getBuybackType();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_NULLABLE)
	BCnProtocolState getProtocolState();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	BCnProtocolResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return financing type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.FINANCING_TYPE_NULLABLE)
	BCnProtocolFinancingType getProtocolFinancingType();

	/**
	 * @return tco code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_NULLABLE)
	BCiKeyValueOTO<String, String> getTcoCode();

	/**
	 * @return ccb code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_NULLABLE)
	BCiKeyValueOTO<String, String> getCashCcbCode();

	/**
	 * @return ccb code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_NULLABLE)
	BCiKeyValueOTO<String, String> getLeaserCcbCode();

	/**
	 * @return the "sent to customer" flag
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_SENT_TO_CUSTOMER_NULLABLE)
	boolean isSentToCustomer();

	/**
	 * @return the "signed" flag
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_SIGNED_NULLABLE)
	boolean isSigned();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

	/**
	 * @return is confidential
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	boolean isConfidential();

	/**
	 * @return distance unit type
	 */
	@Nullable(false)
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * @return name of the user who created the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return name of the user who created the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return the list of protocol benefits
	 */
	@Valid
	List<BCiProtocolBenefitOTO> getProtocolBenefitList();

	/**
	 * @return the protocol payment term
	 */
	@Nullable(false)
	@Valid
	BCiProtocolPaymentTermOTO getProtocolPaymentTerm();

	/* Field securities */

	/**
	 * Indicates whether "protocol owner area" field can be modified or not
	 *
	 * @return permission level for protocol owner area field modification
	 */
	BCnPermissionLevel getProtocolOwnerAreaFieldPermissionLevel();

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
	 * Indicates whether "protocol type" field can be modified or not
	 *
	 * @return permission level for protocol type field modification
	 */
	BCnPermissionLevel getProtocolTypeFieldPermissionLevel();

	/**
	 * Indicates whether "promo code" field can be modified or not
	 *
	 * @return permission level for promo code field modification
	 */
	BCnPermissionLevel getPromoCodeFieldPermissionLevel();

	/**
	 * Indicates whether "promo code" field can be deleted or not
	 *
	 * @return permission level for promo code field deletion
	 */
	BCnPermissionLevel getPromoCodeDeletionPermissionLevel();

	/**
	 * Indicates whether "protocol state" can be modified or not
	 *
	 * @return permission level for the "protocol state" modification
	 */
	BCnPermissionLevel getProtocolStatePermissionLevel();

	/**
	 * Indicates whether "responsible user group" can be modified or not
	 *
	 * @return permission level for the "responsible user group" modification
	 */
	BCnPermissionLevel getResponsibleUserGroupPermissionLevel();

	/**
	 * Indicates whether "protocol financing type" can be modified or not
	 *
	 * @return permission level for the "protocol financing type" modification
	 */
	BCnPermissionLevel getProtocolFinancingTypePermissionLevel();

	/**
	 * Indicates whether "tco code" can be modified or not
	 *
	 * @return permission level for the "tco code" modification
	 */
	BCnPermissionLevel getTcoCodePermissionLevel();

	/**
	 * Indicates whether "ccb code" can be modified or not
	 *
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel getCashCcbCodePermissionLevel();

	/**
	 * Indicates whether "ccb code" can be modified or not
	 *
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel getLeaserCcbCodePermissionLevel();

	/**
	 * Indicates whether "Sent to customer flag" can be modified or not
	 *
	 * @return permission level for the "Sent to customer flag" modification
	 */
	BCnPermissionLevel getIsSentToCustomerFlagPermissionLevel();

	/**
	 * Indicates whether "Signed flag" can be modified or not
	 *
	 * @return permission level for the "Signed flag" modification
	 */
	BCnPermissionLevel getIsSignedFlagPermissionLevel();

	/**
	 * Indicates whether "comment" can be modified or not
	 *
	 * @return permission level for the "comment" modification
	 */
	BCnPermissionLevel getCommentPermissionLevel();

	/**
	 * Indicates whether "internal comment" can be modified or not
	 *
	 * @return permission level for the "internal comment" modification
	 */
	BCnPermissionLevel getInternalCommentPermissionLevel();

	/**
	 * Indicates whether "is confidential" field can be modified or not
	 *
	 * @return permission level for is confidential field modification
	 */
	BCnPermissionLevel getIsConfidentialFlagPermissionLevel();

	/**
	 * Indicates whether "protocol benefit list" can be modified or not
	 *
	 * @return permission level for the "protocol benefit list" modification
	 */
	BCnPermissionLevel getProtocolBenefitListPermissionLevel();

	/* Security actions */

	/**
	 * Indicates whether "protocol request" can be created or not
	 *
	 * @return permission level for the "protocol request" creation
	 */
	BCnPermissionLevel getProtocolRequestCreationPermissionLevel();

	/**
	 * Indicates whether "protocol cancellation request" can be created or not
	 *
	 * @return permission level for the "protocol cancellation request" creation
	 */
	BCnPermissionLevel getProtocolCancellationRequestCreationPermissionLevel();

	/**
	 * Indicates whether "protocol base data" can be modified or not
	 *
	 * @return permission level for the "protocol base data" modification
	 */
	BCnPermissionLevel getProtocolBaseDataModificationPermissionLevel();

	/* Validation */

	/**
	 * @return true, if the force validation is required; the validation of attributes has to be called after entering the edit mode
	 */
	boolean isForceValidationRequired();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/* Available data*/

	/**
	 * @return the list of available responsible user groups
	 */
	List<BCnProtocolResponsibleUserGroup> getAvailableResponsibleUserGroupList();

}
