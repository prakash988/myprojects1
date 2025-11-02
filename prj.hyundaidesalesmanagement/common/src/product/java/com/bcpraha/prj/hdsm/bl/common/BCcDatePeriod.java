package com.bcpraha.prj.hdsm.bl.common;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcDatePeriod}
 * </p>
 * <p>
 * Description: Period which hold interval values and method
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 10/8/2019 3:49 PM
 */
/* HPTASK Stefan Felber 03.12 15:43:26 TEMPORALLY moved to coreintf project until refactoring of LW/VFW module is done  */
public class BCcDatePeriod implements BCiDatePeriod {

	/**
	 * Period begin date
	 */
	private Date begin;

	/**
	 * Period end date
	 */
	private Date end;

	/**
	 * Constructor
	 *
	 * @param aBegin the period begin
	 * @param aEnd the period end
	 */
	public BCcDatePeriod(Date aBegin, Date aEnd) {
		begin = aBegin;
		end = aEnd;
	}

	/**
	 * @return the begin
	 */
	@Override
	public Date getBegin() {
		return begin;
	}

	/**
	 * @return the end
	 */
	@Override
	public Date getEnd() {
		return end;
	}

}
