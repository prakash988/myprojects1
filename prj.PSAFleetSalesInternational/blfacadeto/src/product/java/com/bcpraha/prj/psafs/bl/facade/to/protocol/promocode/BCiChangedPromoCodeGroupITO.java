package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoCodeGroupITO}
 * </p>
 * <p>
 * Description: changed promo code group ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/2/2020 1:43 PM
 */
@PlTO
public interface BCiChangedPromoCodeGroupITO extends BCiPromoCodeGroupITO, BCiVersionable {

	/**
	 * @return the identifier of the promo code group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	BCcDataId getPromoCodeGroupId();
}
