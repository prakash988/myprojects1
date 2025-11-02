package com.bcpraha.prj.psafs.bl.facade.protocol.opportunity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCiExternalC1stProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCcgdOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcOpportunityTOResolver}
 * </p>
 * <p>
 * Description: Opportunty TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2022 11:45
 */
@Service
public class BCcOpportunityTOResolver extends BCcCommonTOResolver implements BCiOpportunityTOResolver {

	@Autowired
	private BCcOpportunityTOHelper opportunityTOHelper;

	@Override
	public BCiOpportunityDataOTO resolveOpportunityDataForNewProtocol(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		BCiOpportunityDataOTO opportunityRelevantDataOTO = resolveOpportunityData(
				aMarketMandantEO,
				List.of(
						() -> resolveNewProtocolOpportunityList(aCustomerEO, aMarketMandantEO),
						() -> resolveTerminatedProtocolOpportunityList(aCustomerEO, aMarketMandantEO)));

		return opportunityRelevantDataOTO;
	}

	@Override
	public BCiOpportunityDataOTO resolveOpportunityDataForProtocol(BCcProtocolEO aProtocolEO) {

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getMarketMandant();

		List<Supplier<List<BCcOpportunityEO>>> list = new ArrayList<>();
		list.add(() -> resolveProtocolOpportunityList(aProtocolEO));

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (!protocolState.isReleased() && protocolState.isValid()) {
			list.add(() -> resolveNewProtocolOpportunityList(aProtocolEO.getCustomer(), marketMandantEO));
		}

		BCiOpportunityDataOTO opportunityRelevantDataOTO = resolveOpportunityData(
				marketMandantEO,
				list);
		return opportunityRelevantDataOTO;
	}

	@Override
	public BCiOpportunityDataOTO resolveOpportunityDataForProtocolRequest(
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO) {

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getMarketMandant();
		List<Supplier<List<BCcOpportunityEO>>> list = new ArrayList<>();
		list.add(() -> resolveNewProtocolRequestOpportunityList(aProtocolEO));
		if (aProtocolRequestEO != null) {
			list.add(() -> resolveProtocolRequestOpportunityList(aProtocolRequestEO));
		}

		BCiOpportunityDataOTO opportunityRelevantDataOTO = resolveOpportunityData(
				marketMandantEO,
				list);

		return opportunityRelevantDataOTO;
	}

	private BCiOpportunityDataOTO resolveOpportunityData(
			BCcMarketMandantEO aMarketMandantEO,
			List<Supplier<List<BCcOpportunityEO>>> aOpportunitySupplierList) {

		boolean opportunitySupported = isOpportunitySupported(aMarketMandantEO);
		if (!opportunitySupported) {
			return opportunityTOHelper.fillOpportunityDataOTO(new BCcgdOpportunityDataOTO(), false, Collections.emptyList());
		}

		List<BCiKeyValueOTO<BCcDataId, String>> opportunityKeyValueList = aOpportunitySupplierList.stream().map(Supplier::get).flatMap(
						Collection::stream).map(e -> opportunityTOHelper.fillOpportunityKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e))
				.distinct()
				.collect(Collectors.toList());

		BCiOpportunityDataOTO opportunityRelevantDataOTO = opportunityTOHelper.fillOpportunityDataOTO(
				new BCcgdOpportunityDataOTO(),
				!opportunityKeyValueList.isEmpty(),
				opportunityKeyValueList);

