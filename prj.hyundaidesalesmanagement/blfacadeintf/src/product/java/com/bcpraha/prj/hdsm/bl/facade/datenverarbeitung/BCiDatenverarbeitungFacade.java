package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungFacade}
 * </p>
 * <p>
 * Description: Interface of all Datenverarbeitung facades.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 11:35:36
 */
public interface BCiDatenverarbeitungFacade {

	/**
	 * @param aDatenverarbeitungTyp Datenverarbeitung typ
	 * @return ID of saved Datenverarbeitung
	 */
	Long createAndSaveDatenverarbeitung(final BCnDatenverarbeitungTyp aDatenverarbeitungTyp);

	/**
	 * Update data in Datenverarbeitung (identifier of Datenverarbeitung is kept in progress info)
	 *
	 * @param aProgressInfo progress info
	 */
	void updateDatenverarbeitung(final BCiDatenverarbeitungProgressInfoOTO aProgressInfo);

	/**
	 * It creates a new {@link com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungMeldungOTO} object and adds it to the list past as a parameter.
	 *
	 * @param aProgressInfo progress info
	 * @param aMeldungTyp type of the message
	 * @param aMeldung text of the message
	 */
	void addDatenverarbeitungMeldungAndActualizeCounters(
			final BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			final BCnDatenverarbeitungMeldungTyp aMeldungTyp,
			final String aMeldung);

	/**
	 * Finish Datenverarbeitung. Implementation should in this state clean up helping resources.
	 *
	 * @param aProgressInfo progress info
	 */
	void finishDatenverarbeitung(final BCigdDatenverarbeitungProgressInfoOTO aProgressInfo);

}
