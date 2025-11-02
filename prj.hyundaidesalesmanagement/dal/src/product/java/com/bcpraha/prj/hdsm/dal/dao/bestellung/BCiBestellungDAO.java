package com.bcpraha.prj.hdsm.dal.dao.bestellung;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcVExtImpBestellungEO;

/**
 * <p>
 * Title: {@link BCiBestellungDAO}
 * </p>
 * <p>
 * Description: Bestellung Data Access Object interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 00:51:32
 */
public interface BCiBestellungDAO extends BCiCommonDAO {

	/**
	 * Gets bestellung by bestellung nummer
	 *
	 * @param aBestellungNummer a bestellung nummer
	 * @return BCcBestellungEO if exist, otherwise <b>null</b>
	 */
	BCcBestellungEO getBestellung(String aBestellungNummer);

	/**
	 * Insert bestellung
	 *
	 * @param aBestellungEO bestellung EO to be inserted
	 * @return BCcBestellungEO with generated ID
	 */
	BCcBestellungEO insertBestellung(BCcBestellungEO aBestellungEO);

	/**
	 * Gets bestellung by bestellung nummer
	 *
	 * @param aBestellungEO bestellung EO to be inserted
	 */
	void updateBestellung(BCcBestellungEO aBestellungEO);

	/**
	 * @param aMaxResults {@code null} means no limit
	 * @return Bestellung Nummer list to be imported from V_EXT_IMP_BESTELLUNG
	 */
	List<String> getBestellungNummerListToImport(Integer aMaxResults);

	/**
	 * Gets bestellung EO to be imported
	 *
	 * @param aBestellungNummer bestellung nummer
	 * @return EO to be imported
	 */
	BCcVExtImpBestellungEO getBestellungToImport(String aBestellungNummer);

	/**
	 * @param aBestellungEO bestellung for delete
	 */
	void deleteBestellung(BCcBestellungEO aBestellungEO);

}
