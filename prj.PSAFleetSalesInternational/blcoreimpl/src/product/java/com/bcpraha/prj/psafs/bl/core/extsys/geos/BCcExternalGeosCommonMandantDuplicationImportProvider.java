package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiCommonGeosData;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelData;

/**
 * <p>
 * Title: {@link BCcExternalGeosCommonMandantDuplicationImportProvider}
 * </p>
 * <p>
 * Description: External GEOS common mandant duplication import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.11.2020 11:44
 */
public abstract class BCcExternalGeosCommonMandantDuplicationImportProvider<T extends BCiCommonGeosData, S extends BCiExternalCarModelData>
		extends BCcExternalGeosCommonImportProvider<T, S>
		implements BCiExternalGeosCommonImportProvider<T> {

	@Override
	protected boolean isDuplicationSupported(T aData) {
		return true;
	}
}