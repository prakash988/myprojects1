package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiExternalCarBrandDataOTO}
 * </p>
 * <p>
 * Description: External car brand data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2023 11:18
 */
@PlTO
@BlTO
public interface BCiExternalCarBrandDataOTO extends BCiMarketContextAwareOTO {

	/**
	 * @return car brand in
	 */
	@NotNull
	BCcDataId getCarBrandId();

	/**
	 * @return car brand name
	 */
	String getCarBrandName();

	/**
	 * @return external car pool car brand code field name (e.g. Sirweb)
	 */
	String getExternalCarPoolCarBrandCodeLabel();

	/**
	 * @return external car pool car brand code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	String getExternalCarPoolCarBrandCode();

	/* Permissions */

	/**
	 * @return permission for modification
	 */
	BCnPermissionLevel getExternalCarBrandDataModificationPermissionLevel();

}
