package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniErrorTO}
 * </p>
 * <p>
 * Description: Error TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.12.2022 11:51
 */
public interface BCiOmniErrorTO extends BCiOutputDataObject {

    /**
     * Gets error code
     *
     * @return error code
     */
    String getErrorCode();

    /**
     * Gets error description
     *
     * @return error description
     */
    String getErrorDescription();

}
