package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalEssorProvider}
 * </p>
 * <p>
 * Description: External Essor Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.04.2022 15:07
 */
public interface BCiExternalEssorProvider extends BCiExternalCommonProvider {

	/**
	 * @param aSessionUser session user
	 * @param aBonusPaymentIdList bonus paument id list
	 * @return ID of external system log
	 */
	BCcDataId exportInternalData(BCiSessionUser aSessionUser, List<BCcDataId> aBonusPaymentIdList);
}
