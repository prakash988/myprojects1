package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

import java.util.List;

@PlTO
public interface BCiRFLimitAndZielOTO extends BCiOutputDataObject {
    //BCiLimitZielItemOTO getLimitZielItems();
    /**
     * @return list of model set, for dynamic columns in ubersicht or erfassung mask
     */

    List<BCiLimitZielModellSetOTO> getModellSetList();

    /**
     * @return data for limitZiel
     */

    List<BCiLimitZielItemOTO> getData();

    /**
     * Resolves permission level for modify limit - VIEW_RF_LIMIT_ZIEL
     *
     * @return permission level for view
     */
    BCnPermissionLevel getLimitViewPermission();

    /**
     * Resolves permission level for modify limit - MODIFY_RF_LIMIT_ZIEL
     *
     * @return permission level for modify
     */
    BCnPermissionLevel getLimitModifyPermission();
}
