package com.bcpraha.prj.hdsm.common.to.datenverarbeitung;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungMeldungOTO}
 * </p>
 * <p>
 * Description: Datenverarbeitung Meldung TO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Stefan Felber
 * @date 11.04.2019 8:49:50
 */
@BlTO
public interface BCiDatenverarbeitungMeldungOTO extends BCiOutputDataObject {

	/**
	 * @return type of the message (Error / Ignored / Warning / Info)
	 */
	BCnDatenverarbeitungMeldungTyp getTyp();

	/**
	 * @return a error/warning text
	 */
	String getMeldung();

}
