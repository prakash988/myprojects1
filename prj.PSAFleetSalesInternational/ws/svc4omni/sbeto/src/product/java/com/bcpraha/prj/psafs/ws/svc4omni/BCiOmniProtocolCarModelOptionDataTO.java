package com.bcpraha.prj.psafs.ws.svc4omni;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniProtocolCarModelOptionDataTO}
 * </p>
 * <p>
 * Description: Protocol Car Model Option Data TO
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
public interface BCiOmniProtocolCarModelOptionDataTO extends BCiOutputDataObject {

    /**
     * Gets option code
     *
     * @return option code
     */
    String getOptionCode(); /* HPTASK vojtech.foret 16.01.2023 14:43 we dont have option ID */

    /**
     * Gets car model option code
     *
     * @return car model option code
     */
    String getCarModelOptionCode();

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

}
