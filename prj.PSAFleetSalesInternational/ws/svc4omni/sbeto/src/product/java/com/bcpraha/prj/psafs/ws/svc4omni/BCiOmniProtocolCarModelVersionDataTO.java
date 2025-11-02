package com.bcpraha.prj.psafs.ws.svc4omni;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;

/**
 * <p>
 * Title: {@link BCiOmniProtocolCarModelVersionDataTO}
 * </p>
 * <p>
 * Description: Protocol Car Model Version Data TO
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
public interface BCiOmniProtocolCarModelVersionDataTO extends BCiOutputDataObject {

  /**
   * Gets car model version code
   *
   * @return car model version code
   */
  String getCarModelVersionCode();

  /**
   * Gets car model code
   *
   * @return car model code
   */
  String getCarModelCode();

  /**
   * Gets car model name
   *
   * @return car model name
   */
  String getCarModelName();

  /**
   * Gets car line name
   *
   * @return car line name
   */
  String getCarLineName();

  /**
   * Gets car line code
   *
   * @return car line code
   */
  String getCarLineCode();

  /**
   * Gets car model version name
   *
   * @return car model version name
   */
  String getCarModelVersionName();

  /**
   * Gets valid since
   *
   * @return valid since
   */
  Date getValidSince();

  /**
   * Gets valid until
   *
   * @return valid until
   */
  Date getValidUntil();

  /**
   * Gets currency iso 3 code
   *
   * @return currency iso 3 code
   */
  String getCurrencyIso3Code();

  /**
   * Gets car model discount type
   *
   * @return car model discount type
   */
  BCnCarModelDiscountType getCarModelDiscountType();

  /**
   * Gets discount
   *
   * @return discount
   */
  BigDecimal getDiscount();

  /**
   * Gets discount amount
   *
   * @return discount amount
   */
  BigDecimal getDiscountAmount();

  /**
   * Gets protocol car model option list
   *
   * @return protocol car model option list
   */
  List<BCiOmniProtocolCarModelOptionDataTO> getProtocolCarModelOptionDataList();

  /**
   * Gets protocol code
   *
   * @return protocol code
   */
  String getProtocolCode();

}
