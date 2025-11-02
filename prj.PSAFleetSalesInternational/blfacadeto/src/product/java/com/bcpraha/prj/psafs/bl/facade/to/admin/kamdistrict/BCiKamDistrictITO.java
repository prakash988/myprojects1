package com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiKamDistrictITO}
 * </p>
 * <p>
 * Description: KAM district ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 17:09
 */
@PlTO
public interface BCiKamDistrictITO extends BCiInputDataObject {

	/**
	 * Gets kam district name.
	 *
	 * @return the kam district name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_LENGTH)
	String getKamDistrictName();

	/**
	 * Gets responsible user.
	 *
	 * @return the responsible user
	 */
	@Nullable(value = true)
	BCcDataId getResponsibleUserId();

}
