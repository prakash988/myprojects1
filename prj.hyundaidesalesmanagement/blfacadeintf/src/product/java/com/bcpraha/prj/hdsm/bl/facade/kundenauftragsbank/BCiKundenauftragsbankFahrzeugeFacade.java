package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeFacade}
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
 * @author hp
 * @date 14.12.2022 13:55
 */
public interface BCiKundenauftragsbankFahrzeugeFacade extends BCiDatenverarbeitungFacade{
    /**
     * @return
     */
    BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitungKABFahrzeugeExport(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask);
}
