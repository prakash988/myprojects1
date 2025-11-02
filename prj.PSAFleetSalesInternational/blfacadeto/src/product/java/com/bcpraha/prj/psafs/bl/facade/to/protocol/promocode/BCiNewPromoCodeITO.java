package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewPromoCodeITO}
 * </p>
 * <p>
 * Description: new promo code ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/4/2020 8:53 AM
 */
@PlTO
public interface BCiNewPromoCodeITO extends BCiPromoCodeITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();
}
