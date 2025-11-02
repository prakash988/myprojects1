package com.bcpraha.prj.sdbp.bl.facade.to.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDateValueHistoryITO}
 * </p>
 * <p>
 * Description: The "Date" value history ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 11. 2014 10:44:17
 */
@PlTO
public interface BCiDateValueHistoryITO extends BCiValueHistoryITO<Date> {

	/**
	 * @return the modification type
	 */
	BCnDateValueModificationType getModificationType();

	/**
	 * @return the delta in days
	 */
	Integer getDeltaInDays();
}
