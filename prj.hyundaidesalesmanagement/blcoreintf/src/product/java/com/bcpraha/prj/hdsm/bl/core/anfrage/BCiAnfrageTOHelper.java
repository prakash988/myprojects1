package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugLwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugPramienAntragCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugVfwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiAnfrageTOHelper}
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
 * @author Prakash Gangappa
 * @date 22 -05-2023 12:40
 */
public interface BCiAnfrageTOHelper {
	/**
	 * Fill browse oto b cigd anfrage browse view oto.
	 *
	 * @param aAnfrageBrowseViewOTO the a anfrage browse view oto
	 * @param aBrowseItemList the a browse item list
	 * @param aTotalCount the a total count
	 * @return the  anfragebrowseview oto
	 */
	BCigdAnfrageBrowseViewOTO fillBrowseOTO(
			BCigdAnfrageBrowseViewOTO aAnfrageBrowseViewOTO,
			List<BCiAnfrageBrowseViewItemOTO> aBrowseItemList,
			Long aTotalCount);

	/**
	 * @param aFgn FGN
	 * @param aIdHaendler identifier for Handler
	 * @return AnfrageBezugPramienAntragCheckTO
	 */
	BCiAnfrageBezugPramienAntragCheckTO initializeBezugVorgangCheckTo(
			 String aFgn,
			 Long aIdHaendler);

	/**
	 * @param aJahr  jahr
	 * @param aModellSetName ModellSet Name
	 * @return AnfrageBezugVfwCheck
	 */
	BCiAnfrageBezugVfwCheckTO initializeBezugVfwCheckTo(Integer aJahr, String aModellSetName);

	/**
	 * @param aJahr  jahr
	 * @param aModellSetName ModellSet Name
	 * @return AnfrageBezugLwCheck
	 */
	BCiAnfrageBezugLwCheckTO initializeBezugLwCheckTo(Integer aJahr, String aModellSetName);

}
