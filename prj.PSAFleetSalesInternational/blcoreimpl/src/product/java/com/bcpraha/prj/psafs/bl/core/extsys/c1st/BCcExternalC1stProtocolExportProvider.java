package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCnExternalC1stError;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.cml.c1st.BCiC1stCommunicationProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stProtocolExportProvider}
 * </p>
 * <p>
 * Description: External C1st Protocol Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 23.09.2022 10:16
 */
@Service
public class BCcExternalC1stProtocolExportProvider extends BCcExternalC1stCommonProtocolExportProvider {

	@Autowired
	private BCiC1stCommunicationProvider communicationProvider;

	/**
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 * @param aExportType export type
	 * @param aExportLogCommand export log command
	 */
	public void exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		List<BCcExternalProtocolEO> protocolList = protocolDAO.getExternalProtocolList(
				aMarketId,
				BCnExternalSystemType.C1ST.getItemCode(),
				true);

		if (protocolList.isEmpty()) {
			return;
		}

		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExportType,
				0,
				null);

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(externalSystemLogId, LockMode.NONE);

		Map<BCcMarketMandantEO, List<BCcExternalProtocolEO>> externalProtocolMap = protocolList.stream()
				.collect(Collectors.groupingBy(
						e -> e.getProtocol().getMarketMandant()));

		externalProtocolMap.forEach((marketMandant, externalProtocolList) -> {
			int failedCount = 0;
			for (BCcExternalProtocolEO externalProtocolEO : externalProtocolList) {

				BCiC1stProtocolUpdateRequestITO c1stProtocolUpdateRequestTO = createC1stProtocolUpdateRequestTO(aSessionUser, externalProtocolEO);
				if (StringUtils.isEmpty(c1stProtocolUpdateRequestTO.getC1stCustomerCode())) {
					getLogger().warn(
							"The customer doesn't refer to any C1st customer that's why the protocol [" + c1stProtocolUpdateRequestTO.getProtocolCode()
									+ "] can't be sent!");
					externalProtocolEO.setExportRequired(false);
					continue;
				}

				BCiC1stProtocolUpdateRequestResultOTO requestResultOTO = communicationProvider.updateProtocol(
						c1stProtocolUpdateRequestTO);

				BCnExternalC1stError error = requestResultOTO.getError();
				if (error != null) {
					if (!BCnExternalC1stError.COMMUNICATION_EXCEPTION.equals(error)) {
						externalProtocolEO.setExportRequired(false);
					}
					failedCount++;
					continue;
				}
				externalProtocolEO.setExternalDataIdent(requestResultOTO.getC1stProtocolId());

				externalProtocolEO.setExportRequired(false);

				BCcExternalProtocolLogEO externalProtocolLogEO = new BCcExternalProtocolLogEO();
				externalProtocolLogEO.setExternalProtocol(externalProtocolEO);
				externalProtocolLogEO.setExternalSystemLog(externalSystemLogEO);

				externalProtocolLogEO = protocolDAO.insertExternalProtocolLog(externalProtocolLogEO);
				externalProtocolEO.setLastExternalExportLog(externalProtocolLogEO);
			}

			createExternalSystemLogItem(
					marketEO,
					marketMandant,
					externalSystemLogEO,
					"protocol",
					protocolList.size() - failedCount,
					failedCount);
		});

		externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_FINISHED);
	}



	private BCiC1stProtocolUpdateRequestITO createC1stProtocolUpdateRequestTO(
			BCiSessionUser aSessionUser,
			BCcExternalProtocolEO aExternalProtocolEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();

		BCcOpportunityProtocolEO opportunityProtocolEO = resolveC1stOpportunity(protocolEO);
		BCcOpportunityEO opportunityEO = opportunityProtocolEO == null ? null : opportunityProtocolEO.getOpportunity();
		BCcProtocolRequestEO protocolRequestEO = opportunityProtocolEO == null ? null : opportunityProtocolEO.getProtocolRequest();

		BCcUserEO userEO;
		if (opportunityProtocolEO != null) {
			userEO = opportunityProtocolEO.getConfirmedBy();
		}
		else {
			BCcDataId userId = aExternalProtocolEO.getChangeUserId() != null
					? aExternalProtocolEO.getChangeUserId()
					: aSessionUser.getUserId();
			userEO = systemDAO.getUser(userId, LockMode.NONE);
		}

		return createC1stProtocolUpdateRequestTO(aSessionUser, aExternalProtocolEO, protocolRequestEO, opportunityEO, userEO);

	}

	private BCcOpportunityProtocolEO resolveC1stOpportunity(BCcProtocolEO aProtocolEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcOpportunityProtocolEO> opportunityProtocolList = protocolDAO.getOpportunityProtocolList(
				aProtocolEO.getProtocolId(),
				List.of(BCnOpportunityState.OPEN, BCnOpportunityState.CLOSED));

		return opportunityProtocolList.stream()
				.max(Comparator.comparing(BCcOpportunityProtocolEO::getConfirmedAt))
				.orElse(null);
	}
}
