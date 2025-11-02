package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

import java.util.List;
@PlTO
public interface BCiRFLimitAndZielITO extends BCiInputDataObject {

    /**
     * year of the LimitZiel
     */
    Integer getJahr();
    /**
     * month of the LimitZiel
     */
    BCnMonat getMonat();
    /**
     * @list of limit to be processed
     */
    List<BCiRFLimitItemITO> getLimitList();
    /**
     * @list of ziel/DistriktMVz to be processed
     */
    List<BCiDistrictMVZItemITO> getDistriktMvzList();
}