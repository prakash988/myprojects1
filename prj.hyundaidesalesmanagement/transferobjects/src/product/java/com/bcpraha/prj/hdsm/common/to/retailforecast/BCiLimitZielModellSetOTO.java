package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

@PlTO
public interface BCiLimitZielModellSetOTO extends BCiOutputDataObject {
    /**
     * @return modell set ID
     */
    Long getIdModellSet();

    /**
     * @return name of modellSet
     */
    String getModellSetName();
}
