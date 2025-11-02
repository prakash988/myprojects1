package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.job;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungKundenauftragsbankNonTransactionalFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * Title: {@link BCcKundenauftragbankJob}
 * </p>
 * <p>
 * Description: Kundenauftragbank Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 12.12.2022 09:41
 */
@Service
public class BCcKundenauftragbankJob extends BCcCommonSessionScheduledJob {

    @Autowired
    private BCiBerechnungKundenauftragsbankNonTransactionalFacade kundenauftragsbankNonTransactionalFacade;

    @Override
    protected void executeJob() {
        // Prepare import parameters
        BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();
        kundenauftragsbankNonTransactionalFacade.runDatenverarbeitung(configuration);

    }

    @Override
    protected String getJobName() {
        return "Kunden auftrag bank job";
    }
}
