package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelAttributeItemOTO}
 * </p>
 * <p>
 * Description: External FPC car model attribute OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.01.2023 13:45
 */
@BlTO
public interface BCiExternalFpcCarModelAttributeItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car model version id
	 */
	BCcDataId getExternalCarModelAttributeId();

	/**
	 * @return car line code
	 */
	String getCarLineCode();

	/**
	 * @return technical data type
	 */
	String getTechnicalDataTypeCode();

	/**
	 * @return attribute code
	 */
	String getAttributeCode();

	/**
	 * @return attribute name
	 */
	String getAttributeName();

}
