package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.HashSet;
import java.util.List;

import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerVertragEO;

/**
 * <p>
 * Title: {@link BCiHaendlerVertragDAO}
 * </p>
 * <p>
 * Description: DAO for access to Haendler vertrag table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-17 15:31
 */
public interface BCiHaendlerVertragDAO extends BCiCommonDAO {

	/**
	 * Retrieves HaendlerVertrag whose ID == aHaendlerVertragId
	 * @param aHaendlerVertragId Haendler vertrag ID to look for
	 * @return {@link BCcHaendlerVertragEO} satisfying the above
	 */
	BCcHaendlerVertragEO getHaendlerVertragById(Long aHaendlerVertragId);

	/**
	 * Retrieves Haendler vertrag by Haendler ID and vertrag art ID
	 * @param aHaendlerId Haendler ID to look for
	 * @param aVertragArtId vertrag art ID to look for
	 * @return {@link BCcHaendlerVertragEO} if found
	 */
	BCcHaendlerVertragEO getHaendlerVertragByHaendlerIdAndVertragArtId(Long aHaendlerId, Long aVertragArtId);

	/**
	 * Retrieves all vertrag by SAP nummer of associated haendler
	 * @param aHaendlerId haendler's ID to look for
	 * @return list containing see above
	 */
	List<BCcHaendlerVertragEO> getAllHaendlerVertragByHaendlerId(Long aHaendlerId);

	/**
	 * Inserts a HaendlerVertragEO into the database
	 * @param aHaendlerVertragEO Haendler vertrag EO to insert
	 * @return Haendler vertrag EO with generated ID
	 */
	BCcHaendlerVertragEO insertHaendlerVertrag(BCcHaendlerVertragEO aHaendlerVertragEO);

	/**
	 * Updates a Haendler vertrag
	 * @param aHaendlerVertragEO updated Haendler vertrag
	 */
	void updateHaendlerVertrag(BCcHaendlerVertragEO aHaendlerVertragEO);

	/**
	 * Retrieves Haendler vertrag to import
	 * @param aSapNummer SAP nummer of Haendler
	 * @param aVertragArtId vertrag art id to look for
	 * @return {@link BCcVExtImpHaendlerVertragEO} if found
	 */
	BCcVExtImpHaendlerVertragEO getHaendlerVertragToImport(String aSapNummer, Long aVertragArtId);

	/**
	 * Retrieves all haendler vertrage to import as TOs
 	 * @return HashSet of the above
	 */
	HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertragToImport();

	/**
	 * Retrieves list of pairs of Haendler SAP nummers and vertrag art IDs
	 * @return See above
	 */
	HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertrag();

	/**
	 * Overload deleting Haendler vertrag looked up by SAP nummer and vertrag art id
	 * @param aHaendlerId id of Haendler associated
	 * @param aVertragArtId vertrag art id associated
	 */
	void deleteHaendlerVertrag(Long aHaendlerId, Long aVertragArtId);
}
