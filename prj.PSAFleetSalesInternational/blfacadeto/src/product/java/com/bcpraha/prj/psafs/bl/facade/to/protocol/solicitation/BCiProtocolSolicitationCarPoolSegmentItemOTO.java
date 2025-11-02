package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.Map;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarPoolSegmentItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarPoolSegmentItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool segment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 13:33
 */
@PlTO
public interface BCiProtocolSolicitationCarPoolSegmentItemOTO extends BCiCarPoolSegmentItemOTO {

	/**
	 * @return car count map
	 */
	Map<String, BCiProtocolSolicitationCarPoolCarCountCellValueOTO> getCarCountMap();

}
