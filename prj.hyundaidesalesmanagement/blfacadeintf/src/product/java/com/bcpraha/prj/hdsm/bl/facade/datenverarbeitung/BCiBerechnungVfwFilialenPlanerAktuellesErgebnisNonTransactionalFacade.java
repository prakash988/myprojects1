package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.03.2022 12:12
 */
public interface BCiBerechnungVfwFilialenPlanerAktuellesErgebnisNonTransactionalFacade extends BCiNoTransactionalFacade {
	BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration);
}
