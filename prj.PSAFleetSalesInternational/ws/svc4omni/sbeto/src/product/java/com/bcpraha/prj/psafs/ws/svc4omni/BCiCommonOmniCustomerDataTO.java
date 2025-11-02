package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCiCommonOmniCustomerDataTO}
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
public interface BCiCommonOmniCustomerDataTO extends BCiInputDataObject, BCiOutputDataObject {

  /**
   * Gets external c1st customer ident
   *
   * @return external c1st customer ident
   */
  String getExternalC1stCustomerIdent();

  /**
   * Gets customer national ident
   *
   * @return customer national ident
   */
  String getCustomerNationalIdent();

  /**
   * Gets country iso 2 code
   *
   * @return country iso 2 code
   */
  String getCountryIso2Code();

  /**
   * Gets brand
   *
   * @return brand
   */
  BCnStellantisBrand getBrand();

}
