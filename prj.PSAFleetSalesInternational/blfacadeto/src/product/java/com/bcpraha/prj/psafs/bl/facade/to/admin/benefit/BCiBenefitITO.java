package com.bcpraha.prj.psafs.bl.facade.to.admin.benefit;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBenefitITO}
 * </p>
 * <p>
 * Description: Benefit ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:14
 */
@PlTO
public interface BCiBenefitITO extends BCiInputDataObject {

	/**
	 * @return benefit name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_LENGTH)
	String getBenefitCode();

	/**
	 * @return benefit name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	String getBenefitName();

	/**
	 * @return default description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.DEFAULT_DESCRIPTION_NULLABLE)
	String getDefaultDescription();

}
