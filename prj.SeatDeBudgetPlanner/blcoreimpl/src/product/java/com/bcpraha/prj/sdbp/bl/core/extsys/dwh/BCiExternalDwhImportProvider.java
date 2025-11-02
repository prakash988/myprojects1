package com.bcpraha.prj.sdbp.bl.core.extsys.dwh;

import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCiExternalCommonPageableImportProvider;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEO;

/**
 * <p>
 * Title: {@link BCiExternalDwhImportProvider}
 * </p>
 * <p>
 * Description: External DWH import provider.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/24/2021 12:01 PM
 */
public interface BCiExternalDwhImportProvider
		extends BCiExternalCommonPageableImportProvider<BCcExternalDwhCarEO, BCiExternalDwhDataIdentifier> {
}
