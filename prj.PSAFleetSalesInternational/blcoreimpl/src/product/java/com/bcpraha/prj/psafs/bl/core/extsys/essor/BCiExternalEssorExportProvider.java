package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalEssorExportProvider}
 * </p>
 * <p>
 * Description: External Essor Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.04.2022 15:08
 */
public interface BCiExternalEssorExportProvider {

	/**
	 * @param aSessionUser session user
	 * @param aExternalSystemLogId external system log id
	 * @param aBonusPaymentIdList bonus payment id list
	 */
	void exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemLogId,
			List<BCcDataId> aBonusPaymentIdList);

}
