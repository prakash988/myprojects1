package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniDealerDataTO}
 * </p>
 * <p>
 * Description: Dealer Data TO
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
public interface BCiOmniDealerDataTO extends BCiInputDataObject, BCiOutputDataObject {

    /**
     * Gets external dealer code
     *
     * @return external dealer code
     */
    String getExternalDealerCode();

    /**
     * Gets web dac oic
     *
     * @return web dac oic
     */
    String getWebDacOic();

}
