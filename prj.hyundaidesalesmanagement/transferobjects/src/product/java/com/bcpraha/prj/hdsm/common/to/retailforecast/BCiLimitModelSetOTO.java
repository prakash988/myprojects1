package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

@PlTO(idProperty = "idModellSet")
public interface BCiLimitModelSetOTO extends BCiOutputDataObject {

    /**
     * @return modell set ID
     */
    Long getIdModellSet();

    /**
     * @return forecast value
     */
    Integer getWert();

    /**
     * @return mark if modell set is defined for vetriebkanal
     */
    Boolean getIsAvailableForVetriebKanal();

}
