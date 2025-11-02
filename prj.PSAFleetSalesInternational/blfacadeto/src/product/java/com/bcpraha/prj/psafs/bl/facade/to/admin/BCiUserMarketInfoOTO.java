package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserMarketInfoOTO}
 * </p>
 * <p>
 * Description: Market info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.07.2020 11:02
 */
@PlTO
public interface BCiUserMarketInfoOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return text
	 */
	String getMarketName();

}
