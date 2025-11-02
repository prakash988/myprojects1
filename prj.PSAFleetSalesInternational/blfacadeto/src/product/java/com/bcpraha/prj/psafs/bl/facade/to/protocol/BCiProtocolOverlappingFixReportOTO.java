package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolOverlappingFixReportOTO}
 * </p>
 * <p>
 * Description: Protocol overlaping fix result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2022 16:13
 */
public interface BCiProtocolOverlappingFixReportOTO extends BCiOutputDataObject {

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return result list
	 */
	List<BCiProtocolOverlappingFixReportItemOTO> getResultList();
}
