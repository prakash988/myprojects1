package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCcFinancialApprovalTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRankingGroupItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRankingGroupItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRankingGroupItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestTOHelper}
 * </p>
 * <p>
 * Description: Financial approval authorization request TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 11:41
 */
@Service
public class BCcFinancialApprovalAuthorizationRequestTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcFinancialApprovalTOHelper financialApprovalTOHelper;

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRequestSummaryItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRequestSummaryItemOTO TO to fill
	 * @param aRequestCount request count
	 * @param aFilterType filter type
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRequestSummaryItemOTO fillFinancialApprovalAuthorizationRequestSummaryItemOTO(
			BCigdFinancialApprovalAuthorizationRequestSummaryItemOTO aFinancialApprovalAuthorizationRequestSummaryItemOTO, Long aRequestCount,
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		aFinancialApprovalAuthorizationRequestSummaryItemOTO.setFilterType(aFilterType);
		aFinancialApprovalAuthorizationRequestSummaryItemOTO.setRequestCount(BCsCommonUtils.coalesce(aRequestCount, 0L).intValue());

		return aFinancialApprovalAuthorizationRequestSummaryItemOTO;

	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRequestSummaryListOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRequestSummaryListOTO TO to fill
	 * @param aSummaryList summary list
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRequestSummaryListOTO fillFinancialApprovalAuthorizationRequestSummaryListOTO(
			BCigdFinancialApprovalAuthorizationRequestSummaryListOTO aFinancialApprovalAuthorizationRequestSummaryListOTO,
			List<BCiFinancialApprovalAuthorizationRequestSummaryItemOTO> aSummaryList) {

		aFinancialApprovalAuthorizationRequestSummaryListOTO.setSummaryList(aSummaryList);
		return aFinancialApprovalAuthorizationRequestSummaryListOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRequestItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRequestItemOTO TO to fill
	 * @param aFinancialApprovalAuthorizationEO financial approval authorization EO
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRequestItemOTO fillFinancialApprovalAuthorizationRequestItemOTO(
			BCigdFinancialApprovalAuthorizationRequestItemOTO aFinancialApprovalAuthorizationRequestItemOTO,
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup().getFinancialApproval();

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalAuthorizationRequestItemOTO,
				financialApprovalEO,
				BCnPermissionLevel.DISABLED,
				BCnPermissionLevel.DISABLED);

		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalId(financialApprovalEO.getFinancialApprovalId());
		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalAuthorizationId(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());
		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalAuthorizationCode(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationCode());
		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalAuthorizationType(aFinancialApprovalAuthorizationEO.getAuthorizationType());
		aFinancialApprovalAuthorizationRequestItemOTO.setCreatedAt(financialApprovalEO.getCreatedAt());
		aFinancialApprovalAuthorizationRequestItemOTO.setTotalCarCount(financialApprovalEO.getTotalCarCount());
		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalState(financialApprovalEO.getFinancialApprovalState());
		aFinancialApprovalAuthorizationRequestItemOTO.setFinancialApprovalAuthorizationState(aFinancialApprovalAuthorizationEO.getAuthorizationState());

		return aFinancialApprovalAuthorizationRequestItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRequestListOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRequestListOTO TO to fill
	 * @param aFilterType filter type
	 * @param aRequestList request list
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRequestListOTO fillFinancialApprovalAuthorizationRequestListOTO(
			BCigdFinancialApprovalAuthorizationRequestListOTO aFinancialApprovalAuthorizationRequestListOTO,
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType,
			List<BCiFinancialApprovalAuthorizationRequestItemOTO> aRequestList) {

		aFinancialApprovalAuthorizationRequestListOTO.setFilterType(aFilterType);
		aFinancialApprovalAuthorizationRequestListOTO.setRequestCount(aRequestList.size());
		aFinancialApprovalAuthorizationRequestListOTO.setRequestList(aRequestList);

		return aFinancialApprovalAuthorizationRequestListOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRequestOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRequestOTO TO to fill
	 * @param aFinancialApprovalAuthorizationEO financial approval authorization EO
	 * @param aExchangeCurrencyEO exchange currency
	 * @param aFinancialApprovalRequestList financial approval request list
	 * @param aFinancialApprovalAuthorizationStateModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRequestOTO fillFinancialApprovalAuthorizationRequestOTO(
			BCigdFinancialApprovalAuthorizationRequestOTO aFinancialApprovalAuthorizationRequestOTO,
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO,
			BCcCurrencyEO aExchangeCurrencyEO,
			List<BCiFinancialApprovalRequestItemOTO> aFinancialApprovalRequestList,
			BCnPermissionLevel aFinancialApprovalAuthorizationStateModificationPermissionLevel) {

		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup();
		BCcFinancialApprovalEO financialApprovalEO = financialApprovalAuthorizationRankingGroupEO.getFinancialApproval();
		List<BCcFinancialApprovalCarSegmentEO> carSegmentList = financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
				.map(BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment)
				.collect(Collectors.toList());

		financialApprovalTOHelper.fillFinancialApprovalCommonBaseDataOTO(
				aFinancialApprovalAuthorizationRequestOTO,
				false,
				financialApprovalEO.getMarket(),
				financialApprovalEO.getMandant(),
				financialApprovalEO,
				aExchangeCurrencyEO,
				carSegmentList,
				BCnPermissionLevel.DISABLED,
				BCnPermissionLevel.DISABLED);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financialApprovalEO.getFinancialApprovalTypeVersion();
		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup();

		BCcCustomerEO customerEO = financialApprovalEO.getCustomer();
		BCcProfitabilityStudyEO profitabilityStudyEO = financialApprovalEO.getProfitabilityStudy();
		BCcProtocolEO protocolEO = financialApprovalEO.getProtocol();

		BCiKeyValueOTO<BCcDataId, String> paymentTermLeadTimeTypeOTO = aFinancialApprovalAuthorizationRequestOTO.getPaymentTermLeadTimeType();
		BCiKeyValueOTO<BCcDataId, Integer> paymentTermLeadTimeOTO = aFinancialApprovalAuthorizationRequestOTO.getPaymentTermLeadTime();

		aFinancialApprovalAuthorizationRequestOTO.setFinancialApprovalAuthorizationId(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());
		/* HPTASK roman.kunovsky 30.09.2022 11:48 */
		aFinancialApprovalAuthorizationRequestOTO.setIsCorporateCustomer(false);
		/* HPTASK simon.kohout 03.10.2022 11:56 */
		aFinancialApprovalAuthorizationRequestOTO.setExpectedGrossProfit(financialApprovalEO.getGrossProfitGap());

		aFinancialApprovalAuthorizationRequestOTO.setCarUtilizationType(financialApprovalEO.getCarUtilizationType());
		aFinancialApprovalAuthorizationRequestOTO.setEffectivePaymentTermLeadTimeTypeName(getValueOrDefault(
				paymentTermLeadTimeTypeOTO,
				BCiKeyValueOTO::getText,
				financialApprovalEO.getPaymentTermLeadTimeTypeName()));
		aFinancialApprovalAuthorizationRequestOTO.setEffectivePaymentTermLeadTimeInDays(getValueOrDefault(
				paymentTermLeadTimeOTO,
				BCiKeyValueOTO::getText,
				financialApprovalEO.getPaymentTermLeadTimeInDays()));

		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationCode(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationCode());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationRanking(financialApprovalAuthorizationRankingGroupEO.getRanking());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationGroupName(financialApprovalAuthorizationGroupEO.getAuthorizationGroupName());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationType(aFinancialApprovalAuthorizationEO.getAuthorizationType());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationState(aFinancialApprovalAuthorizationEO.getAuthorizationState());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationComment(aFinancialApprovalAuthorizationEO.getComment());
		aFinancialApprovalAuthorizationRequestOTO.setFinancialApprovalTypeName(financialApprovalTypeVersionEO.getFinancialApprovalType().getFinancialApprovalTypeName());
		aFinancialApprovalAuthorizationRequestOTO.setResponsibleUserName(resolveDisplayName(financialApprovalEO.getResponsibleUser()));

		aFinancialApprovalAuthorizationRequestOTO.setCustomerCode(customerEO.getCustomerCode());
		aFinancialApprovalAuthorizationRequestOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aFinancialApprovalAuthorizationRequestOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aFinancialApprovalAuthorizationRequestOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				customerEO.getStreet(), customerEO.getStreetNumber()));
		aFinancialApprovalAuthorizationRequestOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()));
		aFinancialApprovalAuthorizationRequestOTO.setProtocolCode(protocolEO != null ? protocolEO.getProtocolCode() : null);
		aFinancialApprovalAuthorizationRequestOTO.setProfitabilityStudyCode(financialApprovalEO.getProfitabilityStudyCode());
		aFinancialApprovalAuthorizationRequestOTO.setProfitabilityStudyCreatedAt(
				profitabilityStudyEO != null ? profitabilityStudyEO.getCreatedAt() : null);

		List<BCiFinancialApprovalAuthorizationRankingGroupItemOTO> authorizationRankingGroupList = financialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection().stream()
				.map(e -> fillFinancialApprovalAuthorizationRankingGroupItemOTO(new BCcgdFinancialApprovalAuthorizationRankingGroupItemOTO(), e))
				.collect(Collectors.toList());
		aFinancialApprovalAuthorizationRequestOTO.setAuthorizationRankingGroupList(authorizationRankingGroupList);
		aFinancialApprovalAuthorizationRequestOTO.setFinancialApprovalRequestList(aFinancialApprovalRequestList);

		aFinancialApprovalAuthorizationRequestOTO.setFinancialApprovalAuthorizationStateModificationPermissionLevel(
				aFinancialApprovalAuthorizationStateModificationPermissionLevel);

		return aFinancialApprovalAuthorizationRequestOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRankingGroupItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRankingGroupItemOTO TO to fill
	 * @param aFinancialApprovalAuthorizationRankingGroupEO financial approval authorization ranking group
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationRankingGroupItemOTO fillFinancialApprovalAuthorizationRankingGroupItemOTO(
			BCigdFinancialApprovalAuthorizationRankingGroupItemOTO aFinancialApprovalAuthorizationRankingGroupItemOTO,
			BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO) {

		List<BCiFinancialApprovalAuthorizationInfoItemOTO> authorizationInfoList = aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream().map(
				e -> fillFinancialApprovalAuthorizationInfoItemOTO(
						new BCcgdFinancialApprovalAuthorizationInfoItemOTO(),
						e)).collect(
				Collectors.toList());

		aFinancialApprovalAuthorizationRankingGroupItemOTO.setRanking(aFinancialApprovalAuthorizationRankingGroupEO.getRanking());
		aFinancialApprovalAuthorizationRankingGroupItemOTO.setAuthorizationInfoList(authorizationInfoList);

		return aFinancialApprovalAuthorizationRankingGroupItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationInfoItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationInfoItemOTO TO to fill
	 * @param aFinancialApprovalAuthorizationEO financial approval authorization EO
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationInfoItemOTO fillFinancialApprovalAuthorizationInfoItemOTO(
			BCigdFinancialApprovalAuthorizationInfoItemOTO aFinancialApprovalAuthorizationInfoItemOTO,
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO) {

		aFinancialApprovalAuthorizationInfoItemOTO.setFinancialApprovalAuthorizationId(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());
		aFinancialApprovalAuthorizationInfoItemOTO.setAuthorizationGroupName(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup().getAuthorizationGroupName());
		aFinancialApprovalAuthorizationInfoItemOTO.setAuthorizationLevel(aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup().getAuthorizationLevel());
		aFinancialApprovalAuthorizationInfoItemOTO.setAuthorizationType(aFinancialApprovalAuthorizationEO.getAuthorizationType());
		aFinancialApprovalAuthorizationInfoItemOTO.setAuthorizationState(aFinancialApprovalAuthorizationEO.getAuthorizationState());
		aFinancialApprovalAuthorizationInfoItemOTO.setChangedByUserName(resolveDisplayName(aFinancialApprovalAuthorizationEO.getChangedBy()));
		aFinancialApprovalAuthorizationInfoItemOTO.setChangedAt(aFinancialApprovalAuthorizationEO.getChangedAt());
		aFinancialApprovalAuthorizationInfoItemOTO.setComment(aFinancialApprovalAuthorizationEO.getComment());

		return aFinancialApprovalAuthorizationInfoItemOTO;
	}

}
