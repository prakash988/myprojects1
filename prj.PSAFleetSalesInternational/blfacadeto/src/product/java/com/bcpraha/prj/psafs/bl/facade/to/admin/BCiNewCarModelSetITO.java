package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCarModelSetITO}
 * </p>
 * <p>
 * Description: New Car model set ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:35
 */
@PlTO
public interface BCiNewCarModelSetITO extends BCiCarModelSetITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

}
