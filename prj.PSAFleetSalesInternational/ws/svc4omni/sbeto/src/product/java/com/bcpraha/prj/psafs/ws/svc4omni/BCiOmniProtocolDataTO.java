package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniProtocolDataTO}
 * </p>
 * <p>
 * Description: Protocol Data TO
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
public interface BCiOmniProtocolDataTO extends BCiOutputDataObject {

    /**
     * Gets protocol code
     *
     * @return protocol code
     */
    String getProtocolCode();

    /**
     * Gets customer national ident
     *
     * @return customer national ident
     */
    String getCustomerNationalIdent();

    /**
     * Gets protocol type name
     *
     * @return protocol type name
     */
    String getProtocolTypeName();

    /**
     * @return the protocol tco
     */
    String getTco();

    /**
     * @return the protocol ccb
     */
    String getCcb();

    /**
     * Gets promo code list
     *
     * @return promo code list
     */
    List<BCiOmniPromoCodeDataTO> getPromoCodeDataList();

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
     * Gets protocol leaser list
     *
     * @return protocol leaser list
     */
    List<BCiOmniProtocolLeaserDataTO> getProtocolLeaserDataList();

}
