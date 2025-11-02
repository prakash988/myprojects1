package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.*;
import com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung.BCiDatenverarbeitungDAO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank.BCiKundenauftragsbankDAO;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankCore}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 27.10.2022 8:43
 */
@Service
public class BCcKundenauftragsbankCore implements BCiKundenauftragsbankCore {

	@Autowired
	private BCiKundenauftragsbankDAO kundenauftragsbankDAO;

	@Autowired
	protected BCiDatenverarbeitungDAO datenverarbeitungDAO;



	@Override
	public BCiKundenauftragsbankBasicInfoOTO getBasicInfo(Boolean aViewLastColumns) {

		BCigdKundenauftragsbankBasicInfoOTO oto = new BCcgdKundenauftragsbankBasicInfoOTO();

		var filterMinDate = kundenauftragsbankDAO.getKundenauftragsbankMinDate();
		if (filterMinDate==null) {
			filterMinDate = new Date();
		}

		oto.setMinDate(filterMinDate);
		oto.setMaxDate(new Date());
		oto.setViewLastColumnsPermissionLevel(aViewLastColumns ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN);

		return oto;
	}


	@Override
	public BCiKundenauftragsbankOTO getData(Date aDate, Long aIdHaendler, Long aIdRegion, Long aIdDistrikt, boolean aIsHaendlernetzGesamt, boolean isExport)
	{
		BCigdKundenauftragsbankOTO oto = new BCcgdKundenauftragsbankOTO();
		oto.setLast3MonthsNames(BCsHMDDateUtils.getFuture3Months(aDate));

		var data =  kundenauftragsbankDAO.getKundenauftragsbankData(aDate, aIdHaendler, aIdRegion, aIdDistrikt, aIsHaendlernetzGesamt, isExport);
		oto.setData(data);

		return oto;
	}


	@Override
	public BCiKundenauftragsbankOTO getDataForExport(Date aDate, BCiSessionBenutzer aSessionBenutzer) {
		return getData(aDate, aSessionBenutzer.getCurrentIdHaendler(), null, null, false,true);
	}

	@Override
	public List<BCiKundenauftragsbankFahrzeugeItemOTO> getDataForFahrzeugeExport(){
			return kundenauftragsbankDAO.getKundenauftragsbankFahrzeugeData();
	}

	@Override
	public Date getLastDatenverarbeitungForExportKABFahrzeugePrgCode() {
		BCcDatenverarbeitungEO lastDatenverarbeitung = datenverarbeitungDAO.getLastDatenverarbeitungForExportKAbFahrzeugePrgCode();
		return lastDatenverarbeitung!=null? lastDatenverarbeitung.getDatumEnde():null;
	}
}
