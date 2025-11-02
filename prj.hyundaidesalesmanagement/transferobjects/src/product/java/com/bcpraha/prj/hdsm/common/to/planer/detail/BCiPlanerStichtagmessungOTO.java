package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagmessungOTO}
 * </p>
 * <p>
 * Description: Stichtag messung OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 4:04 PM
 */
@PlTO
public interface BCiPlanerStichtagmessungOTO extends BCiOutputDataObject {

	/**
	 * Gets ID of stichtag messung
	 *
	 * @return ID of stichtag messung
	 */
	Long getIdStichtagmessung();

	/**
	 * Gets von datum
	 *
	 * @return datum
	 */
	Date getStichtagDatum();

	/**
	 * Gets string representation of time period for the given Stichtagmessung. String is already localized.
	 *
	 * @return Zeitraum is in case of LW planer name of month, in case of VFW planer description of quarter.
	 */
	String getZeitraum();
}
