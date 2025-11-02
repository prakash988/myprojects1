package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiForecastErfassungOTO}
 * </p>
 * <p>
 * Description: BCiForecastOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/12/2020 6:13 PM
 */
@PlTO
public interface BCiForecastErfassungOTO extends BCiOutputDataObject {

	/**
	 * @return list of model set, for dynamic columns in ubersicht or erfassung mask
	 */
	List<BCiForecastModellSetOTO> getModellSetList();

	/**
	 * @return Region name
	 */
	String getRegionName();

	/**
	 * @return distrikt data for forecast mask erfassung - distrikt and his child (vertriebkanale)
	 */
	BCiForecastItemOTO getDataDistrikt();

	/**
	 * @return data for forecast mask erfassung - list of haendler for distrikt and his child (vertriebkanale)
	 */
	List<BCiForecastItemOTO> getDataHaendlerItemList();

	/**
	 * @return data for rf limit for years
	 */
	List<BCiForecastErfassungLimitItemOTO> getRFLimitItemList();

	/**
	 * Resolves permission level for modify forecast - AbgabeDLV
	 *
	 * @return permission level for AbgabeDLV
	 */
	BCnPermissionLevel getForecastAbgabeDLV();

	/**
	 * Resolves permission level for modify forecast - ZurueckDLV
	 *
	 * @return permission level for ZurueckDLV
	 */
	BCnPermissionLevel getForecastZurueckDLV();

	/**
	 * Resolves permission level for modify forecast - AbgabeRL
	 *
	 * @return permission level for AbgabeRL
	 */
	BCnPermissionLevel getForecastAbgabeRL();

	/**
	 * Resolves permission level for modify forecast - ZurueckRL
	 *
	 * @return permission level for ZurueckRL
	 */
	BCnPermissionLevel getForecastZurueckRL();

	/**
	 * Resolves permission level for modify forecast - Abschliessen
	 *
	 * @return permission level for Abschliessen
	 */
	BCnPermissionLevel getForecastAbschliessen();

	/**
	 * Resolves permission level for modify forecast - button Bearbeiten
	 *
	 * @return permission level for button Bearbeiten
	 */
	BCnPermissionLevel getForecastBearbeiten();

	/**
	 * Resolves permission level to create new forecast - button Neuer Forecast
	 *
	 * @return permission level for button Neuer Forecast
	 */
	BCnPermissionLevel getForecastNeu();
}