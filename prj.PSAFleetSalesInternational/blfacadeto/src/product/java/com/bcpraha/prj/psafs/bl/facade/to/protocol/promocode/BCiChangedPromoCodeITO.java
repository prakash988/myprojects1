package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoCodeITO}
 * </p>
 * <p>
 * Description: changed promo code ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/4/2020 8:55 AM
 */
@PlTO
public interface BCiChangedPromoCodeITO extends BCiPromoCodeITO, BCiVersionable {

	/**
	 * @return the identifier of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	BCcDataId getPromoCodeId();
}
