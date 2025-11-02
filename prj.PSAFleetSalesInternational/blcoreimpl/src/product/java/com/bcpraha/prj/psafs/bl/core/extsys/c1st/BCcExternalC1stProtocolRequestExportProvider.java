package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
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
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stProtocolRequestExportProvider}
 * </p>
 * <p>
 * Description: External C1st protocol request export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2023 17:02
 */
@Service
public class BCcExternalC1stProtocolRequestExportProvider extends BCcExternalC1stCommonProtocolExportProvider {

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
		List<BCcExternalProtocolRequestEO> protocolRequestList = protocolDAO.getExternalProtocolRequestList(
				aMarketId,
				BCnExternalSystemType.C1ST.getItemCode(),
				true);

		if (protocolRequestList.isEmpty()) {
			return;
		}

		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExportType,
				0,
				null);

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(externalSystemLogId, LockMode.NONE);

		Map<BCcMarketMandantEO, List<BCcExternalProtocolRequestEO>> externalProtocolMap = protocolRequestList.stream()
				.collect(Collectors.groupingBy(
						e -> e.getProtocolRequest().getProtocol().getMarketMandant()));

		externalProtocolMap.forEach((marketMandant, externalProtocolRequestList) -> {
			int failedCount = 0;
			for (BCcExternalProtocolRequestEO externalProtocolRequestEO : externalProtocolRequestList) {

				BCcProtocolEO protocolEO = externalProtocolRequestEO.getProtocolRequest().getProtocol();

				BCcExternalProtocolEO externalProtocolEO = protocolEO.getExternalProtocolCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystem(), externalProtocolRequestEO.getExternalSystem()))
						.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), externalProtocolRequestEO.getMarketMandant(), true))
						.findFirst().orElseGet(() -> {
									BCcExternalProtocolEO newExternalProtocolEO = new BCcExternalProtocolEO();
									newExternalProtocolEO.setProtocol(protocolEO);
									newExternalProtocolEO.setExternalSystem(externalProtocolRequestEO.getExternalSystem());
									newExternalProtocolEO.setMarketMandant(externalProtocolRequestEO.getMarketMandant());

									return protocolDAO.insertExternalProtocol(newExternalProtocolEO);
								}

						);
				BCiC1stProtocolUpdateRequestITO c1stProtocolUpdateRequestTO = createC1stProtocolUpdateRequestTO(
						aSessionUser,
						externalProtocolEO,
						externalProtocolRequestEO);
				if (StringUtils.isEmpty(c1stProtocolUpdateRequestTO.getC1stCustomerCode())) {
					getLogger().warn(
							"The customer doesn't refer to any C1st customer that's why the protocol [" + c1stProtocolUpdateRequestTO.getProtocolCode()
									+ "] can't be sent!");
					externalProtocolRequestEO.setExportRequired(false);
					continue;
				}

				BCiC1stProtocolUpdateRequestResultOTO requestResultOTO = communicationProvider.updateProtocol(
						c1stProtocolUpdateRequestTO);

				BCnExternalC1stError error = requestResultOTO.getError();
				if (error != null) {
					if (!BCnExternalC1stError.COMMUNICATION_EXCEPTION.equals(error)) {
						externalProtocolRequestEO.setExportRequired(false);
					}
					failedCount++;
					continue;
				}

				externalProtocolEO.setExternalDataIdent(requestResultOTO.getC1stProtocolId());

				externalProtocolRequestEO.setExportRequired(false);

				BCcExternalProtocolRequestLogEO externalProtocolLogEO = new BCcExternalProtocolRequestLogEO();
				externalProtocolLogEO.setExternalProtocolRequest(externalProtocolRequestEO);
				externalProtocolLogEO.setExternalSystemLog(externalSystemLogEO);

				externalProtocolLogEO = protocolDAO.insertExternalProtocolRequestLog(externalProtocolLogEO);
				externalProtocolRequestEO.setLastExternalExportLog(externalProtocolLogEO);
			}

			createExternalSystemLogItem(
					marketEO,
					marketMandant,
					externalSystemLogEO,
					"protocol_request",
					protocolRequestList.size() - failedCount,
					failedCount);
		});

		externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_FINISHED);
	}

	private BCiC1stProtocolUpdateRequestITO createC1stProtocolUpdateRequestTO(
			BCiSessionUser aSessionUser,
			BCcExternalProtocolEO aExternalProtocolEO,
			BCcExternalProtocolRequestEO aExternalProtocolRequestEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aExternalProtocolRequestEO.getChangeUserId() != null
				? aExternalProtocolRequestEO.getChangeUserId()
				: aSessionUser.getUserId(), LockMode.NONE);

		return createC1stProtocolUpdateRequestTO(
				aSessionUser,
				aExternalProtocolEO,
				aExternalProtocolRequestEO.getProtocolRequest(),
				null,
				userEO);

	}

}
