package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniCarModelSelectorTO}
 * </p>
 * <p>
 * Description: Car Model Selector TO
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
public interface BCiOmniCarModelSelectorTO extends BCiInputDataObject {

  /**
   * Gets car model version code
   *
   * @return car model version code
   */
  String getCarModelVersionCode();

  /**
   * Gets car line code
   *
   * @return car line code
   */
  String getCarLineCode();

}
