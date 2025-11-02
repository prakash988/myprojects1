package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiDataObject;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;
@PlTO
public interface BCiLimitZielWertITO extends BCiDataObject, BCiModificableItemTO, BCiInputDataObject {
    /**
     * RfLimit id
     */
    Long getIdRFLimit();

    /**
     * RfDistriktMvz id
     */

    Long getIdRFDistriktMvz();

    /**
     * Region id
     */
    Long getIdRegion();

    /**
     * Distrikt id
     */
    Long getIdDistrikt();

    /**
     * VertriebKanalModelSet id
     * if this is empty its always ZIEL
     */

    Long getIdVertriebKanalModelSet();

    /**
     * wert value or Mvz
     * if it is Ziel then it is Mvz else wert
     */

    Integer getWertOrMvz();
}
