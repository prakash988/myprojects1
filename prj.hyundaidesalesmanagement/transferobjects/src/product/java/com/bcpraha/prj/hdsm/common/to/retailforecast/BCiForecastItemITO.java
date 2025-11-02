package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;

/**
 * <p>
 * Title: {@link BCiForecastItemITO}
 * </p>
 * <p>
 * Description: BCiForecastWertITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/21/2020 3:41 PM
 */
@PlTO
public interface BCiForecastItemITO extends BCiInputDataObject {

	/**
	 * @return id distrikt, haendler or vertrieb kanale
	 */
	Long getIdItem();

	/**
	 * @return line level (Distrikt, Haendler or VertriebKanale)
	 */
	BCnForecastWertNodeTyp getForecastWertNodeTyp();

	/**
	 * @return list of vertrieb kanale with values
	 */
	//List<BCiForecastVertriebKanaleITO> getVertriebKanaleList();

	/**
	 * @return id RFStichtagDistrikt only for line type of distrikt
	 */
	Long getIdRFStichtagDistrikt();

	/**
	 * @return children - list of vertrieb kanale with values
	 */
	List<BCiForecastItemITO> getChildren();

	/**
	 * @return list of model set with values for Vertrieb_kanale
	 * represent columns of modell set with values
	 */
	Map<Long, BCiForecastModellSetWertITO> getModellSetWertValues();
}
