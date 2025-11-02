package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungStichtagmessungOTO}
 * </p>
 * <p>
 * Description: Ausnahmegenehmigung stichtagmessung OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 3:38 PM
 */
@PlTO
public interface BCiPlanerAusnahmegenehmigungStichtagmessungOTO extends BCiOutputDataObject {

	/**
	 * Gets {@link List} of {@link BCiPlanerStichtagmessungOTO}
	 *
	 * @return {@link List} of {@link BCiPlanerStichtagmessungOTO}
	 */
	List<BCiPlanerStichtagmessungOTO> getStichtagmessung();

	/**
	 * Gets default ID of Stichtagmessung
	 *
	 * @return default ID of Stichtagmessung
	 */
	Long getDefaultIdStichtagmessung();
}
