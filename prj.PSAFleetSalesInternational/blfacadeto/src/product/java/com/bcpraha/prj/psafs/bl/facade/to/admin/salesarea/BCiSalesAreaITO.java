package com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSalesAreaITO}
 * </p>
 * <p>
 * Description: Sales area ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.06.2021 10:42
 */
@PlTO
public interface BCiSalesAreaITO extends BCiInputDataObject {

	/**
	 * @return sales area name
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE)
	String getSalesAreaName();

	/**
	 * @return responsible user id
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCcDataId getResponsibleUserId();

	/**
	 * Gets is default for zone manager sales area
	 *
	 * @return is default
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_NULLABLE)
	Boolean getIsDefault();

	/**
	 * @return dealer (slave) sales area id list
	 */
	List<BCcDataId> getDealerSalesAreaIdList();

}
