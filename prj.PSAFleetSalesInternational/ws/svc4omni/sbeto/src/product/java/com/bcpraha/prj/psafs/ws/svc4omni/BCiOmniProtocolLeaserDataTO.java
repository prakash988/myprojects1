package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniProtocolLeaserDataTO}
 * </p>
 * <p>
 * Description: Protocol Leaser Data TO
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
public interface BCiOmniProtocolLeaserDataTO extends BCiOutputDataObject {

    /**
     * Gets customer code
     *
     * @return customer code
     */
    String getCustomerCode();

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
     * Gets customer name
     *
     * @return customer name
     */
    String getCustomerLegalName();

    /**
     * Gets customer national ident
     *
     * @return customer national ident
     */
    String getCustomerNationalIdent();

    /**
     * Gets vat ident
     *
     * @return vat ident
     */
    String getCustomerVatIdent();

    /**
     * @return the leaser TCO
     */
    String getTco();

    /**
     * @return the leaser CCB
     */
    String getCcb();

    /**
     * Gets lead time type code
     *
     * @return lead time type code
     */
    String getLeadTimeTypeCode();

    /**
     * Gets lead time type localizations
     *
     * @return lead time type localizations
     */
    List<BCiOmniLeadTimeTypeLocalizationTO> getLeadTimeTypeLocalizationList();

    /**
     * Gets lead time code
     *
     * @return lead time code
     */
    String getLeadTimeCode();

    /**
     * Gets lead time
     *
     * @return lead time
     */
    Integer getLeadTimeInDays();

}
