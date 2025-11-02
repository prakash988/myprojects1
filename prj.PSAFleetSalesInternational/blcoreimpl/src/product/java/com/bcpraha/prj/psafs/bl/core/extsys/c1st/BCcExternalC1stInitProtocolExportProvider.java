package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stProtocol;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitProtocolExportProvider}
 * </p>
 * <p>
 * Description:  external C1st init protocol export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2022 7:23
 */
@Service
public class BCcExternalC1stInitProtocolExportProvider extends BCcExternalC1stInitCommonExportProvider<BCiC1stProtocol, BCcProtocolEO> {

	private static final Set<BCnProtocolRequestState> PROTOCOL_REQUEST_STATE_SET = Set.of(
			BCnProtocolRequestState.CREATED,
			BCnProtocolRequestState.INITIALIZATION,
			BCnProtocolRequestState.WAITING);

	@Override
	protected BCiC1stProtocol convertRecord(BCcProtocolEO aProtocolEO) {

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCode)
				.collect(Collectors.joining(","));

		BCnProtocolBehavior protocolBehavior = resolveProtocolBehavior(protocolTypeEO.getCarModelSetType());

		List<BCcProtocolRequestEO> protocolRequestList = aProtocolEO.getProtocolRequestCollection().stream()
				.filter(e -> PROTOCOL_REQUEST_STATE_SET.contains(e.getProtocolRequestState()))
				.collect(Collectors.toList());

		BCcProtocolRequestEO protocolRequestEO = null;
		if (protocolRequestList.size() == 1) {
			protocolRequestEO = protocolRequestList.get(0);
		}

		BCcDealerEO protocolRequestDealerEO = protocolRequestEO == null ? null : protocolRequestEO.getDealer();

		BCcSalesAreaEO salesAreaEO = aProtocolEO.getSalesArea();
		BCcKamDistrictEO kamDistrictEO = aProtocolEO.getKamDistrict();
		String ownerAreaName = null;
		String responsibleUserIdent = null;
		if (salesAreaEO != null) {
			ownerAreaName = salesAreaEO.getSalesAreaName();
			responsibleUserIdent = salesAreaEO.getResponsibleUser() == null ? null : salesAreaEO.getResponsibleUser().getUserIdent();
		}
		else if (kamDistrictEO != null) {
			ownerAreaName = kamDistrictEO.getKamDistrictName();
			responsibleUserIdent = kamDistrictEO.getResponsibleUser() == null ? null : kamDistrictEO.getResponsibleUser().getUserIdent();
		}

		Integer targetCarCount = BCsExternalC1stExportUtils.resolveTotalCarCount(aProtocolEO);

		BCcC1stProtocol c1stProtocol = new BCcC1stProtocol();
		c1stProtocol.setCustomerCode(customerEO.getCustomerCode());
		c1stProtocol.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		c1stProtocol.setProtocolCode(aProtocolEO.getProtocolCode());
		c1stProtocol.setExternalMandantCode(aProtocolEO.getMarketMandant().getExternalMandantCode());
		c1stProtocol.setProtocolLevel(resolveProtocolLevel(protocolTypeEO.getProtocolLevel()));
		c1stProtocol.setProtocolSalesType(resolveProtocolSalesType(protocolTypeEO.getProtocolSalesType()));
		c1stProtocol.setPromoCodes(promoCodes);
		c1stProtocol.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		c1stProtocol.setProtocolBuybackType(resolveProtocolBuybackType(protocolTypeEO.getProtocolBuybackType()));
		c1stProtocol.setValidSince(aProtocolEO.getValidSince());
		c1stProtocol.setValidUntil(aProtocolEO.getValidUntil());
		c1stProtocol.setProtocolState(resolveProtocolState(aProtocolEO.getProtocolState()));
		c1stProtocol.setProtocolBehaviorType(resolveProtocolBehavior(protocolBehavior));
		c1stProtocol.setTargetCarCount(targetCarCount);
		c1stProtocol.setComment(aProtocolEO.getComment());
		c1stProtocol.setInternalComment(aProtocolEO.getInternalComment());
		c1stProtocol.setOwnerAreaName(ownerAreaName);
		c1stProtocol.setResponsibleUserIdent(responsibleUserIdent);
		c1stProtocol.setProtocolRequestCode(protocolRequestEO == null ? null : protocolRequestEO.getProtocolRequestCode());
		c1stProtocol.setProtocolRequestState(
				protocolRequestEO == null ? null : resolveProtocolRequestState(protocolRequestEO.getProtocolRequestState()));
		c1stProtocol.setProtocolRequestType(
				protocolRequestEO == null ? null : resolveProtocolRequestType(protocolRequestEO.getProtocolRequestType()));
		c1stProtocol.setProtocolRequestDealer(protocolRequestDealerEO == null ? null : protocolRequestDealerEO.getDealerNumber());

