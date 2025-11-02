package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusExclusionConditionITO}
 * </p>
 * <p>
 * Description: Bonus exclusion condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 16:17
 */
@PlTO
public interface BCiBonusExclusionConditionITO extends BCiInputDataObject {

	/**
	 * @return exclusion type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_TYPE_NULLABLE)
	BCnBonusExclusionType getExclusionType();

	/**
	 * @return valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

}
