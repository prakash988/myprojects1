package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBonusLevelReportItemOTO}
 * </p>
 * <p>
 * Description: bonus level report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/24/2022 11:07 AM
 */
public interface BCiBonusLevelReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the order
	 */
	Integer getOrder();

	/**
	 * @return the volume from
	 */
	Integer getVolumeFrom();

	/**
	 * @return the volume to
	 */
	Integer getVolumeTo();

	/**
	 * @return the bonus value
	 */
	BigDecimal getBonusValue();
}
