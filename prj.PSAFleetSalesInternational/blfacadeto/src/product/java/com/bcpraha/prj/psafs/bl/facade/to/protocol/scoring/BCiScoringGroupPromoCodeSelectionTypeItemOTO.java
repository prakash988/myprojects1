package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;

/**
 * <p>
 * Title: {@link BCiScoringGroupPromoCodeSelectionTypeItemOTO}
 * </p>
 * <p>
 * Description: Scoring group promo code slection type OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2023 15:42
 */
@PlTO
public interface BCiScoringGroupPromoCodeSelectionTypeItemOTO extends BCiOutputDataObject {

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * @return promo code selection type
	 */
	@Nullable(value = false)
	BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType();

	/**
	 * @return field permission level
	 */
	BCnPermissionLevel getFieldPermissionLevel();

}
