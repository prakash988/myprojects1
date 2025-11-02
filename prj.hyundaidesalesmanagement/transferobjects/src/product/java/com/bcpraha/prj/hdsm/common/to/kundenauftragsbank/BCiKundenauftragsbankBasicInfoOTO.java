package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankBasicInfoOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 01.11.2022 7:11
 */
@PlTO
public interface BCiKundenauftragsbankBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * return min date for datepicker filter
	 * @return
	 */
	Date getMinDate();

	/**
	 * getMaxDate and is also deafult date
	 * @return
	 */
	Date getMaxDate();

	/**
	 * getViewLastColumnsPermissionLevel
	 * @return
	 */
	BCnPermissionLevel getViewLastColumnsPermissionLevel();
}
