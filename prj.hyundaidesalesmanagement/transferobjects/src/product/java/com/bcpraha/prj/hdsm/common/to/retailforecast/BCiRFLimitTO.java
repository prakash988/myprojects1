package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

@PlTO
public interface BCiRFLimitTO extends BCiOutputDataObject {
    Long getIdRFLimit();

    Long getIdRegion();

    Long getIdDistrikt();

    Long getIdVertriebKanalModelSet();

    //String getTyp();

    Integer getWert();
}
