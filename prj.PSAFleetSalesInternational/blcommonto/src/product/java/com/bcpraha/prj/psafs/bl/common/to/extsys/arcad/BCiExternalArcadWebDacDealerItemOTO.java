package com.bcpraha.prj.psafs.bl.common.to.extsys.arcad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalArcadWebDacDealerItemOTO}
 * </p>
 * <p>
 * Description: External arcad web DAC dealer item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.02.2023 10:24
 */
@BlTO
public interface BCiExternalArcadWebDacDealerItemOTO extends BCiOutputDataObject {

	/**
	 * @return arcad web dac reference id
	 */
	BCcDataId getArcadWebDacReferenceId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return web dac number
	 */
	String getWebDacNumber();

	/**
	 * @return the OIC code
	 */
	String getOic();

}
