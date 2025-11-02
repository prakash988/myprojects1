package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;

/**
 * <p>
 * Title: {@link BCiAnfrageHistorieItemOTO}
 * </p>
 * <p>
 * Description: KulanzHistorieItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 16-06-2023 11:03
 */
@PlTO
@BlTO
 public interface BCiAnfrageHistorieItemOTO extends BCiOutputDataObject {

	/**
	 * @return the idAnfrage
	 */
	 Long getIdAnfrage();

	/**
	 * @return the typBezeichnung
	 */
	 String getTypBezeichnung();

	/**
	 * @return the anlassBezeichnung
	 */
	 String getAnlassBezeichnung() ;
	/**
	 * @return the status
	 */
	 BCnAnfrageStatus getStatus();
	/**
	 * @return the zustandigBenutzerGrpName
	 */
	 String getZustandigBenutzerGrpName();

	/**
	 * @return the vkfBearbeiter
	 */
	 String getVkfBearbeiter();

	/**
	 * @return the offeneFreigabe
	 */
	 String getOffeneFreigabe();

	/**
	 * @return the userName
	 */
	 String getUserName();

	/**
	 * @return the createDate
	 */
	 Date getCreateDate();

	/**
	 * @return the loesung
	 */
	 String getLoesung();
}
