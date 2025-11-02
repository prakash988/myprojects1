package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import com.bcpraha.lib.customer.psa.sso.BCiPsaSsoService;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiPsafsSsoMandant;

/**
 * <p>
 * Title: {@link BCiPsafsSsoService}
 * </p>
 * <p>
 * Description: PSAFS SSO Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2020 15:36
 */
public interface BCiPsafsSsoService extends BCiPsaSsoService<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> {
}
