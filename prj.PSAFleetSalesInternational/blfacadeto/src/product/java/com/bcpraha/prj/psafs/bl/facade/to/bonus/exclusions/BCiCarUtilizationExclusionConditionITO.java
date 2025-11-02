package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarUtilizationExclusionConditionITO}
 * </p>
 * <p>
 * Description: Car utilization exclusion condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 16:02
 */
@PlTO
public interface BCiCarUtilizationExclusionConditionITO extends BCiBonusExclusionConditionITO {

	/**
	 * @return car utilization type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	BCnCarUtilizationType getCarUtilizationType();

}
