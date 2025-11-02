package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiDealerCareDataOTO}
 * </p>
 * <p>
 * Description: Dealer care data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 11. 02. 2016 11:06:37
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiDealerCareDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the sales area associated with the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalesArea();

	/**
	 * @return the preferred sales area associated with the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPreferredSalesArea();

	/**
	 * @return the type of the sales area
	 */
	@Nullable(value = false)
	BCnSalesAreaType getSalesAreaType();

	/**
	 * @return the KAM sales area. 
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getKamSalesArea();
	
	/**
	 * @return the preferred KAM sales area. It is not <code>null</code> if the KAM sales area has to be overwritten.
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPreferredKamSalesArea();

	/**
	 * @return the type of the KAM sales area
	 */
	@Nullable(value = false)
	BCnSalesAreaType getKamSalesAreaType();
	
	/**
	 * @return Name of the responsible "KAM" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return Name of the responsible "B2B" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleSalesAreaB2bUserName();

	/* Action securities */

	/**
	 * Indicates whether "dealer care data" can be modified or not
	 * 
	 * @return permission level for the "dealer care data" modification
	 */
	BCnPermissionLevel getDealerCareDataModificationPermissionLevel();

	/**
	 * @return permission level for the "KAM sales area" report generation
	 */
	BCnPermissionLevel getKamSalesAreaGenerationReportPermissionLevel();

}
