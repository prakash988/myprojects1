package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelSpecialSerieItemOTO}
 * </p>
 * <p>
 * Description: External FPC car model serie item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2023 15:46
 */
@BlTO
public interface BCiExternalFpcCarModelSpecialSerieItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car line id
	 */
	BCcDataId getExternalCarLineId();

	/**
	 * @return serie code
	 */
	String getCarModelSpecialSerieCode();

}
