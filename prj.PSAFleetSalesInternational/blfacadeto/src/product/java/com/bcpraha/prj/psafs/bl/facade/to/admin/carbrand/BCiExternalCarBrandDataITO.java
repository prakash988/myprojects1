package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiExternalCarBrandDataITO}
 * </p>
 * <p>
 * Description: External car brand data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2023 11:25
 */
@PlTO
public interface BCiExternalCarBrandDataITO extends BCiInputDataObject {

	/**
	 * @return car brand in
	 */
	@NotNull
	BCcDataId getCarBrandId();

	/**
	 * @return market id
	 */
	@NotNull
	BCcDataId getMarketId();

	/**
	 * @return external car pool car brand code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	String getExternalCarPoolCarBrandCode();
}
