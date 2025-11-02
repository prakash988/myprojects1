package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;

/**
 * <p>
 * Title: {@link BCiScoringGroupValidationAttributesITO}
 * </p>
 * <p>
 * Description: Scoring group validation attributes ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.08.2023 12:35
 */
@PlTO
public interface BCiScoringGroupValidationAttributesITO extends BCiInputDataObject {

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	@Nullable(false)
	BCcDataId getMarketId();

	/**
	 * Gets mandant id.
	 *
	 * @return the mandant id
	 */
	@Nullable(false)
	BCcDataId getMandantId();

	/**
	 * Gets scoring group id.
	 *
	 * @return the scoring group id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * Gets car model set id.
	 *
	 * @return car model set id
	 */
	BCcDataId getCarModelSetId();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return is automatic scoring allowed
	 */
	boolean isAutomaticScoringAllowed();

	/**
	 * @return promo code selection type
	 */
	BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType();

	/**
	 * Gets scoring group protocol type list.
	 *
	 * @return scoring group protocol type list
	 */
	@Valid
	List<BCiScoringGroupProtocolTypeITO> getScoringGroupProtocolTypeList();

}
