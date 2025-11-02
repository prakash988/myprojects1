package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiAbstractPlanerEvaluationDeltaTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 25.04.2020 15:39
 */
/* LPTASK ladislav.nagy 25.04.2020 16:04  Do not inherit from BCiOutputDataObject but from BCiDataObject. But then generating of BCigd does not work. WHy?
*   See e.g. BCigdDataDokumentItemTO where it works. */
public interface BCiAbstractPlanerEvaluationDeltaTO extends BCiOutputDataObject {

	// Date getDatumVon(); - no it is in a HashMap

	int getGueltigAnzahl();

	int getKarenzzeitAnzahl();

	int getAusnahmegenehmigungAnzahl();

}
