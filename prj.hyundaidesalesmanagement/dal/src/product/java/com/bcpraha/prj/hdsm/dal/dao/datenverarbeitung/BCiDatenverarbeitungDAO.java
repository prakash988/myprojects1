package com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung;

import com.bcpraha.common.spring.orm.hibernate.BCiAbstractCommonDAO;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungMeldungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungTypEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVDatenstandEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVExtImpImportLogSourceDataStateEO;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungDAO}
 * </p>
 * <p>
 * Description: DAL interface for Datenverarbeitung module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 00:38:27
 */
public interface BCiDatenverarbeitungDAO extends BCiAbstractCommonDAO {

	/**
	 * Loading Datenverarbeitung entity according ID
	 *
	 * @param aIdDatenverarbeitung ID entity
	 * @return Datenverarbeitung entity
	 */
	BCcDatenverarbeitungEO getDatenverarbeitungEO(final Long aIdDatenverarbeitung);

	/**
	 * @param aDatenverarbeitungTypProgramCode program code
	 * @return Datenverarbeitung entity for request program code
	 */
	BCcDatenverarbeitungTypEO getDatenverarbeitungTypEO(BCnDatenverarbeitungTyp aDatenverarbeitungTypProgramCode);

	/**
	 * Insert a new Datenverarbeitung record. Method is called from jobs for import/export/berechnung.
	 *
	 * @param aEO entity that has to be stored
	 * @return ID of the new Datenverarbeitung
	 */
	Long insertDatenverarbeitung(BCcDatenverarbeitungEO aEO);

	/**
	 * Update an existing Datenverarbeitung record in DB.
	 *
	 * @param aEO DatenverarbeitungEO that has to be updated.
	 */
	void updateDatenverarbeitung(BCcDatenverarbeitungEO aEO);

	/**
	 * Insert a new DatenverarbeitungMeldung record. Method is called from jobs for import/export/berechnung.
	 *
	 * @param aEO entity that has to be stored
	 * @return ID of the new DatenverarbeitungMeldung
	 */
	Long insertDatenverarbeitungMeldung(BCcDatenverarbeitungMeldungEO aEO);

	/**
	 * Get last Datenverarbeitung with program code IMPORT_DWH_DATEN
	 *
	 * @return BCcDatenverarbeitungEO
	 */
	BCcDatenverarbeitungEO getLastDatenverarbeitungForImportDwhDatenPrgCode();

	/**
	 * Get last Datenverarbeitung with program code BERECHNUNG_KUNDANAUFTRAGSBANK_FAHRZEUG
	 *
	 * @return BCcDatenverarbeitungEO
	 */
	BCcDatenverarbeitungEO getLastDatenverarbeitungForExportKAbFahrzeugePrgCode();

	/**
	 * @return max date  MAX(IMP_END) from V_EXT_IMP_IMPORT_LOG
	 */
	BCcVExtImpImportLogSourceDataStateEO getVExtImpImportLogSourceDataState();

	/**
	 * @return Information about current Datenstand. (it is shown in the application in the top right corner)
	 */
	BCcVDatenstandEO getCurrentDatenstandEO();

}
