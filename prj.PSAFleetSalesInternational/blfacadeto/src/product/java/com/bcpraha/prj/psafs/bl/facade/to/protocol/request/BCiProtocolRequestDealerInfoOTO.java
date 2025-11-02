package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestDealerInfoOTO}
 * </p>
 * <p>
 * Description: The protcol request dealer info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.12.2020 15:21
 */
@PlTO
public interface BCiProtocolRequestDealerInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the city
	 */
	String getCity();

}
