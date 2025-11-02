package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stCommonResponseTO}
 * </p>
 * <p>
 * Description: C1ST Common Response TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stCommonResponseTO extends BCiOutputDataObject {

  /**
   * Gets error list
   *
   * @return error list
   */
  List<BCiC1stErrorTO> getErrorList();

}
