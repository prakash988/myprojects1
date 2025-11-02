package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniResultOptionTO}
 * </p>
 * <p>
 * Description: Customer Data TO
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
public interface BCiOmniResultOptionTO extends BCiInputDataObject {

  /**
   * @return is only car line required
   */
  boolean isOnlyCarLinesRequired();

  /**
   * @return is car model options included
   */
  boolean isCarModelOptionsIncluded();

  /**
   * @return is protocol leasers included
   */
  boolean isProtocolLeasersIncluded();

  /**
   * @return the leaser national ident (filter)
   */
  String getLeaserNationalIdent();

}
