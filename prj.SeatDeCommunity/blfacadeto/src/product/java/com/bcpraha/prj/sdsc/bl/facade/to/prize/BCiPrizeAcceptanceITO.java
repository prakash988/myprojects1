package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPrizeAcceptanceITO}
 * </p>
 * <p>
 * Description: Prize acceptance ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.05.2019 11:27
 */
@PlTO
public interface BCiPrizeAcceptanceITO extends BCiInputDataObject {

	/**
	 * Gets identifier of the prize
	 *
	 * @return identifier of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_NULLABLE)
	BCcDataId getPrizeId();

	/**
	 * @return prize acceptance decision type
	 */
	@NotNull
	BCnPrizeAcceptanceDecisionType getPrizeAcceptanceDecisionType();

	/**
	 * @return accepted prize count
	 */
	Integer getAcceptedPrizeCount();

}
