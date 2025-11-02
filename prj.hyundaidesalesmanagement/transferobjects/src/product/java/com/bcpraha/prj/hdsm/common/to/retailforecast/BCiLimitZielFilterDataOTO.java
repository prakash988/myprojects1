package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

import java.util.List;


public interface BCiLimitZielFilterDataOTO extends BCiOutputDataObject {
    Integer getDefaultYear();
    BCnMonat getDefaultMonat();
    List<BCiLimitZielYearOTO> getYearList();
}
