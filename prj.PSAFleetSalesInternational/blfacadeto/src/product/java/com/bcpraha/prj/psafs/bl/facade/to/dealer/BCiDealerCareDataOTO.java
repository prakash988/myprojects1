package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnSalesAreaAssigmentType;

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
 * @version $Rev$
 * @date 11. 02. 2016 11:06:37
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
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	BCiSalesAreaAssigmentOTO getSalesArea();

	/**
	 * @return the preferred sales area associated with the dealer
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	BCiSalesAreaAssigmentOTO getPreferredSalesArea();

	/**
	 * @return the type of the sales area assigment
	 */
	@Valid
	@Nullable(value = false)
	BCnSalesAreaAssigmentType getSalesAreaAssigmentType();

	/**
	 * @return Name of the responsible "B2B" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleZoneManagerUserName();

	/**
	 * @return if the scoring tool is supported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE)
	Boolean getIsScoringToolSupported();

	/* Field securities */

	/**
	 * @return permission level for if the scoring tool is supported
	 */
	BCnPermissionLevel getIsScoringToolSupportedFieldPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "dealer care data" can be modified or not
	 *
	 * @return permission level for the "dealer care data" modification
	 */
	BCnPermissionLevel getDealerCareDataModificationPermissionLevel();

}
