package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMarketContextAwareOTO}
 * </p>
 * <p>
 * Description: Market mandant context aware OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.11.2020 23:02
 */
@PlTO
public interface BCiMarketContextAwareOTO extends BCiOutputDataObject {

	/**
	 * @return market key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getMarket();

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * @return permission for market field
	 */
	BCnPermissionLevel getMarketFieldPermissionLevel();

}
