package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCsProcessUtils;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCcDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCsDatenverarbeitungFacadeHelper;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankFahrzeugeFacade}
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
 * @date 14.12.2022 13:58
 */
@Service
public class BCcKundenauftragsbankFahrzeugeFacade extends BCcDatenverarbeitungFacade implements BCiKundenauftragsbankFahrzeugeFacade{

    @Autowired
    private BCiKundenauftragsbankFacade kundenauftragsbankFacade;


    @Override
    @Transactional
    public BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitungKABFahrzeugeExport(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask) {

        BCigdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();
        BCsDatenverarbeitungFacadeHelper.reinitDatenverarbeitungProgressInfoOto(progressInfo);

        aProcessTask.setData(progressInfo);
        aProcessTask.setPhase("KAB Fahrzeuge Export");
        aProcessTask.setProgress(0);

        progressInfo.setCountOfAllManagedRecords(0);

        progressInfo.setIdDatenverarbeitung(this.createAndSaveDatenverarbeitung(BCnDatenverarbeitungTyp.EXPORT_KUNDANAUFTRAGSBANK_FAHRZEUG));

        var count = kundenauftragsbankFacade.createKundenauftragsbankFahrzeugeExportAsync();

        progressInfo.setCountOfAllManagedRecords(count);


        this.finishDatenverarbeitung(aProcessTask.getData());

        aProcessTask.setProgress(BCsProcessUtils.PROCESS_COMPLETE_CONST);

        return progressInfo;
    }
}
