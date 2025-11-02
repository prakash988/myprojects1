package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung VFW-Planer aktuelles ergebnis non transactional facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/12/2019 10:00 AM
 */
public interface BCiBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade extends BCiNoTransactionalFacade {
	BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration);
}
