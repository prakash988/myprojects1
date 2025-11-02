package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityITO;

/**
 * <p>
 * Title: {@link BCiProtocolITO}
 * </p>
 * <p>
 * Description: The protocol ITO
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
public interface BCiProtocolITO extends BCiOpportunityITO, BCiInputDataObject {

	/**
	 * @return the identifier of the protocol owner area
	 */
	BCcDataId getProtocolOwnerAreaId();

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
	BCcDataId getProtocolTypeId();

	/**
	 * @return the list of promo codes
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	List<BCcDataId> getPromoCodeList();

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
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_LENGTH)
	String getTcoCode();

	/**
	 * @return ccb code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_LENGTH)
	String getCashCcbCode();

	/**
	 * @return ccb code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_LENGTH)
	String getLeaserCcbCode();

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
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	boolean isConfidential();

	/**
	 * @return the list of protocol benefits
	 */
	@Valid
	List<BCiProtocolBenefitITO> getProtocolBenefitList();

}
