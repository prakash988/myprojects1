package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiKulanzquoteReportOTO;

/**
 * <p>
 * Title: {@link BCcKulanzquoteService}
 * </p>
 * <p>
 * Description: BCcKulanzquoteService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 23-06-2023 11:06
 */
@Service
public class BCcKulanzquoteService extends BCcKulanzquoteReportService  implements BCiCommonReportService<BCiKulanzquoteReportOTO> {
	protected static final String REPORT_NAME = "Kulanzquote_";
	protected static final String REPORT_EXTENSION = "xlsx";

	protected static final int REPORT_START_DATA_ROW_INDEX = 3;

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
	public Map<Integer, String> getReportColumnMap() {
		Map<Integer,String> columnMap = new HashMap<>();
		int index = 0;
		columnMap.put(index++,"active");
		columnMap.put(index++,"neuwagenHaendler");
		columnMap.put(index++,"region");
		columnMap.put(index++,"distrikt");
		columnMap.put(index++,"distriktLeiter");
		columnMap.put(index++,"haendlerArt");
		columnMap.put(index++,"haendlerNummer");
		columnMap.put(index++,"haendlerName");
		columnMap.put(index++,"haendlerOrt");
		columnMap.put(index++,"hauptHaendlerNummer");
		columnMap.put(index++,"hauptHaendlerName");
		columnMap.put(index++,"hauptPoolingHaendlerNummer");
		columnMap.put(index++,"hauptPoolingHaendlerName");
		columnMap.put(index++,"jvz");
		columnMap.put(index++,"jvzVorjahr");
		columnMap.put(index++,"anzahlKulanz");
		columnMap.put(index++,"quote");
		return columnMap;
	}
}
