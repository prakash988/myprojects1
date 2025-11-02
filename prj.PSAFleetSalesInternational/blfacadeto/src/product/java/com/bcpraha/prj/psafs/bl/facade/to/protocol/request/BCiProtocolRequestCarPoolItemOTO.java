package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarPoolItemOTO}
 * </p>
 * <p>
 * Description: The protocol request car pool item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.12.2020 16:45
 */
@PlTO
public interface BCiProtocolRequestCarPoolItemOTO extends BCiOutputDataObject {

	/**
	 * @return the number of passenger cars
	 */
	Integer getPassengerCarCount();

	/**
	 * @return the number of commercial cars
	 */
	Integer getCommercialCarCount();

	/**
	 * @return the total number
	 */
	Integer getTotalCarCount();

}
