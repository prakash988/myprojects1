package com.bcpraha.prj.hdsm.common.to.admin;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDistriktITO}
 * </p>
 * <p>
 * Description:  User district ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/24/2019 9:31 AM
 */
@PlTO(idProperty = "idDistrikt")
public interface BCiDistriktITO extends BCiDistriktTO, BCiInputDataObject {

}
