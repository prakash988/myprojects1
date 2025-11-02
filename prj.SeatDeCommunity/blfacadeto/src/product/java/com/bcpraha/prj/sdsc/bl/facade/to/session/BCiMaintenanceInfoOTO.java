package com.bcpraha.prj.sdsc.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiMaintenanceInfoOTO}
 * </p>
 * <p>
 * Description: Maintenance info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.06.2019 12:00
 */
@PlTO
public interface BCiMaintenanceInfoOTO extends BCiOutputDataObject {

	/**
	 * @return is application disabled
	 */
	boolean isMaintenanceActive();

	/**
	 * @return maintenance duration in milliseconds
	 */
	Long getMaintenanceDurationInMilliseconds();

}
