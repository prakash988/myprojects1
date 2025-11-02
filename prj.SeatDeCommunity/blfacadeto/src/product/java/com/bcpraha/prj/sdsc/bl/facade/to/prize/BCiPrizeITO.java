package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPrizeITO}
 * </p>
 * <p>
 * Description: Prize ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2019 15:40
 */
@PlTO
public interface BCiPrizeITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the prize
	 *
	 * @return identifier of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_NULLABLE)
	BCcDataId getPrizeId();

	/**
	 * @return is active
	 */
	boolean isActive();

	/**
	 * @return the date/time when the prize was won
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.WON_AT_NULLABLE)
	Date getWonAt();

	/**
	 * @return won by
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE)
	BCcDataId getSalesmanId();

	/**
	 * @return prize count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE)
	Integer getPrizeCount();

	/**
	 * @return is refused
	 */
	boolean isPrizeRefused();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return document id
	 */
	BCcDataId getDocumentId();

}
