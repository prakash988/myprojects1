package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniProtocolConditionsForVersionsRequestTO}
 * </p>
 * <p>
 * Description: Protocol Conditions for Versions Request TO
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
public interface BCiOmniProtocolConditionsForVersionsRequestTO extends BCiInputDataObject {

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
  BCiOmniRequestCustomerDataTO getCustomerData();

  /**
   * Gets car model selector
   *
   * @return car model selector
   */
  BCiOmniCarModelSelectorTO getCarModelSelector();

  /**
   * Gets result option
   *
   * @return result option
   */
  BCiOmniResultOptionTO getResultOption();

  /**
   * @return the language code (optional)
   */
  String getLanguageCode();

}
