package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewBonusITO}
 * </p>
 * <p>
 * Description: New bonus ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/07/2021 14:52
 */
@PlTO
public interface BCiNewBonusITO extends BCiBonusITO {

	/**
	 * @return the identifier of the associated customer
	 */
	@Nullable(value = false)
	BCcDataId getCustomerId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_NULLABLE)
	BCnBonusType getBonusType();

}
