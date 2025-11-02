package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.job.BCcKundenauftragsbankFahrzeugBrowseExportReportService;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeBrowseExportOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzhBrowseExportOTO;

/**
 * <p>
 * Title: {@link BCcMeineFzhBrowseExportService}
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
 * @author hp
 * @date 21-06-2023 13:15
 */
@Service
public  class BCcMeineFzhBrowseExportService  extends BCcMeineFzhBrowseExportReportService	implements BCiCommonReportService<BCiMeineFzhBrowseExportOTO> {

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
	public Map<Integer,String> getReportColumnMap() {
		Map<Integer,String> columnMap = new HashMap<>();
		int index =0;
		columnMap.put(index++,"region");
		columnMap.put(index++,"distrikt");
		columnMap.put(index++,"haendlerNummer");
		columnMap.put(index++,"haendlerName");
		columnMap.put(index++,"hauptHaendlerNummer");
		columnMap.put(index++,"hauptHaendlerName");
		columnMap.put(index++,"hauptPoolingHaendlerNummer");
		columnMap.put(index++,"hauptPoolingHaendlerName");
		columnMap.put(index++,"fgn");
		columnMap.put(index++,"bestellungNummer");
		columnMap.put(index++,"modellGruppeName");
		columnMap.put(index++,"modellName");
		columnMap.put(index++,"modellBezeichnung");
		columnMap.put(index++,"modellCode");
		columnMap.put(index++,"fscCode");
		columnMap.put(index++,"modellJahr");
		columnMap.put(index++,"ausstattungVariante");
		columnMap.put(index++,"farbeAussen");
		columnMap.put(index++,"farbeInnen");
		columnMap.put(index++,"kraftstoffart");
		columnMap.put(index++,"motorisierung");
		columnMap.put(index++,"getriebe");
		columnMap.put(index++,"ausstattung");
		columnMap.put(index++,"auftragsart");
		columnMap.put(index++,"phaseBestellung");
		columnMap.put(index++,"statusBestellung");
		columnMap.put(index++,"statusDatumVon");
		columnMap.put(index++,"bestellungDatum");
		columnMap.put(index++,"haendlerNummerAlsBestellung");
		columnMap.put(index++,"haendlerNameAlsBestellung");
		columnMap.put(index++,"allokationDatum");
		columnMap.put(index++,"wunschLieferDatum");
		columnMap.put(index++,"bestellungStorniert");
		columnMap.put(index++,"bestellungStornoDatum");
		columnMap.put(index++,"productionDatum");
		columnMap.put(index++,"ankunftImporteurDatum");
		columnMap.put(index++,"ankunftHaendlerDatum");
		columnMap.put(index++,"fakturaDatum");
		columnMap.put(index++,"standtageSeitFaktura");
		columnMap.put(index++,"standtageKlasseSeitFaktura");
		columnMap.put(index++,"haendlerNummerAlsFaktura");
		columnMap.put(index++,"haendlerNameAlsFaktura");
		columnMap.put(index++,"rechnungNummer");
		columnMap.put(index++,"upe");
		columnMap.put(index++,"hep");
		columnMap.put(index++,"fakturaStorniertOderRuecknahme");
		columnMap.put(index++,"fakturaStornoDatum");
		columnMap.put(index++,"kfzRuecknahmeDatum");
		columnMap.put(index++,"kundenvertragDatum");
		columnMap.put(index++,"kundenvertragErfassungDatum");
		columnMap.put(index++,"kundenvertragArt");
		columnMap.put(index++,"zulassungDatum");
		columnMap.put(index++,"zulassungErfassungDatum");
		columnMap.put(index++,"haendlerNummerAlsZulassung");
		columnMap.put(index++,"haendlerNameAlsZulassung");
		columnMap.put(index++,"verkaufstypCode");
		columnMap.put(index++,"verkaufstypName");
		columnMap.put(index++,"kfzKennzeichen");
		columnMap.put(index++,"verkaeuferId");
		columnMap.put(index++,"verkaeuferName");
		columnMap.put(index++,"endkundeName");
		columnMap.put(index++,"grosskundeNummer");
		columnMap.put(index++,"endkundeZulassungDatum");
		columnMap.put(index++,"endkundeZulassungErfassungDatum");
		columnMap.put(index++,"endkundeVerkaufstypCode");
		columnMap.put(index++,"endkundeVerkaufstypName");
		columnMap.put(index++,"alterSeitHaendlerZulassung");
		columnMap.put(index++,"alterKlasseSeitHaendlerZulassung");
		columnMap.put(index++,"standtageSeitHaendlerAnkunft");

		columnMap.put(index++,"plannedRegDateVin");
		columnMap.put(index++,"plannedRegTypeVin");
		columnMap.put(index++,"plannedRegAsapFlagVin");
		columnMap.put(index++,"plannedRegDateOrder");
		columnMap.put(index++,"plannedRegTypeOrder");
		columnMap.put(index++,"plannedRegAsapFlagOrder");
		columnMap.put(index++,"requestedDeliveryDate");
		columnMap.put(index++,"vehicleLocationDescription");
		columnMap.put(index++,"primaryStatus");
		columnMap.put(index++,"primaryStatusDescription");
		columnMap.put(index++,"secondaryStatus");
		columnMap.put(index++,"secondaryStatusDescription");
		columnMap.put(index++,"etaDate");
		columnMap.put(index++,"productionStatus");
		columnMap.put(index++,"extColorCode");
		columnMap.put(index++,"intColorCode");

		return columnMap;
	}
}
