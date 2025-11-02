package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniCarLineDataTO}
 * </p>
 * <p>
 * Description: Car Line Data TO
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
public interface BCiOmniCarLineDataTO extends BCiOutputDataObject {

  /**
   * Gets car line code
   *
   * @return car line code
   */
  String getCarLineCode();

  /**
   * Gets car line name
   *
   * @return car line name
   */
  String getCarLineName();

}
