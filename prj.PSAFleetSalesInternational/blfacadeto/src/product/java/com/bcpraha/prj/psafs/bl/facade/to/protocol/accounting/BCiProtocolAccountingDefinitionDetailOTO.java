package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionDetailOTO}
 * </p>
 * <p>
 * Description: Protocol accounting definition detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 9:50
 */
@PlTO
@BlTO
public interface BCiProtocolAccountingDefinitionDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	BCcDataId getProtocolAccountingDefinitionId();

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROMO_CODE_ID_NULLABLE)
	BCiProtocolAccountingValidityKeyValueOTO getPromoCode();

	/**
	 * Gets sub sub channel.
	 *
	 * @return the sub sub channel
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	BCiProtocolAccountingValidityKeyValueOTO getSubSubChannel();

	/**
	 * Gets ope code.
	 *
	 * @return the ope code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_LENGTH)
	String getOpeCode();

	/**
	 * Gets eotp code.
	 *
	 * @return the eotp code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_LENGTH)
	String getEotpCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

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
	 * @return regular expression
	 */
	String getEotpCodeRegularExpression();

	/**
	 * @return invalid message if code does not math defined regular expression
	 */
	String getEotpCodeInvalidMessage();

	/* Action permissions */

	/**
	 * Indicates whether "protocol accounting definition" can be modified or not
	 *
	 * @return permission level for the "protocol accounting definition" modification
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionModificationPermissionLevel();

	/**
	 * Indicates whether "protocol accounting definition" can be deleted or not
	 *
	 * @return permission level for the "protocol accounting definition" deletion
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionDeletionPermissionLevel();

	/**
	 * Indicates whether "protocol accounting definition" can be terminated or not
	 *
	 * @return permission level for the "protocol accounting definition" termination
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionTerminationPermissionLevel();

}
