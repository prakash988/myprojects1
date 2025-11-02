package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBonusCarModelReportItemOTO}
 * </p>
 * <p>
 * Description: bonus car model report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/24/2022 11:56 AM
 */
public interface BCiBonusCarModelReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	String getCarModelName();
}
