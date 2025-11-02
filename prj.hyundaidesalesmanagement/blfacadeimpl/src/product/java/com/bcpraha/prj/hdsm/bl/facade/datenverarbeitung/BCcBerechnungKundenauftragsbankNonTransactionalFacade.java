package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * Title: {@link BCcBerechnungKundenauftragsbankNonTransactionalFacade}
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
 * @date 14.12.2022 13:47
 */
@Service
public class BCcBerechnungKundenauftragsbankNonTransactionalFacade extends BCcNoTransactionalFacade implements BCiBerechnungKundenauftragsbankNonTransactionalFacade{

    @Autowired
    private BCiKundenauftragsbankFahrzeugeFacade kundenauftragsbankFahrzeugeFacade;

    @Override
    protected BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {
        return kundenauftragsbankFahrzeugeFacade.doDatenverarbeitungKABFahrzeugeExport(aProcessTask);
    }


    @Override
    protected void checkPermissionToStartDatenverarbeitung() {

    }

    @Override
    protected String getAsyncProcessName() {
        return "Kundenauftragsbank Fahrzeuge";
    }
}
