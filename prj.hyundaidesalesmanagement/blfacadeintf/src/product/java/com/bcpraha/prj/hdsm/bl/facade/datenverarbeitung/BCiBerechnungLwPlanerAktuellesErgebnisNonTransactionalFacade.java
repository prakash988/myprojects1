package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung LW-Planer aktuelles ergebnis non transactional facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.04 08:25:04
 */
public interface BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade extends BCiNoTransactionalFacade {

	BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration);
}
