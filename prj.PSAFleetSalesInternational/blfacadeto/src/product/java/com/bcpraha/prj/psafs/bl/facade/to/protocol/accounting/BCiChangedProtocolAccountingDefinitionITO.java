package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedProtocolAccountingDefinitionITO}
 * </p>
 * <p>
 * Description: Changed protocol accounting definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 10:10
 */
@PlTO
public interface BCiChangedProtocolAccountingDefinitionITO extends BCiProtocolAccountingDefinitionITO, BCiVersionable {

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE)
	BCcDataId getProtocolAccountingDefinitionId();

}
