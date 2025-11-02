package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stLoginDataOTO}
 * </p>
 * <p>
 * Description: C1st login data TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 11.08.2023 17:09
 */
public interface BCiC1stLoginDataOTO extends BCiOutputDataObject{

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

}
