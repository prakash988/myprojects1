package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate.job.BCcBluelinkAktivierungsrateFahrzeugBrowseExportReportService;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateFahrzeugBrowseExportService}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */
@Service
public  class BCcBluelinkAktivierungsrateFahrzeugBrowseExportService extends BCcBluelinkAktivierungsrateFahrzeugBrowseExportReportService
		implements BCiCommonReportService<BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO> {
	protected static final String REPORT_NAME = "BluelinkAktivierungsrate_Fahrzeuge_Export";
	protected static final String REPORT_EXTENSION = "xlsx";

	protected static final int REPORT_START_DATA_ROW_INDEX = 1;
	protected static final int ROW_INDEX_STANDTAGE_SEIT_FAKT = 17;

	@Override
	public String getReportName() {
		return REPORT_NAME;
	}

	@Override
	public String getReportExtension() {
		return REPORT_EXTENSION;
	}

	@Override
	public int getReportStartDataRowIndex() {
		return REPORT_START_DATA_ROW_INDEX;
	}

	@Override
	public  int getRowIndexOfStandtageSeitFakturierung(){
		return ROW_INDEX_STANDTAGE_SEIT_FAKT;
	}

	@Override
	public  Map<Integer,String> getReportColumnMap() {
		Map<Integer,String> columnMap = new HashMap<>();
		columnMap.put(0, "districtCode");
		columnMap.put(1, "hauptHaendlerNummer");
		columnMap.put(2, "haendlerNummer");
		columnMap.put(3, "haendlerName");
		columnMap.put(4, "fgn");
		columnMap.put(5, "bluelinkStatus");
		columnMap.put(6, "modellName");
		columnMap.put(7, "verkaufstypCode");
		columnMap.put(8, "verkaufstypName");
		columnMap.put(9, "zulassungErfassungDatum");
		columnMap.put(10, "endkundeVerkaufstypCode");
		columnMap.put(11, "endkundeVerkaufstypName");
		columnMap.put(12, "endkundenVerkaufserfassDatum");

		return columnMap;
	}
}
