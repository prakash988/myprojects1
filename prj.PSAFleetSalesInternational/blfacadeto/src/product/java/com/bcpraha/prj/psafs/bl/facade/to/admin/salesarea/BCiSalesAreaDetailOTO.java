package com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiSalesAreaDetailOTO}
 * </p>
 * <p>
 * Description: Sales area detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.06.2021 10:36
 */
@PlTO
@BlTO
public interface BCiSalesAreaDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * Gets sales area id.
	 *
	 * @return the sales area id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	BCcDataId getSalesAreaId();

	/**
	 * @return sales area type
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_TYPE_NULLABLE)
	BCnSalesAreaType getSalesAreaType();

	/**
	 * Gets the sales area name.
	 *
	 * @return the sales area name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_LENGTH)
	String getSalesAreaName();

	/**
	 * Gets region name
	 *
	 * @return the region name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_REGION_ENTITY.REGION_NAME_LENGTH)
	String getRegionName();

	/**
	 * Gets the business type
	 *
	 * @return the business type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.BUSINESS_TYPE_NULLABLE)
	BCnDealerBusinessType getBusinessType();

	/**
	 * Gets responsible user.
	 *
	 * @return the responsible user
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * Gets is default for zone manager sales area
	 *
	 * @return is default
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_NULLABLE)
	Boolean getIsDefault();

	/**
	 * @return dealer (slave) sales area list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getDealerSalesAreaList();

	/* Field permissions */

	/**
	 * @return business type field permission level
	 */
	BCnPermissionLevel getBusinessTypeFieldPermissionLevel();

	/**
	 * @return region field permission level
	 */
	BCnPermissionLevel getRegionFieldPermissionLevel();

	/**
	 * @return responsible user field permission level
	 */
	BCnPermissionLevel getResponsibleUserFieldPermissionLevel();

	/**
	 * @return is default field permission level
	 */
	BCnPermissionLevel getIsDefaultFieldPermissionLevel();

	/**
	 * @return dealer (slave) sales area field permission level
	 */
	BCnPermissionLevel getDealerSalesAreaFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether sales area can be modified or not
	 *
	 * @return permission level for the sales area modification
	 */
	BCnPermissionLevel getSalesAreaModificationPermissionLevel();

	/**
	 * Indicates whether sales area can be deleted or not
	 *
	 * @return permission level for the sales area deletion
	 */
	BCnPermissionLevel getSalesAreaDeletionPermissionLevel();

}
