package com.bcpraha.prj.psafs.bl.common.to.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

import java.util.Map;

/**
 * <p>
 * Title: {@link BCiSecurityActionItemOTO}
 * </p>
 * <p>
 * Description: Security action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18.04.2023 08:44
 */
@BlTO
@PlTO(idProperty = "securityActionId")
public interface BCiSecurityActionItemOTO extends BCiOutputDataObject {

    /**
     * Gets SecurityActionId.
     *
     * @return theSecurityActionId
     */
    BCcDataId getSecurityActionId();

    /**
     * Gets SecurityActionName.
     *
     * @return the SecurityActionName
     */
    String getSecurityActionName();

    /**
     * Gets UserRoleValueMap.
     *
     * @return the UserRoleValueMap
     */
    Map<String, Boolean> getUserRoleValueMap();

}


