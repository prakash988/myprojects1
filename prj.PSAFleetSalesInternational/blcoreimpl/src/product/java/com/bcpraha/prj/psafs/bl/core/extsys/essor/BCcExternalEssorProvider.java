package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalEssorProvider}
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
@Component
public class BCcExternalEssorProvider extends BCcExternalCommonProvider implements BCiExternalEssorProvider {

	@Autowired
	private BCiExternalEssorExportProvider externalEssorExportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.ESSOR;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION
		};
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		/* HPTASK vojtech.foret Implement */
		return Set.of();
	}

	@Override
	public void importExternalData(
			BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("This export operation is not supported");
	}

	@Override
	public BCcDataId exportInternalData(BCiSessionUser aSessionUser, List<BCcDataId> aBonusPaymentIdList) {

		BCcDataId externalSystemLogId = createExternalSystemLog(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION,
				aBonusPaymentIdList.size(),
				null);
		externalEssorExportProvider.exportData(aSessionUser, externalSystemLogId, aBonusPaymentIdList);

		return externalSystemLogId;
	}
}
