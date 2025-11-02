package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoCodeGroupITO}
 * </p>
 * <p>
 * Description: promo code group ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/2/2020 1:36 PM
 */
@PlTO
public interface BCiPromoCodeGroupITO extends BCiInputDataObject {

	/**
	 * @return the promo code group name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_NAME_LENGTH)
	String getPromoCodeGroupName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();
}
