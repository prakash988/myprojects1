package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import com.bcpraha.lib.customer.vwg.sso.common.BCiOidcSsoAbstractService;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCiAudiSsoService}
 * </p>
 * <p>
 * Description: Audi Sso Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.03.2022 14:43
 */
public interface BCiAudiSsoService extends BCiOidcSsoAbstractService<BCcUserRoleDefinitionEO> {
}
