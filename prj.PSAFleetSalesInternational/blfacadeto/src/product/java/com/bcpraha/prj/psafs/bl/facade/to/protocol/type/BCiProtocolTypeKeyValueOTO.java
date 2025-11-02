package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolTypeKeyValueOTO}
 * </p>
 * <p>
 * Description: Protocol type key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.10.2020 14:47
 */
@PlTO
public interface BCiProtocolTypeKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the protocol level
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE)
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return the protocol buyback type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE)
	BCnProtocolBuybackType getProtocolBuybackType();

}
