package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedDealerCareDataITO}
 * </p>
 * <p>
 * Description: Changed dealer care data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 11. 02. 2016 11:05:37
 * @version $Rev$
 */
@PlTO
public interface BCiChangedDealerCareDataITO extends BCiDealerCareDataITO, BCiVersionable {

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

}