		return opportunityRelevantDataOTO;
	}

	private List<BCcOpportunityEO> resolveNewProtocolOpportunityList(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				aCustomerEO.getCustomerId(),
				aMarketMandantEO.getMarketMandantId(),
				null,
				false,
				null,
				null,
				null,
				Set.of(BCnOpportunityType.NEW_PROTOCOL),
				Set.of(BCnOpportunityState.INIT));

		return opportunityList;
	}

	private List<BCcOpportunityEO> resolveTerminatedProtocolOpportunityList(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				aCustomerEO.getCustomerId(),
				aMarketMandantEO.getMarketMandantId(),
				null,
				null,
				1,
				null,
				null,
				Set.of(BCnOpportunityType.PROTOCOL_RENEWAL),
				Set.of(BCnOpportunityState.OPEN));

		return opportunityList;
	}

	private List<BCcOpportunityEO> resolveProtocolOpportunityList(BCcProtocolEO aProtocolEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				null,
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				false,
				null,
				Set.of(BCnOpportunityState.INIT, BCnOpportunityState.OPEN));

		return opportunityList;
	}

	private List<BCcOpportunityEO> resolveProtocolRequestOpportunityList(BCcProtocolRequestEO aProtocolRequestEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				null,
				null,
				null,
				null,
				null,
				aProtocolRequestEO.getProtocolRequestId(),
				null,
				null,
				Set.of(BCnOpportunityState.OPEN));

		return opportunityList;
	}

	private List<BCcOpportunityEO> resolveNewProtocolRequestOpportunityList(BCcProtocolEO aProtocolEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				null,
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				false,
				Set.of(BCnOpportunityType.PROTOCOL_CHANGE_REQUEST),
				Set.of(BCnOpportunityState.INIT));

		return opportunityList;
	}

	private boolean isOpportunitySupported(BCcMarketMandantEO aMarketMandantEO) {
		if (aMarketMandantEO == null) {
			return false;
		}

		boolean c1stCustomerManagementSupported = aMarketMandantEO.getMarket().isC1stCustomerManagementSupported();
		if (!c1stCustomerManagementSupported) {
			return false;
		}

		BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();
		boolean isExternalSystemSupported = c1stProvider.resolveIsExternalSystemSupported(aMarketMandantEO.getMarketMandantId());

		return isExternalSystemSupported;
	}

	@Override
	public void updateOpportunityData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcDataId aOpportunityId) {

		if (aProtocolEO == null) {
			throw new IllegalArgumentException("Protocol is mandatory!");
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		if (aOpportunityId != null) {

			boolean opportunitySupported = isOpportunitySupported(aProtocolEO.getMarketMandant());
			if (!opportunitySupported) {
				throw new IllegalArgumentException("Opportunity selection is not supported!");
			}

			BCcOpportunityEO opportunityEO = protocolDAO.getOpportunity(aOpportunityId, LockMode.NONE);

			if (!BCsObjectUtils.objectsEqual(opportunityEO.getMarketMandant(), aProtocolEO.getMarketMandant())) {
				throw new IllegalStateException(
						"Invalid market mandant! [" + aProtocolEO.getProtocolId() + "/" + opportunityEO.getOpportunityId() + "]!");
			}
			if (!BCsObjectUtils.objectsEqual(opportunityEO.getCustomer(), aProtocolEO.getCustomer())) {
				throw new IllegalStateException(
						"Invalid customer! [" + aProtocolEO.getProtocolId() + "/" + opportunityEO.getOpportunityId() + "]!");
			}

			BCnOpportunityState opportunityState = opportunityEO.getOpportunityState();
			if (BCnOpportunityState.INIT.equals(opportunityState)) {
				opportunityEO.setOpportunityState(BCnOpportunityState.OPEN);
			}
			else if (!BCnOpportunityState.OPEN.equals(opportunityState)) {
				throw new IllegalStateException("Unsupported opportunity state! [" + opportunityState + "]!");
			}

			BCcOpportunityProtocolEO activeOpportunityProtocolEO = null;
			int otherProtocolCount = 0;
			for (BCcOpportunityProtocolEO opportunityProtocolEO : opportunityEO.getOpportunityProtocolCollection()) {
				if (BCsObjectUtils.objectsEqual(opportunityProtocolEO.getProtocol(), aProtocolEO)) {
					activeOpportunityProtocolEO = opportunityProtocolEO;
				}
				else {
					otherProtocolCount++;
				}
			}

			if (otherProtocolCount < 0 && !BCnOpportunityType.PROTOCOL_RENEWAL.equals(opportunityEO.getOpportunityType())) {
				throw new IllegalStateException(
						"Opportunity can not be assigned to multiple protocols!! [" + opportunityEO.getOpportunityId() + "]!");
			}

			if (activeOpportunityProtocolEO == null) {
				activeOpportunityProtocolEO = new BCcOpportunityProtocolEO();
				activeOpportunityProtocolEO.setProtocol(aProtocolEO);
				activeOpportunityProtocolEO.setOpportunity(opportunityEO);
			}
			else if (!BCsObjectUtils.objectsEqual(activeOpportunityProtocolEO.getProtocolRequest(), aProtocolRequestEO)) {
				throw new IllegalStateException(
						"Invalid protocol request assignment! [" + opportunityEO.getOpportunityId() + "]!");
			}

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			activeOpportunityProtocolEO.setConfirmedBy(userEO);
			activeOpportunityProtocolEO.setConfirmedAt(BCsDateTimeUtils.createCurrentDate());

			if (aProtocolRequestEO != null) {
				if (!BCnOpportunityType.PROTOCOL_CHANGE_REQUEST.equals(opportunityEO.getOpportunityType())) {
					throw new IllegalStateException(
							"Opportunity can not be assigned to request! [" + opportunityEO.getOpportunityId() + "]!");
				}
				activeOpportunityProtocolEO.setProtocolRequest(aProtocolRequestEO);
			}

			if (activeOpportunityProtocolEO.getOpportunityProtocolId() == null) {
				protocolDAO.insertOpportunityProtocol(activeOpportunityProtocolEO);
			}
		}

		protocolDAO.flush();

		/* Close opportunities */

		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				null,
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				null,
				Set.of(BCnOpportunityState.OPEN));

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();

		for (BCcOpportunityEO opportunityEO : opportunityList) {
			BCnOpportunityType opportunityType = opportunityEO.getOpportunityType();

			boolean closeOpportunity = false;
			if (BCnOpportunityType.NEW_PROTOCOL.equals(opportunityType)) {
				if (protocolState.isReleased() || !protocolState.isValid()) {
					closeOpportunity = true;
				}
			}
			else if (BCnOpportunityType.PROTOCOL_RENEWAL.equals(opportunityType)) {
				int releasedProtocolCount = opportunityEO.getOpportunityProtocolCollection().stream().filter(e -> e.getProtocol().getProtocolState().isReleased()).mapToInt(
						e -> 1).sum();
//				boolean newProtocolExist = false;
//				boolean terminatedProtocolExist = false;
//				for (BCcOpportunityProtocolEO opportunityProtocolEO : opportunityEO.getOpportunityProtocolCollection()) {
//					BCcProtocolEO protocolEO = opportunityProtocolEO.getProtocol();
//					if (!protocolEO.getProtocolState().isOpen()) {
//						terminatedProtocolExist = true;
//					}
//					else if (protocolEO.getProtocolState().isReleased()) {
//						newProtocolExist = true;
//					}
//				}

				if (releasedProtocolCount > 1) {
					closeOpportunity = true;
				}
			}
			else if (BCnOpportunityType.PROTOCOL_CHANGE_REQUEST.equals(opportunityType)) {
				boolean noRequest = true;
				for (BCcOpportunityProtocolEO opportunityProtocolEO : opportunityEO.getOpportunityProtocolCollection()) {
					if (opportunityProtocolEO.getProtocolRequest() != null) {
						noRequest = false;
						BCnProtocolRequestState protocolRequestState = opportunityProtocolEO.getProtocolRequest().getProtocolRequestState();
						if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState)
								|| BCnProtocolRequestState.REJECTED.equals(protocolRequestState)) {
							closeOpportunity = true;
						}
					}
					if (noRequest) {
						closeOpportunity = true;
					}
				}
			}
			else if (BCnOpportunityType.PROTOCOL_EXTENSION.equals(opportunityType)) {
				closeOpportunity = true;
			}
			else {
				throw new IllegalStateException("Unsupported opportunity type [" + opportunityType + "]!");
			}
			if (closeOpportunity) {
				opportunityEO.setOpportunityState(BCnOpportunityState.CLOSED);
			}
		}

	}
}
