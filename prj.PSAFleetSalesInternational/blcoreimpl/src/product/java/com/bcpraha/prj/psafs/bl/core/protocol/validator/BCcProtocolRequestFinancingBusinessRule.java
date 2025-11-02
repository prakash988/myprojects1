package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;

import org.hibernate.LockMode;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestFinancingBusinessRule}
 * </p>
 * <p>
 * Description: Protocol request financing business rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.11.2021 13:54
 */
public class BCcProtocolRequestFinancingBusinessRule extends BCcCommonProtocolBusinessRule<BCcProtocolRequestEO>
		implements BCiProtocolRequestBusinessRule {

	private final BCiDaoManager daoManager;

	/***
	 *
	 * @param aDaoManager dao manager
	 */
	public BCcProtocolRequestFinancingBusinessRule(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.PROTOCOL_REQUEST_FINANCING;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		if (shouldSkip(aSkippedValidationCollection)) {
			BCiProtocolBusinessRuleValidationResult result = createProtocolBusinessRuleValidationResult(
					true,
					true,
					null);
			return createProtocolBusinessCompositeRuleValidationResult(result);
		}

		if (!BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestEO.getProtocolRequestType())) {
			BCiProtocolBusinessRuleValidationResult result = createProtocolBusinessRuleValidationResult(
					true,
					true,
					null);
			return createProtocolBusinessCompositeRuleValidationResult(result);
		}

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestEO.getProtocolRequestId(),
				LockMode.NONE);
		BCcProtocolEO protocolEO = protocolRequestSolicitationEO.getProtocol();

		if (BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(protocolEO.getProtocolFinancingType())
				|| BCsObjectUtils.objectsEqual(
				protocolRequestSolicitationEO.getSolicitationProtocolFinancingType(),
				protocolEO.getProtocolFinancingType())) {
			BCiProtocolBusinessRuleValidationResult result = createProtocolBusinessRuleValidationResult(
					true,
					true,
					null);
			return createProtocolBusinessCompositeRuleValidationResult(result);
		}

		BCiProtocolBusinessRuleValidationResult result = null;
		boolean captiveLeaserExist = protocolEO.getProtocolLeaserCollection().stream()
				.filter(e -> !e.isDeleted())
				.anyMatch(e -> BCnCustomerLeaserType.CAPTIVE.equals(e.getCustomerLeaser().getLeaserCustomer().getLeaserType()));
		if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(protocolRequestSolicitationEO.getSolicitationProtocolFinancingType())) {
			if (!captiveLeaserExist) {
				result = createProtocolBusinessRuleValidationResult(
						false,
						false,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_NOCAPTIVELEASEREXIST,
								BCsLocalizator.getText(BCnProtocolFinancingType.CASH_PROTOCOL.getLocalizationKey())));
			}
		}
		if (BCnProtocolFinancingType.CASH_PROTOCOL.equals(protocolRequestSolicitationEO.getSolicitationProtocolFinancingType())) {
			if (captiveLeaserExist) {
				result = createProtocolBusinessRuleValidationResult(
						false,
						false,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_CAPTIVELEASEREXIST,
								BCsLocalizator.getText(BCnProtocolFinancingType.F2M_PROTOCOL.getLocalizationKey())));
			}
		}
		if (result == null) {
			result = createProtocolBusinessRuleValidationResult(
					false,
					true,
					BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_PROTOCOLREQUESTFINANCINGTYPE));
		}
		return createProtocolBusinessCompositeRuleValidationResult(result);
	}
}