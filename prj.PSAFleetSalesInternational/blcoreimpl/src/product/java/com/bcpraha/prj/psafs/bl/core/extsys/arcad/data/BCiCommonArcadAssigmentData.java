package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiCommonArcadAssigmentData}
 * </p>
 * <p>
 * Description: Common arcad assignment data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 23:40
 */
public interface BCiCommonArcadAssigmentData extends BCiExternalMarketMandantDependantData {

	/**
	 * Gets data type.
	 *
	 * @return the data type
	 */
	BCnExternalArcadAssignmentDataType getDataType();

	/**
	 * Gets code pays ges.
	 *
	 * @return the code pays ges
	 */
	String getCodePaysGes();

	/**
	 * Gets code marque.
	 *
	 * @return the code marque
	 */
	String getCodeMarque();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	Date getDateModif();

	/**
	 * Gets date suppr.
	 *
	 * @return the date suppr
	 */
	Date getDateSuppr();

	@Override
	default String getMandantCode() {
		return getCodeMarque();
	}

	@Override
	default String getMarketCode() {
		return getCodePaysGes();
	}
}
