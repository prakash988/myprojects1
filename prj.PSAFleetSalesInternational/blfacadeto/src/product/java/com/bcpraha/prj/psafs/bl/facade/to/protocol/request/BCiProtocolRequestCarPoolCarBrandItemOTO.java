package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarPoolCarBrandItemOTO}
 * </p>
 * <p>
 * Description: The protocol request car pool car brand item OTO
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
public interface BCiProtocolRequestCarPoolCarBrandItemOTO extends BCiProtocolRequestCarPoolItemOTO {

	/**
	 * @return the brand name
	 */
	String getBrandName();

}
