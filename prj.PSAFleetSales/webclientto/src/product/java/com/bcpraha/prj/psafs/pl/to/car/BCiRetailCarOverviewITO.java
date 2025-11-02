package com.bcpraha.prj.psafs.pl.to.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;

/**
 * <p>Title: {@link BCiRetailCarOverviewITO}</p>
 * <p>Description: TO what keeping request params for retail car overview.</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 27. 2. 2014 14:08:28
 * @version $Rev$
 *
 */

@PlTO
public interface BCiRetailCarOverviewITO extends BCiInputDataObject {

	/**
	 * @return type of the car overview
	 */
	BCnRetailCarOverviewType getRetailCarOverviewType();
	
	/**
	 * @return identifier of the region
	 */
	BCcDataId getRegionId();

	/**
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();
	
	
}
