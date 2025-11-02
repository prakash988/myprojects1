package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.HashSet;
import java.util.List;

import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcVExtImpModellMatrixEO;

/**
 * <p>
 * Title: {@link BCiSourceDataImporterTransactionalService}
 * </p>
 * <p>
 * Description:  Source Data Import manages the transactions by himself. It does not start
 * any big transaction, but a set of small transactions. This interface provides all these small transactional methods.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber, Richard Lipka
 * @date 10.04 00:37:45
 */
public interface BCiSourceDataImporterTransactionalService extends  BCiDatenverarbeitungFacade {

	/**
	 * @param aMaxResults {@code null} means no limit
	 * @return list of Bestellung Nummer for import. Source data are in V_EXT_IMP_BESTELLUNG.
	 */
	List<String> getBestellungNummerListToImport(Integer aMaxResults);

	/**
	 * Import bestellung to tables
	 *
	 * @param  aProgressInfo Datenverarbeitung progress
	 * @param aBestellungNummer a bestellung nummer
	 */
	void importBestellung(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, String aBestellungNummer);

	/**
	 * @return list of Haendler Nummer for import. Source data are in V_EXT_IMP_HAENDLER.
	 */
	List<Integer> getHaendlerNummerListToImport();

	/**
	 * Import haendler from
	 *
	 * @param  aProgressInfo Datenverarbeitung progress
	 * @param aHaendlerNummer a haendler nummer
	 * @param aJahr jahr
 */
	void importHaendler(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, String aHaendlerNummer, int aJahr);

	/**
	 * Gets list of haendlers
	 *
	 * @return list
	 */
	List<String> getHaendlerList();

	/**
	 * Gets list of haendler mvz EO for haendler
	 *
	 * @return list of Haendler mvz key for import. Source data are in V_EXT_IMP_HAENDLER_MVZ.
	 */
	List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport();

	/**
	 * Import haendler MVZ data
	 *
	 * @param aProgressInfo	Datenverarbeitung progress OTO
	 * @param aHaendlerNummer MVZ composite key
	 * @param aBCcVExtImpHaendlerMvzEOS list of mvz to import for current haendler
	 */
	void importHaendlerMvz(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, String aHaendlerNummer, List<BCcVExtImpHaendlerMvzEO> aBCcVExtImpHaendlerMvzEOS);

	/**
	 * Gets jahre list
	 *
	 * @return jahre list
	 */
	List<Integer> getHaendlerMvzJahreToImport();

	/**
	 * Import whole modell matrix
	 *
	 * @param aModellMatrixImpEO modell matrix imp EO
	 */
	void importModellMatrix(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, BCcVExtImpModellMatrixEO aModellMatrixImpEO);

	/**
	 * Gets modell matrix list to import
	 *
	 * @return modell matrix list
	 */
	List<BCcVExtImpModellMatrixEO> getModellMatrixToImport();

	/**
	 * Retrieves haendler vertrag TO objects which need to be imported
	 * @return HashSet of TO objects representing haendler vertrage to import
	 */
	HashSet<BCiHaendlerVertragToImportTO> getHaendlerVertragToImport();

	/**
	 * Retrieves a haendler vertrag TO objects already present in the databasr
	 * @return HashSet of TO objects representing haendler vertrage present in the DB
	 */
	HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertrag();

	/**
	 * Import Handler list of Vertrags. Method will insert, update or delete entries in DB according to input list.
	 *
	 * @param aProgressInfo progress OTO
	 * @param aChangeList list of changes to execute, for vertrag of one haendler (intended)
	 */
	void importHaendlerVertragList(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> aChangeList);

	/**
	 * Imports a haendler vertrag
	 * @param aProgressInfo progress OTO
	 * @param aHaendlerVertragToImportTO haendler vertrag to import
	 */
	void importOrUpdateHaendlerVertrag(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, BCiHaendlerVertragToImportTO aHaendlerVertragToImportTO);

	/**
	 * Deletes a haendler vertrag
	 * @param aProgressInfo progress info OTO
	 * @param aHaendlerVertragToImportTO haendler vertrag to delete
	 */
	void deleteHaendlerVertrag(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, BCiHaendlerVertragToImportTO aHaendlerVertragToImportTO);

}
