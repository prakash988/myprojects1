package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestStateResolver;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolMassModificationProtocolRequestRelatedStrategy}
 * </p>
 * <p>
 * Description: Abstract protocol mass modification strategy for change request related changes
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.07.2024 12:39
 */
public abstract class BCcAbstractProtocolMassModificationProtocolRequestRelatedStrategy extends BCcAbstractProtocolMassModificationStrategy
		implements BCiProtocolMassModificationStrategy {

	@Autowired
	private BCcProtocolRequestStateResolver protocolRequestStateResolver;

	protected BCcProtocolRequestStateResolver getProtocolRequestStateResolver() {
		return protocolRequestStateResolver;
	}

	protected BCcProtocolRequestEO createProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO, BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			Date aValidSince) {

		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		protocolTOResolver.rejectOpenProtocolRequests(aSessionUser, aModificationContext, protocolEO);

		BCcProtocolRequestEO protocolRequestEO = protocolTOResolver.createProtocolRequest(
				aSessionUser,
				aModificationContext,
				protocolEO,
				aProtocolBaseConditionEO,
				BCnProtocolRequestType.REQUEST_FOR_DISCOUNT,
				aValidSince);
		protocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.WAITING);

		return protocolRequestEO;
	}

	protected void approveProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {
		Pair<Boolean, BCiMessageOTO> result = getProtocolRequestStateResolver().modifyProtocolRequestState(
				aSessionUser,
				aModificationContext,
				aProtocolRequestEO.getProtocolRequestId(),
				BCnProtocolRequestState.APPROVED,
				null,
				(aSuccess, aMessageOTO, aSkippableMessageList) -> Pair.of(aSuccess, aMessageOTO),
				false,
				null);

		if (!Boolean.TRUE.equals(result.getLeft())) {
			throw new IllegalStateException(
					"Protocol update execution failed [" + result.getRight() != null ? result.getRight().getText() : null + "]!");
		}

	}

	@Override
	protected void appendProtocolModificationDescriptorValidationMessages(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {
		super.appendProtocolModificationDescriptorValidationMessages(aProtocolModificationDescriptorEO, aMessageMap);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				protocolEO.getProtocolId(),
				null,
				null,
				null,
				Set.of(BCnProtocolRequestType.SOLICITATION, BCnProtocolRequestType.REQUEST_FOR_DISCOUNT),
				BCnProtocolRequestState.getOpenStateSet(),
				null,
				null,
				null,
				null);
		if (!protocolRequestList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_WITH_OPEN_CHANGE_REQUEST, null);
		}

		try {
			getProtocolCoreService().validateProtocolCarModels(protocolEO.getProtocolId());
		}
		catch (Exception aException) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_INCONSISTENT, null);
		}

	}
}
