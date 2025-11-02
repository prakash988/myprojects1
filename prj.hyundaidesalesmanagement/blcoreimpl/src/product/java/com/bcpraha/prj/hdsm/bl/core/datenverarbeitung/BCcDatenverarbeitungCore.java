package com.bcpraha.prj.hdsm.bl.core.datenverarbeitung;

//import sun.management.ThreadInfoCompositeData;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung.BCiDatenverarbeitungDAO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVExtImpImportLogSourceDataStateEO;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungCore}
 * </p>
 * <p>
 * Description: BCcDatenverarbeitungCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 1/14/2021 10:25 AM
 */
@Service
public class BCcDatenverarbeitungCore implements BCiDatenverarbeitungCore {
	@Autowired
	private BCiDatenverarbeitungDAO datenverarbeitungDAO;


	@Override
	public Date getLastBeginSMPDataImportDate() {

		BCcDatenverarbeitungEO datenverarbeitungEO =  datenverarbeitungDAO.getLastDatenverarbeitungForImportDwhDatenPrgCode();

		return datenverarbeitungEO != null ? datenverarbeitungEO.getDatumStart() : null;
	}

	public Boolean existNewerSourceDataForSMPDataImport() {
		Date lastStartDate = getLastBeginSMPDataImportDate();
		BCcVExtImpImportLogSourceDataStateEO impLogEO = datenverarbeitungDAO.getVExtImpImportLogSourceDataState();

		if (lastStartDate == null) {
			return true;
		}

		if (impLogEO == null || impLogEO.getMaxImpEnd() == null) {
			return false;
		}

    return impLogEO.getMaxImpEnd().after(lastStartDate);
	}

}
