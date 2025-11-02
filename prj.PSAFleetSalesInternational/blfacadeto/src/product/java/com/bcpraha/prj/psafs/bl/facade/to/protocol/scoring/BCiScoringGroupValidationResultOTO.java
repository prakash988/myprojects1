package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiScoringGroupValidationResultOTO}
 * </p>
 * <p>
 * Description: Scoring group validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.08.2023 12:15
 */
@PlTO
public interface BCiScoringGroupValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return message
	 */
	BCiMessageOTO getMessage();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/**
	 * @return maximal protocol type count
	 */
	Integer getMaximalProtocolTypeCount();

	/**
	 * @return promo code selection type list
	 */
	@Valid
	List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> getPromoCodeSelectionTypeList();

	/**
	 * @return protocol type list
	 */
	@Valid
	List<BCiScoringGroupProtocolTypeItemOTO> getProtocolTypeList();

	/* Field permissions */

	/**
	 * Indicates whether "valid until" field can be modified or not
	 *
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * Indicates whether "protocol type list" field can be modified or not
	 *
	 * @return permission level for "protocol type list" field modification
	 */
	BCnPermissionLevel getProtocolTypeListFieldPermissionLevel();

}
