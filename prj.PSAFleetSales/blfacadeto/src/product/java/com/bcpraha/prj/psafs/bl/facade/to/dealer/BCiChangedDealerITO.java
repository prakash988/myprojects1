package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedDealerITO}
 * </p>
 * <p>
 * Description: Changed dealer ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.9.2013 14:53:00
 * @version $Rev$
 */
@PlTO
public interface BCiChangedDealerITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();
}
