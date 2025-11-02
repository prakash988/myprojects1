package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPrizeAcceptanceDataOTO}
 * </p>
 * <p>
 * Description: Prize acceptance data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.05.2019 11:10
 */
@PlTO
public interface BCiPrizeAcceptanceDataOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the prize
	 *
	 * @return identifier of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_NULLABLE)
	BCcDataId getPrizeId();

	/**
	 * @return the name of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_LENGTH)
	String getPrizeName();

	/**
	 * @return the date/time when the prize is available and can be received by the used
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DEADLINE_NULLABLE)
	Date getRefusalDeadline();

	/**
	 * @return the price
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	BigDecimal getPrice();

	/**
	 * @return the number of prize items
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE)
	Integer getCount();

	/**
	 * @return the total price
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	BigDecimal getTotalPrice();

	/**
	 * @return the date/time when the prize was won
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.WON_AT_NULLABLE)
	Date getWonAt();

	/**
	 * @return prize acceptance decision type
	 */
	@NotNull
	BCnPrizeAcceptanceDecisionType getPrizeAcceptanceDecisionType();

	/**
	 * @return available prize acceptance decision types
	 */
	@NotNull
	List<BCnPrizeAcceptanceDecisionType> getAvailablePrizeAcceptanceDecisionTypeList();

}
