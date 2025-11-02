package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcLogisticCarModelVersionItemOTO}
 * </p>
 * <p>
 * Description: External FPC logistic car model version item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2023 14:52
 */
@BlTO
public interface BCiExternalFpcLogisticCarModelVersionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car line id
	 */
	BCcDataId getExternalCarLineId();

	/**
	 * @return logistic car model version code
	 */
	String getLogisticCarModelVersionCode();

}
