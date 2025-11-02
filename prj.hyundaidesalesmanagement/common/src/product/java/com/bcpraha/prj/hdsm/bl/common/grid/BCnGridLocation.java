package com.bcpraha.prj.hdsm.bl.common.grid;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridLocation;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnGridLocation}
 * </p>
 * <p>
 * Description: All registered application grid locations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny, Stefan Felber
 * @version $Rev: 550 $
 * @date 20.2.2013 10:45:14, 12.12.2019
 */
@PlEnum(generateConstants = true)
public enum BCnGridLocation implements BCiGridLocation {

	EMPTY("EMPTY", null),
	BENUTZER_GRID("Benutzer grid location", BCnBenutzerGridViewType.class),
	HAENDLER_GRID("Haendler grid location", BCnHaendlerGridViewType.class),
	LW_PLANER_GRID("LW planer grid location", BCnLwPlanerGridViewType.class),
	VFW_PLANER_GRID("VFW planer grid location", BCnVfwPlanerGridViewType.class),
	FBC_PLANNER_GRID("FBC-VFW planer grid location", BCnFbcVfwPlanerGridViewType.class),
	MEINE_FZG_GRID("Meine fahrzeuge grid location", BCnMeineFzgGridViewType.class),

	MEINE_ANFRAGE_GRID("Meine Anfrage grid location", BCnAnfrageGridViewType.class),
	VB_MONITOR_GRID("Volumen Bonus monitor grid location", BCnVbMonitorGridViewType.class),
	REPORT_ARCHIVE_GRID("Report archive grid location", BCnReportArchivGridViewType.class),
	KUNDENAUFTRAGSBANK_FAHRZEUGE_GRID("KundenauftragsbankFahrzeuge grid location", BCnKundenauftragsbankFahrzeugeGridViewType.class);

	private final String text;
	private final Class<? extends BCiGridViewType> viewTypeClass;

	/**
	 * @param aText text
	 * @param aViewTypeClass when this value is set to <code>null</code>, it is expected, that a
	 * 		required grid configuration is persisted in a storage under the name of this constant.
	 * 		When this constant represents only an application configuration based upon another
	 * 		persisted one, set here such constant.
	 */
	BCnGridLocation(String aText, Class<? extends BCiGridViewType> aViewTypeClass) {
		this.text = aText;
		this.viewTypeClass = aViewTypeClass;
	}

	@Override
	public String getText() {
		return this.text;
	}

	@Override
	public String getName() {
		return this.getName();
	}

	@Override
	public String getProgramCode() {
		return this.name();
	}

	@Override
	public Class<? extends BCiGridViewType> getViewTypeClass() {
		return this.viewTypeClass;
	}

}
