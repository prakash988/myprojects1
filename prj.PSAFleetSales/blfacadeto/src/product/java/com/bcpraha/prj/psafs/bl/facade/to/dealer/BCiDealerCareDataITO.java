package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiDealerCareDataITO}
 * </p>
 * <p>
 * Description: Dealer care data ITO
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
 * @date 11. 02. 2016 11:11:37
 */
@PlTO
@BlTO
public interface BCiDealerCareDataITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the preferred KAM sales area
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	BCcDataId getPreferredSalesAreaId();

	/**
	 * @return the identifier of the preferred KAM sales area
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	BCcDataId getPreferredKamSalesAreaId();

}
