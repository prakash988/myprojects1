package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Date;

import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCsExternalC1stExportUtils}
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
 * @author simon.kohout
 * @date 24.10.2022 14:33
 */
public final class BCsExternalC1stExportUtils {

	/**
	 * Constructs {@link BCsExternalC1stExportUtils}
	 */
	private BCsExternalC1stExportUtils() {
	}

	/**
	 * Resolve total car count
	 *
	 * @param aProtocolEO protocol EO
	 * @return total car count
	 */
	public static Integer resolveTotalCarCount(BCcProtocolEO aProtocolEO) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date relevantDate;
		if (currentDate.before(aProtocolEO.getValidSince())) {
			relevantDate = aProtocolEO.getValidSince();
		}
		else if (currentDate.after(aProtocolEO.getValidUntil())) {
			relevantDate = aProtocolEO.getValidUntil();
		}
		else {
			relevantDate = currentDate;
		}

		int targetCarCount = aProtocolEO.getProtocolCarModelCollection().stream()
				.filter(e -> !e.isDeleted())
				.filter(e -> BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(e.getValidSince(), e.getValidUntil()), relevantDate))
				.filter(e -> e.getCarCount() != null)
				.mapToInt(BCcProtocolCarModelEO::getCarCount).sum();
		return targetCarCount;

	}

}
