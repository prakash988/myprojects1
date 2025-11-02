package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniPromoCodeDataTO}
 * </p>
 * <p>
 * Description: Promo Code Data TO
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
public interface BCiOmniPromoCodeDataTO extends BCiOutputDataObject {

    /**
     * Gets promo code
     *
     * @return promo code
     */
    String getPromoCode();

    /**
     * @return the sub sub channel list
     */
    List<BCiOmniSubSubChannelTO> getSubSubChannelList();

}
