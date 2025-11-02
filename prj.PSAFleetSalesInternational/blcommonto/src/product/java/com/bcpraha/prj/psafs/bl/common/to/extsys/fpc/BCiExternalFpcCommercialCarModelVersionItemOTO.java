package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCommercialCarModelVersionItemOTO}
 * </p>
 * <p>
 * Description: External FPC commercial car model version item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2023 11:08
 */
@BlTO
public interface BCiExternalFpcCommercialCarModelVersionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car line id
	 */
	BCcDataId getExternalCarLineId();

	/**
	 * @return commercial car model version code
	 */
	String getCommercialCarModelVersionCode();

	/**
	 * @return commercial car model version name
	 */
	String getCommercialCarModelVersionName();

}
