package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionITO}
 * </p>
 * <p>
 * Description: Protocol accounting definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 10:04
 */
@PlTO
public interface BCiProtocolAccountingDefinitionITO extends BCiInputDataObject {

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

}
