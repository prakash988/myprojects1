package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastModellSetWertOTO}
 * </p>
 * <p>
 * Description: BCiForecastModellSetOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.10.2020 9:41
 */
@PlTO(idProperty = "idModellSet")
public interface BCiForecastModellSetWertOTO extends BCiOutputDataObject {

	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return mark if modell set is defined for vetriebkanal
	 */
	Boolean getIsAvailableForVetriebKanal();

	/**
	 * @return forecast value
	 */
	Integer getWert();

	/**
	 * @return forecast value
	 */
	Integer getWertVorig();

	/**
	 * @return Aktuell Retails (IST)
	 */
	Long getRetailIst();

	//Long getIdRFForecastWert();
}
