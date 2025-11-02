package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewProtocolAccountingDefinitionITO}
 * </p>
 * <p>
 * Description: New protocol accounting definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 10:08
 */
@PlTO
public interface BCiNewProtocolAccountingDefinitionITO extends BCiProtocolAccountingDefinitionITO {

	/**
	 * Gets promo code id.
	 *
	 * @return the promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * Gets sub sub channel id.
	 *
	 * @return the sub sub channel id
	 */
	BCcDataId getSubSubChannelId();

	/**
	 * @return source protocol accounting definition id (optional) for split
	 */
	@Nullable(value = true)
	BCcDataId getSourceProtocolAccountingDefinitionId();

}
