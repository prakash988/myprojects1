package com.bcpraha.prj.hdsm.bl.common.util;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;

/**
 * <p>
 * Title: {@link BCsDatePeriodUtils}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 29.04.2020 9:06
 */
public class BCsDatePeriodUtils {

	private BCsDatePeriodUtils() {
	}

	/* NPTASK ladislav.nagy 29.04.2020 0:31 Implement automated test to it */
	// In Common, more Common than in AbstractPlaner
	public static List<BCiDatePeriod> getInversePeriodList(List<BCiDatePeriod> aSortedPeriodList, int aJahr) {

		List<BCiDatePeriod> result = new ArrayList<>();
		// date till that all found gaps were protocolled into the inverse list
		Date datumSolveUpTo = BCsHMDDateUtils.getLastDateOfYear(aJahr - 1);
		for (BCiDatePeriod p : aSortedPeriodList) {
			if (datumSolveUpTo.compareTo(p.getEnd()) < 0) {
				// Imagine two periods in a row 1.1.-5.1 and 6.1.-9.1. There is no gap between them.
				Date nextBeginMinus1Day = BCsDateUtils.addDays(p.getBegin(), -1);
				if (datumSolveUpTo.compareTo(nextBeginMinus1Day) >= 0) {
					datumSolveUpTo = p.getEnd();
				}
				else {
					result.add(new BCcDatePeriod(BCsDateUtils.addDays(datumSolveUpTo, +1), nextBeginMinus1Day));
					datumSolveUpTo = p.getEnd();
				}
			}
		}
		if (datumSolveUpTo.compareTo(BCsHMDDateUtils.getLastDateOfYear(aJahr)) < 0) {
			result.add(new BCcDatePeriod(BCsDateUtils.addDays(datumSolveUpTo, +1), BCsHMDDateUtils.getLastDateOfYear(aJahr)));
		}
		return result;
	}

}
