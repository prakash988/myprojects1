package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.job.BCcKundenauftragsbankFahrzeugBrowseExportReportService;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeBrowseExportOTO;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankFahrzeugBrowseExportService}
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
 * @author nishanth.valappil
 * @date 13-06-2023 12:48
 */
@Service
public  class BCcKundenauftragsbankFahrzeugBrowseExportService extends BCcKundenauftragsbankFahrzeugBrowseExportReportService implements BCiCommonReportService<BCiKundenauftragsbankFahrzeugeBrowseExportOTO> {

	protected static final String REPORT_NAME = "Export";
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
		columnMap.put(0, "distrikt");
		columnMap.put(1, "hauptHdlNr");
		columnMap.put(2, "hdlNr");
		columnMap.put(3, "hdlName");
		columnMap.put(4, "produktionsstatus");
		columnMap.put(5, "geplantesErstzulassungsdatum");
		columnMap.put(6, "bestellNr");
		columnMap.put(7, "fscCode");
		columnMap.put(8, "modell");
		columnMap.put(9, "modellbezeichnung");
		columnMap.put(10,"farbe");
		columnMap.put(11,"fgn");
		columnMap.put(12,"endkundenName");
		columnMap.put(13,"kdVertragsdatum");
		columnMap.put(14,"kdVertragsart");
		columnMap.put(15,"fakturiertAm");
		columnMap.put(16,"ankunftHdlAm");
		columnMap.put(17,"standtageSeitFakturierung");
		columnMap.put(18,"standtageSeitLieferung");

		return columnMap;
	}
}
