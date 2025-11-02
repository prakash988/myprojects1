package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelOverlappingReportOTO}
 * </p>
 * <p>
 * Description: Protocol car model overlapping report OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2023 11:16
 */
public interface BCiProtocolCarModelOverlappingReportOTO extends BCiOutputDataObject {

	/**
	 * @return report item list
	 */
	List<BCiProtocolCarModelOverlappingReportItemOTO> getReportItemList();

}
