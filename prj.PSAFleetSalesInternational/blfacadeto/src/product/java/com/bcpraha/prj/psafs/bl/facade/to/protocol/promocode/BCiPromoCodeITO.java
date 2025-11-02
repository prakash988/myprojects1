package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoCodeITO}
 * </p>
 * <p>
 * Description: promo code ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/4/2020 8:36 AM
 */
@PlTO
public interface BCiPromoCodeITO extends BCiInputDataObject {

	/**
	 * @return promo code group id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	BCcDataId getPromoCodeGroupId();

	/**
	 * @return the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	String getPromoCode();

	/**
	 * @return the promo code name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NAME_LENGTH)
	String getPromoCodeName();

	/**
	 * @return the start date of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the promo code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return sub sub channel id list
	 */
	List<BCcDataId> getSubSubChannelIdList();
}
