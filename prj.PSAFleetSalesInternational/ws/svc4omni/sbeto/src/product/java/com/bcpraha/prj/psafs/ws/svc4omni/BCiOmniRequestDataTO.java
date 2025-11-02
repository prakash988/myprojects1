package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniRequestDataTO}
 * </p>
 * <p>
 * Description: Process Data TO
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
public interface BCiOmniRequestDataTO extends BCiInputDataObject, BCiOutputDataObject {

  /**
   * Gets request date
   *
   * @return request date
   */
  Date getRequestDate();


}