		return c1stProtocol;
	}

	private String resolveProtocolLevel(BCnProtocolLevel aProtocolLevel) {
		switch (aProtocolLevel) {
		case NATIONAL:
			return "National";
		case LOCAL:
			return "Local";
		case DELEGATION_GRID:
			return "Delegation grid";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolLevel);
		}
	}

	private String resolveProtocolSalesType(BCnProtocolSalesType aProtocolSalesType) {
		switch (aProtocolSalesType) {
		case DIRECT:
			return "Direct";
		case INDIRECT:
			return "Indirect";
		case CENTRALIZED:
			return "Centralized";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolSalesType);
		}
	}

	private String resolveProtocolBuybackType(BCnProtocolBuybackType aProtocolBuybackType) {
		switch (aProtocolBuybackType) {
		case NO_BUYBACK:
			return "No buyback";
		case SHORT_TERM_LEASER:
			return "Short Term Leaser";
		case LONG_TERM_LEASER:
			return "Long Term Leaser";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolBuybackType);
		}
	}

	private String resolveProtocolState(BCnProtocolState aProtocolState) {
		switch (aProtocolState) {
		case CREATING:
			return "Creating";
		case IN_PROCESS:
			return "In process";
		case WAITING_FOR_FINANCE:
			return "Waiting for finance";
		case WAITING_FOR_CUSTOMER:
			return "Waiting for customer";
		case APPROVED_BY_FINANCE:
			return "Approved by finance";
		case DENIED_BY_FINANCE:
			return "Denied by finance";
		case RELEASED:
			return "Approved";
		case ACTIVE:
			return "Active";
		case EXPIRED:
			return "Terminated";
		case REFUSED:
			return "Denied";
		case CANCELED:
			return "Canceled";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolState);
		}
	}

	private String resolveProtocolBehavior(BCnProtocolBehavior aProtocolBehavior) {
		switch (aProtocolBehavior) {
		case STANDARD:
			return "Standard";
		case TENDER:
			return "Tender";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolBehavior);
		}
	}

	private String resolveProtocolRequestState(BCnProtocolRequestState aProtocolRequestState) {

		switch (aProtocolRequestState) {
		case CREATED:
			return "Created";
		case INITIALIZATION:
			return "Initialization";
		case WAITING:
			return "In process";
		case APPROVED:
			return "Approved";
		case REJECTED:
			return "Rejected";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolRequestState);
		}
	}

	private String resolveProtocolRequestType(BCnProtocolRequestType aProtocolRequestType) {

		switch (aProtocolRequestType) {
		case SOLICITATION:
			return "Yes";
		case REQUEST_FOR_DISCOUNT:
		case REQUEST_FOR_CANCELLATION:
			return "No";
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolRequestType);
		}
	}

	private BCnProtocolBehavior resolveProtocolBehavior(BCnProtocolCarModelSetType aProtocolCarModelSetType) {
		switch (aProtocolCarModelSetType) {
		case STANDARD:
			return BCnProtocolBehavior.STANDARD;
		case CUSTOM:
			return BCnProtocolBehavior.TENDER;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolCarModelSetType);
		}
	}

	@Override
	public String resolveExportName() {
		return "Protocol";
	}

	@Override
	protected Class<BCiC1stProtocol> getExportDataClass() {
		return BCiC1stProtocol.class;
	}
}
