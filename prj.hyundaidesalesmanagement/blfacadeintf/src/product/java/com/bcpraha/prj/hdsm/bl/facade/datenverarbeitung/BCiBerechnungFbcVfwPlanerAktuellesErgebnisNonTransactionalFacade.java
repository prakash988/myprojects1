package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung FBC-VFW-Planer aktuelles ergebnis non transactional facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 19.10.2021
 */
public interface BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade extends BCiNoTransactionalFacade {
	BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration);
}
