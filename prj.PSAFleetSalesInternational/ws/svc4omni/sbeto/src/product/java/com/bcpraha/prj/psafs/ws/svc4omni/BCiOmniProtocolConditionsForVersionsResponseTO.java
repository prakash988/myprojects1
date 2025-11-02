package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniProtocolConditionsForVersionsResponseTO}
 * </p>
 * <p>
 * Description: Protocol Conditions for Versions Response TO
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
public interface BCiOmniProtocolConditionsForVersionsResponseTO extends BCiOutputDataObject {

  /**
   * Gets request data
   *
   * @return request data
   */
  BCiOmniRequestDataTO getRequestData();

  /**
   * Gets dealer data
   *
   * @return dealer data
   */
  BCiOmniDealerDataTO getDealerData();

  /**
   * Gets customer data
   *
   * @return customer data
   */
  BCiOmniResponseCustomerDataTO getCustomerData();

  /**
   * Gets car model data list
   *
   * @return car model data list
   */
  List<BCiOmniCarLineDataTO> getCarLineDataList();

  /**
   * Gets protocol car model version data list
   *
   * @return protocol car model version data list
   */
  List<BCiOmniProtocolCarModelVersionDataTO> getProtocolCarModelVersionDataList();

  /**
   * Gets protocol data list
   *
   * @return protocol data list
   */
  List<BCiOmniProtocolDataTO> getProtocolDataList();

  /**
   * Gets error list
   *
   * @return error list
   */
  List<BCiOmniErrorTO> getErrorList();

}
