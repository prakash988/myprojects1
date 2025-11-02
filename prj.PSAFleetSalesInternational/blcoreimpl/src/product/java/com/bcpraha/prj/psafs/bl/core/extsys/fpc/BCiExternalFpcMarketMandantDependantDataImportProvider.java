package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSimpleDataImportProvider;

/**
 * <p>
 * Title: {@link BCiExternalFpcMarketMandantDependantDataImportProvider}
 * </p>
 * <p>
 * Description: External FPC common market mandant dependant data import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 11:28
 */
public interface BCiExternalFpcMarketMandantDependantDataImportProvider<T extends BCiExternalMarketMandantDependantData>
		extends BCiExternalFpcCommonImportProvider<T>,
		BCiExternalSimpleDataImportProvider<T, BCiExternalFpcImportResultContext, BCiExternalFpcImportResult> {
}
