package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarPoolDataOTO}
 * </p>
 * <p>
 * Description: The protocol request car pool data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.12.2020 16:42
 */
@PlTO
public interface BCiProtocolRequestCarPoolDataOTO extends BCiOutputDataObject {

	/**
	 * @return the list of car pool data per car brand
	 */
	List<BCiProtocolRequestCarPoolCarBrandItemOTO> getCarBrandList();

	/**
	 * @return the total number
	 */
	BCiProtocolRequestCarPoolItemOTO getTotalItem();

	/**
	 * @return total count data
	 */
	BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO getCarPoolTotalCountData();

}
