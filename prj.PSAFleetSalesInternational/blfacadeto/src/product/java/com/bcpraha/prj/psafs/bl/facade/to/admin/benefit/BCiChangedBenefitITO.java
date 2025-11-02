package com.bcpraha.prj.psafs.bl.facade.to.admin.benefit;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBenefitITO}
 * </p>
 * <p>
 * Description: Changed Benefit ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:12
 */
@PlTO
public interface BCiChangedBenefitITO extends BCiBenefitITO, BCiVersionable {

	/**
	 * @return benefit id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE)
	BCcDataId getBenefitId();
}
