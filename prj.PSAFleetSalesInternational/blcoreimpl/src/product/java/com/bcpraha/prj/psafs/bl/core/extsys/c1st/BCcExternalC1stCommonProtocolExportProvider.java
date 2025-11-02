package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stCommonProtocolExportProvider}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2023 16:55
 */
public class BCcExternalC1stCommonProtocolExportProvider extends BCcCommonExternalC1stExportProvider {

	protected BCiC1stProtocolUpdateRequestITO createC1stProtocolUpdateRequestTO(
			BCiSessionUser aSessionUser,
			BCcExternalProtocolEO aExternalProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcOpportunityEO aOpportunityEO,
			BCcUserEO aChangedUserEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolEO.getMarketMandant();

		BCcDealerEO protocolRequestDealerEO = aProtocolRequestEO == null ? null : aProtocolRequestEO.getDealer();
		BCcDealerEO opportunityDealerEO = aOpportunityEO == null ? null : aOpportunityEO.getDealer();

		String externalProtocolCode = aExternalProtocolEO.getExternalDataIdent();

		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(
				customerEO.getCustomerId(),
				null,
				BCnExternalSystemType.C1ST.getItemCode());
		String externalCustomerCode = externalCustomerEO != null && externalCustomerEO.getExternalDataIdent() != null
				? externalCustomerEO.getExternalDataIdent()
				: null;

		List<String> promoCodeList = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCode)
				.collect(Collectors.toList());

		List<String> protocolDealerNumberList = resolveProtocolDealerNumberList(protocolEO);

		int totalCarCount = BCsExternalC1stExportUtils.resolveTotalCarCount(protocolEO);

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.C1ST.getItemCode());
		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				externalSystemEO.getExternalSystemId(),
				marketMandantEO.getMarketMandantId());

		Pair<String, String> portfolioData = resolvePortfolioData(protocolEO);

		BCigdC1stProtocolUpdateRequestITO protocolUpdateRequestTO = new BCcgdC1stProtocolUpdateRequestITO();
		fillC1stCommonUpdateRequestITO(
				protocolUpdateRequestTO,
				aSessionUser.getCurrentMandant(),
				protocolEO.getMarket().getMarketCode(),
				aChangedUserEO.getUserIdent());

		protocolUpdateRequestTO.setMandantCode(externalSystemConfigurationEO.getExternalMandantCode());
		protocolUpdateRequestTO.setMarketCode(externalSystemConfigurationEO.getExternalMarketCode());

		protocolUpdateRequestTO.setProtocolState(resolveProtocolState(protocolEO));
		protocolUpdateRequestTO.setProtocolCode(protocolEO.getProtocolCode());
		protocolUpdateRequestTO.setC1stProtocolCode(externalProtocolCode);

		protocolUpdateRequestTO.setProtocolPortfolioOwner(portfolioData.getLeft());
		protocolUpdateRequestTO.setProtocolPortfolioData(portfolioData.getRight());

		protocolUpdateRequestTO.setProtocolValidSince(protocolEO.getValidSince());
		protocolUpdateRequestTO.setProtocolValidUntil(protocolEO.getValidUntil());

		protocolUpdateRequestTO.setC1stOpportunityCode(aOpportunityEO == null ? null : aOpportunityEO.getOpportunityCode());
		protocolUpdateRequestTO.setC1stCustomerCode(externalCustomerCode);
		protocolUpdateRequestTO.setOpportunityDealerRrdiCode(opportunityDealerEO == null ? null : opportunityDealerEO.getRrdiNumber());

		protocolUpdateRequestTO.setProtocolRequestCode(aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocolRequestCode());
		protocolUpdateRequestTO.setProtocolRequestType(aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocolRequestType());
		protocolUpdateRequestTO.setProtocolRequestDealerRrdiCode(
				protocolRequestDealerEO == null ? null : protocolRequestDealerEO.getRrdiNumber());

		protocolUpdateRequestTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		protocolUpdateRequestTO.setProtocolPromoCodeList(promoCodeList);
		protocolUpdateRequestTO.setProtocolSalesType(protocolTypeEO.getProtocolSalesType());
		protocolUpdateRequestTO.setProtocolBehavior(resolveProtocolBehavior(protocolTypeEO.getCarModelSetType()));
		protocolUpdateRequestTO.setProtocolAccessibleByDealerRrdiCodeList(protocolDealerNumberList);
		protocolUpdateRequestTO.setProtocolStateChangedAt(protocolEO.getProtocolStateChangedAt());
		protocolUpdateRequestTO.setProtocolComment(protocolEO.getComment());
		protocolUpdateRequestTO.setProtocolCreatedBy(BCsCommonUtils.resolveDisplayName(
				protocolEO.getCreatedBy().getFirstName(),
				protocolEO.getCreatedBy().getLastName()));
		protocolUpdateRequestTO.setProtocolChangedBy(BCsCommonUtils.resolveDisplayName(
				protocolEO.getChangedBy().getFirstName(),
				protocolEO.getChangedBy().getLastName()));
		protocolUpdateRequestTO.setProtocolAllActiveDiscountLineCarCount(totalCarCount);
		protocolUpdateRequestTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());

		return protocolUpdateRequestTO;
	}

	private BCnProtocolState resolveProtocolState(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.isConfidential() ? BCnProtocolState.CANCELED : aProtocolEO.getProtocolState();
	}

	private List<String> resolveProtocolDealerNumberList(BCcProtocolEO aProtocolEO) {

		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolEO.getProtocolDealerAccessType();
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS.equals(protocolDealerAccessType)) {

			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

			List<BCcDealerEO> dealerList = dealerDAO.getDealerList(
					null,
					null,
					null,
					aProtocolEO.getMarketMandantId(),
					null,
					null,
					null,
					null,
					null,
					null,
					true,
					null);

			List<String> dealerNumberList = dealerList.stream()
					.map(BCcDealerEO::getRrdiNumber)
					.collect(Collectors.toList());

			return dealerNumberList;
		}
		else if (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolDealerAccessType)) {
			return Collections.emptyList();
		}
		else if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {

			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			List<String> dealerNumberList = aProtocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> !e.isDeleted())
					.filter(e -> {
						if (currentDate.before(e.getEffectiveValidSince())) {
							return false;
						}
						if (currentDate.after(e.getEffectiveValidUntil())) {
							return !e.getEffectiveValidUntil().before(aProtocolEO.getValidUntil());
						}
						return true;
					})
					.filter(BCcProtocolDealerAccessEO::isParticularDealer)
					.map(e -> e.getDealer().getRrdiNumber())
					.collect(Collectors.toList());

			return dealerNumberList;
		}
		else {
			throw new IllegalStateException("Unknown protocol dealer access type [" + protocolDealerAccessType + "]!");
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

	private Pair<String, String> resolvePortfolioData(BCcProtocolEO aProtocolEO) {

		String portfolioName;
		BCcUserEO userEO;
		if (aProtocolEO.getKamDistrict() != null) {
			BCcKamDistrictEO kamDistrictEO = aProtocolEO.getKamDistrict();
			portfolioName = kamDistrictEO.getKamDistrictName();
			userEO = kamDistrictEO.getResponsibleUser();
		}
		else if (aProtocolEO.getSalesArea() != null) {
			BCcSalesAreaEO salesAreaEO = aProtocolEO.getSalesArea();
			portfolioName = salesAreaEO.getSalesAreaName();
			userEO = salesAreaEO.getResponsibleUser();
		}
		else {
			return Pair.of(null, null);
		}

		return Pair.of(
				portfolioName,
				userEO == null ? null : resolvePortfolioItem(portfolioName, userEO));
	}

}
