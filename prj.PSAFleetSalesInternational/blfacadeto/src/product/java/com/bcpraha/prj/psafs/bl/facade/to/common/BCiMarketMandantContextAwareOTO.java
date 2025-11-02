package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiMarketMandantContextAwareOTO}
 * </p>
 * <p>
 * Description: Market/Mandant context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2020 10:32
 */
@PlTO
public interface BCiMarketMandantContextAwareOTO extends BCiMarketContextAwareOTO {

	/**
	 * @return mandant key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_MANDANT_ENTITY.MANDANT_ID_NULLABLE)
	BCiMandantKeyValueOTO getMandant();

	/**
	 * @return mandant code
	 */
	String getMandantCode();

	/**
	 * @return mandant field permission level
	 */
	BCnPermissionLevel getMandantFieldPermissionLevel();
}
