package com.bcpraha.prj.psafs.bl.core.finance;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.finance.BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleOperator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleRestrictionType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCcProtocolHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.BCcProtocolRequestHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolRequestCarModelEffectiveData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCsFinanceDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCoreService}
 * </p>
 * <p>
 * Description: Financial Approval Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 11:56
 */
@Service
public class BCcFinancialApprovalCoreService extends BCcCommonCoreService implements BCiFinancialApprovalCoreService {

	@Autowired
	private BCiFinancialApprovalNotificationService financialApprovalNotificationService;

	@Autowired
	private BCcProtocolRequestHelper protocolRequestHelper;

	@Autowired
	private BCcProtocolHelper protocolHelper;

	@Autowired
	private BCcFinancialApprovalHelper financialApprovalHelper;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Override
	public void generateFinancialApprovalAuthorizations(BCcDataId aFinancialApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financialApprovalEO.getFinancialApprovalTypeVersion();

		boolean isInternationalValidation = financialApprovalEO.isInternationalValidation();

		List<BCcFinancialApprovalTypeAuthorizationEO> filteredFinancialApprovalTypeAuthorizationList = new ArrayList<>();
		for (BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO : financialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection()) {

			if (!isInternationalValidation
					&& BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(financialApprovalTypeAuthorizationEO.getAuthorizationLevel())) {
				continue;
			}

			boolean buyback = financialApprovalTypeAuthorizationEO.isBuyback();
			boolean f2m = financialApprovalTypeAuthorizationEO.isF2m();

			if (buyback || f2m) {
				boolean ok = false;
				if (buyback) {
					if (!BCnFinancialApprovalBuybackType.NONE.equals(financialApprovalEO.getBuybackType())) {
						ok = true;
					}
				}
				if (f2m) {
					if (!BCnProtocolFinancingType.CASH_PROTOCOL.equals(financialApprovalEO.getFinancingType())) {
						ok = true;
					}
				}
				if (!ok) {
					continue;
				}
			}

			Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> marketRestrictionCollection = financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection();
			if (!marketRestrictionCollection.isEmpty()) {
				AtomicReference<Boolean> isIncluded = new AtomicReference<>(null);
				marketRestrictionCollection.stream().findFirst().ifPresent(e -> isIncluded.set(e.isIncluded()));

				boolean isInMarketRestrictions = marketRestrictionCollection.stream().anyMatch(e -> e.getMarket().equals(financialApprovalEO.getMarket()));

				if (!isIncluded.get().equals(isInMarketRestrictions)) {
					continue;
				}
			}

			BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData authorizationRestrictionEffectiveData = resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
					financialApprovalTypeAuthorizationEO,
					financialApprovalEO.getMarket());
			Integer volumeThreshold = authorizationRestrictionEffectiveData.getVolumeThreshold();
			BigDecimal marginThreshold = authorizationRestrictionEffectiveData.getMarginThreshold();

			if (volumeThreshold != null || marginThreshold != null) {
				boolean authorizationRestrictionsSatisfied = false;
				if (volumeThreshold != null) {
					authorizationRestrictionsSatisfied = financialApprovalEO.getTotalCarCount() >= volumeThreshold;
				}
				if (marginThreshold != null && !authorizationRestrictionsSatisfied) {
					authorizationRestrictionsSatisfied = marginThreshold.compareTo(financialApprovalEO.getGrossProfitRatio()) >= 0;
				}

				if (!authorizationRestrictionsSatisfied) {
					continue;
				}
			}

			BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup();
			if (BCnFinancialApprovalAuthorizationType.VALIDATION.equals(financialApprovalTypeAuthorizationEO.getAuthorizationType())
					&& BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(financialApprovalAuthorizationGroupEO.getAuthorizationGroupType())) {

				BCnUserRole userRole = financialApprovalAuthorizationGroupEO.getUserRoleDefinition().getUserRole();
				Long userCount = BCsCommonUtils.coalesce(
						systemDAO.getUserCount(
								financialApprovalEO.getMarketId(),
								financialApprovalEO.isConfidential() ? true : null,
								Set.of(userRole),
								true),
						0L);
				if (userCount.compareTo(1L) < 0) {
					throw new BCxLocalizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CORE_FINANCIALAPPROVAL_NOUSERSFORAUTHORIZATION));
				}
			}

			filteredFinancialApprovalTypeAuthorizationList.add(financialApprovalTypeAuthorizationEO);
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		AtomicInteger currentRanking = new AtomicInteger(1);
		AtomicBoolean validationAuthorizationExist = new AtomicBoolean(false);
		filteredFinancialApprovalTypeAuthorizationList.stream()
				.collect(Collectors.groupingBy(BCcFinancialApprovalTypeAuthorizationEO::getRanking))
				.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(Map.Entry::getValue)
				.forEachOrdered(financialApprovalTypeAuthorizationList -> {

					BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationList.get(0).getAuthorizationLevel();

					BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = new BCcFinancialApprovalAuthorizationRankingGroupEO();
					financialApprovalAuthorizationRankingGroupEO.setFinancialApproval(financialApprovalEO);
					financialApprovalAuthorizationRankingGroupEO.setRanking(currentRanking.getAndIncrement());
					financialApprovalAuthorizationRankingGroupEO.setAuthorizationLevel(authorizationLevel);
					financialApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.NONE);
					financialApprovalAuthorizationRankingGroupEO.setValidationStartedAt(null);
					financialApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(null);
					financialApprovalAuthorizationRankingGroupEO.setNotificationSentAt(null);

					financialApprovalAuthorizationRankingGroupEO = financeDAO.insertFinancialApprovalAuthorizationRankingGroup(
							financialApprovalAuthorizationRankingGroupEO);

					for (BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO : financialApprovalTypeAuthorizationList) {
						if (BCnFinancialApprovalAuthorizationType.VALIDATION.equals(financialApprovalTypeAuthorizationEO.getAuthorizationType())) {
							validationAuthorizationExist.set(true);
						}

						String financialApprovalAuthorizationCode = getBusinessCodeGeneratorProvider().generateFinancialApprovalAuthorizationCode(
								financialApprovalEO.getMarketMandant().getMarketMandantId(),
								BCsDateTimeUtils.createYearOfDate(
										currentDate,
										BCsLocaleContextHolder.getTimeZone(),
										BCsLocaleContextHolder.getLocale()));

						BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = new BCcFinancialApprovalAuthorizationEO();
						financialApprovalAuthorizationEO.setFinancialApprovalAuthorizationRankingGroup(financialApprovalAuthorizationRankingGroupEO);
						financialApprovalAuthorizationEO.setFinancialApprovalAuthorizationGroup(financialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup());
						financialApprovalAuthorizationEO.setFinancialApprovalAuthorizationCode(financialApprovalAuthorizationCode);
						financialApprovalAuthorizationEO.setAuthorizationType(financialApprovalTypeAuthorizationEO.getAuthorizationType());
						financialApprovalAuthorizationEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.NONE);
						financialApprovalAuthorizationEO.setChangedBy(null);
						financialApprovalAuthorizationEO.setChangedAt(null);
						financialApprovalAuthorizationEO.setComment(null);
						financialApprovalAuthorizationEO.setSortOrder(financialApprovalTypeAuthorizationEO.getSortOrder());

						financeDAO.insertFinancialApprovalAuthorization(financialApprovalAuthorizationEO);
					}
				});

		if (!validationAuthorizationExist.get()) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CORE_FINANCIALAPPROVAL_NOAUTHORIZATIONSGENERATED));
		}

	}

	private BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
			BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO,
			BCcMarketEO aMarketEO) {

		Collection<BCcFinancialApprovalTypeAuthorizationRestrictionEO> authorizationRestrictionCollection = aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationRestrictionCollection();
		Map<BCcMarketEO, BCcFinancialApprovalTypeAuthorizationRestrictionEO> authorizationRestrictionMap = authorizationRestrictionCollection.stream()
				.filter(e -> aMarketEO.equals(e.getMarket()) || e.getMarket() == null)
				.collect(Collectors.toMap(BCcFinancialApprovalTypeAuthorizationRestrictionEO::getMarket, e -> e));

		Integer volumeThreshold = null;
		BigDecimal marginThreshold = null;

		BCcFinancialApprovalTypeAuthorizationRestrictionEO marketAuthorizationRestrictionEO = authorizationRestrictionMap.get(
				aMarketEO);
		if (marketAuthorizationRestrictionEO != null) {
			volumeThreshold = marketAuthorizationRestrictionEO.getVolumeThreshold();
			marginThreshold = marketAuthorizationRestrictionEO.getMarginThreshold();
		}
		BCcFinancialApprovalTypeAuthorizationRestrictionEO globalAuthorizationRestrictionEO = authorizationRestrictionMap.get(
				null);
		if (globalAuthorizationRestrictionEO != null) {
			if (volumeThreshold == null) {
				volumeThreshold = globalAuthorizationRestrictionEO.getVolumeThreshold();
			}
			if (marginThreshold == null) {
				marginThreshold = globalAuthorizationRestrictionEO.getMarginThreshold();
			}
		}

		return new BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData(volumeThreshold, marginThreshold);
	}

	@Override
	public void updateFinancialApprovalAuthorizations(
			BCiDataModificationContext aModificationContext,
			BCcDataId aFinancialApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(
				aFinancialApprovalId,
				LockMode.NONE);

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(financialApprovalEO.getMarketMandantId());
		Integer financialApprovalOpinionAuthorizationExpirationInHours = systemConfigurationEO.getFinancialApprovalOpinionAuthorizationExpirationInHours();

		if (!BCnFinancialApprovalState.RUNNING.equals(financialApprovalEO.getFinancialApprovalState())) {
			return;
		}

		Date currentDate = aModificationContext.getModificationDate();
		boolean lastGroupApproved = false;
		boolean firstGroup = true;
		for (BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO : financialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection()) {

			Collection<BCcFinancialApprovalAuthorizationEO> financialApprovalAuthorizationCollection = financialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection();
			if (firstGroup) {
				if (BCnFinancialApprovalAuthorizationState.NONE.equals(financialApprovalAuthorizationRankingGroupEO.getAuthorizationState())) {
					lastGroupApproved = true;
				}
				firstGroup = false;
			}

			if (lastGroupApproved) {
				lastGroupApproved = false;

				financialApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.PENDING);
				financialApprovalAuthorizationRankingGroupEO.setValidationStartedAt(currentDate);
				financialApprovalAuthorizationCollection.forEach(e -> e.setAuthorizationState(BCnFinancialApprovalAuthorizationState.PENDING));
				financialApprovalNotificationService.notifyFinancialApprovalValidation(financialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationRankingGroupId());
				break;
			}

			if (!BCnFinancialApprovalAuthorizationState.PENDING.equals(financialApprovalAuthorizationRankingGroupEO.getAuthorizationState())) {
				continue;
			}

			boolean anyRejected = financialApprovalAuthorizationCollection.stream()
					.anyMatch(e -> BCnFinancialApprovalAuthorizationType.VALIDATION.equals(e.getAuthorizationType())
							&& BCnFinancialApprovalAuthorizationState.REFUSED.equals(e.getAuthorizationState()));

			if (anyRejected) {
				financialApprovalAuthorizationCollection.stream()
						.filter(e -> BCnFinancialApprovalAuthorizationState.PENDING.equals(e.getAuthorizationState()))
						.forEach(e -> e.setAuthorizationState(BCnFinancialApprovalAuthorizationState.NONE));
				financialApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.REFUSED);
				financialApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(currentDate);

				updateFinancialApprovalState(aModificationContext, financialApprovalEO, BCnFinancialApprovalState.REJECTED, null, currentDate);

				financialApprovalNotificationService.notifyFinancialApprovalRejected(financialApprovalEO.getFinancialApprovalId());
			}
			else {

				boolean allApproved = true;
				for (BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO : financialApprovalAuthorizationCollection) {

					if (BCnFinancialApprovalAuthorizationType.VALIDATION.equals(financialApprovalAuthorizationEO.getAuthorizationType())
							&& !BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(financialApprovalAuthorizationEO.getAuthorizationState())) {
						allApproved = false;
					}
					else if (BCnFinancialApprovalAuthorizationType.OPINION.equals(financialApprovalAuthorizationEO.getAuthorizationType())
							&& BCnFinancialApprovalAuthorizationState.PENDING.equals(financialApprovalAuthorizationEO.getAuthorizationState())) {
						if (Duration.ofHours(financialApprovalOpinionAuthorizationExpirationInHours)
								.minus(Duration.between(
										financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt().toInstant(),
										currentDate.toInstant()))
								.isNegative()) {
							financialApprovalAuthorizationEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.EXPIRED);
						}
						else {
							allApproved = false;
						}
					}
				}

				if (allApproved) {
					financialApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnFinancialApprovalAuthorizationState.ACCEPTED);
					financialApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(currentDate);
					lastGroupApproved = true;
				}
			}
		}

		if (lastGroupApproved) {
			updateFinancialApprovalState(aModificationContext, financialApprovalEO, BCnFinancialApprovalState.APPROVED, null, currentDate);

			financialApprovalNotificationService.notifyFinancialApprovalApproved(financialApprovalEO.getFinancialApprovalId());

		}
	}

	private void updateFinancialApprovalState(
			BCiDataModificationContext aModificationContext,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnFinancialApprovalState aFinancialApprovalState,
			BCnFinancialApprovalCancellationReason aCancellationReason,
			Date aCurrentDate) {

		BCnFinancialApprovalState originalFinancialApprovalState = aFinancialApprovalEO.getFinancialApprovalState();
		aFinancialApprovalEO.setFinancialApprovalState(aFinancialApprovalState);
		aFinancialApprovalEO.setCancellationReason(aCancellationReason);

		if (!Objects.equals(originalFinancialApprovalState, aFinancialApprovalState)) {
			financialApprovalHelper.insertFinancialApprovalStateHistory(aModificationContext, aFinancialApprovalEO);
		}

		if (aFinancialApprovalEO.getProtocolRequest() != null) {
			protocolRequestHelper.updateProtocolRequestState(aModificationContext, aFinancialApprovalEO.getProtocolRequest(), aCurrentDate);
		}
		else if (aFinancialApprovalEO.getProtocol() != null) {
			protocolHelper.updateProtocolState(aModificationContext, aFinancialApprovalEO.getProtocol(), aCurrentDate);
		}

		externalSystemNotifier.notifyExternalSystem(
				BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE,
				aFinancialApprovalEO.getFinancialApprovalId());
	}

	@Override
	public BCiFinancialApprovalTypeAssignmentResult resolveFinancialApprovalTypeAssignment(
			BCcDataId aFinancialApprovalId,
			Boolean aIsInternational) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		Boolean isInternational;
		Map<BCcFinancialApprovalAuthorizationRuleVersionEO, List<BCcFinancialApprovalAuthorizationRuleRestrictionEO>> ruleAssignmentMap = Collections.emptyMap();
		List<String> unresolvableFinancialApprovalAuthorizationRuleList = new ArrayList<>();
		if (financialApprovalEO.isForcedInternationalValidation()) {
			isInternational = true;
		}
		else {
			ruleAssignmentMap = resolveFinancialApprovalRuleAssignment(financialApprovalEO);

			if (ruleAssignmentMap.isEmpty()) {
				isInternational = false;
			}
			else {
				isInternational = null;
				for (Map.Entry<BCcFinancialApprovalAuthorizationRuleVersionEO, List<BCcFinancialApprovalAuthorizationRuleRestrictionEO>> entry : ruleAssignmentMap.entrySet()) {
					if (entry.getValue() == null || entry.getValue().isEmpty()) {
						isInternational = true;
						break;
					}
					else {
						String ruleText = entry.getValue().stream()
								.map(e -> {
									if (BCnFinancialApprovalAuthorizationRuleOperator.EXCLUDE.equals(e.getOperator())) {
										return BCsLocalizator.getText(
												BCrgPSAFSBundle.CORE_FINANCIALAPPROVAL_EXCEPTRULETEST,
												e.getStringValue());
									}
									else if (BCnFinancialApprovalAuthorizationRuleOperator.INCLUDE.equals(e.getOperator())) {
										return BCsLocalizator.getText(
												BCrgPSAFSBundle.CORE_FINANCIALAPPROVAL_EXCEPTRULETEST1,
												e.getStringValue());
									}
									/* Other operators are not supported */
									return null;
								})
								.filter(Objects::nonNull)
								.collect(Collectors.joining("<br>"));
						BCcFinancialApprovalAuthorizationRuleEO ruleEO = entry.getKey().getFinancialApprovalAuthorizationRule();
						unresolvableFinancialApprovalAuthorizationRuleList.add(ruleEO.getAuthorizationRuleName() + " : <br>" + ruleText);
					}
				}
			}
		}

		Set<BCcDataId> ruleVersionIdSet;
		if (isInternational == null) {
			if (aIsInternational == null) {
				return new BCcFinancialApprovalTypeAssignmentResult(
						null,
						null,
						Collections.emptySet(),
						unresolvableFinancialApprovalAuthorizationRuleList);
			}
			isInternational = aIsInternational;
			if (!isInternational) {
				ruleVersionIdSet = Collections.emptySet();
			}
			else {
				if (ruleAssignmentMap.isEmpty()) {
					throw new IllegalStateException("Rule can not be null!");
				}
				ruleVersionIdSet = ruleAssignmentMap.keySet().stream().map(BCcFinancialApprovalAuthorizationRuleVersionEO::getFinancialApprovalAuthorizationRuleVersionId)
						.collect(Collectors.toSet());
			}
		}
		else {
			if (aIsInternational != null) {
				throw new IllegalStateException("The flag aIsInternational is allowed only if it cannot be determined using stored rules");
			}
			ruleVersionIdSet = ruleAssignmentMap.entrySet().stream()
					.filter(e -> e.getValue() == null || e.getValue().isEmpty())
					.map(Map.Entry::getKey)
					.map(BCcFinancialApprovalAuthorizationRuleVersionEO::getFinancialApprovalAuthorizationRuleVersionId).collect(Collectors.toSet());
		}

		if (!isInternational) {
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = resolveFinancialApprovalTypeVersion(aFinancialApprovalId, false);
			if (financialApprovalTypeVersionEO != null) {
				return new BCcFinancialApprovalTypeAssignmentResult(
						financialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId(),
						false,
						Collections.emptySet(),
						null);
			}
		}
		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = resolveFinancialApprovalTypeVersion(aFinancialApprovalId, true);
		if (financialApprovalTypeVersionEO != null) {
			return new BCcFinancialApprovalTypeAssignmentResult(
					financialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId(),
					isInternational,
					ruleVersionIdSet,
					null);
		}

		return new BCcFinancialApprovalTypeAssignmentResult(null, null, Collections.emptySet(), null);

	}

	private BCcFinancialApprovalTypeVersionEO resolveFinancialApprovalTypeVersion(BCcDataId aFinancialApprovalId, boolean aIsInternational) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		BCcDataId marketId = financialApprovalEO.getMarketId();
		if (aIsInternational) {
			marketId = systemDAO.getInternationalMarket().getMarketId();
		}

		BCnFinancialApprovalTypeCarUtilizationType financialApprovalTypeCarUtilizationType = financialApprovalEO.getCarUtilizationType();
		if (!BCnFinancialApprovalTypeCarUtilizationType.ALL.equals(financialApprovalTypeCarUtilizationType)) {
			BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.findActiveFinancialApprovalType(
					marketId,
					financialApprovalEO.getMandantId(),
					financialApprovalEO.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId(),
					financialApprovalTypeCarUtilizationType);

			if (financialApprovalTypeEO != null) {
				return financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
			}
		}

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.findActiveFinancialApprovalType(
				marketId,
				financialApprovalEO.getMandantId(),
				financialApprovalEO.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId(),
				BCnFinancialApprovalTypeCarUtilizationType.ALL);

		return financialApprovalTypeEO != null ? financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion() : null;
	}

	private Map<BCcFinancialApprovalAuthorizationRuleVersionEO, List<BCcFinancialApprovalAuthorizationRuleRestrictionEO>> resolveFinancialApprovalRuleAssignment(
			BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = aFinancialApprovalEO.getFinancialApprovalCustomerCategory();
		Set<BCnCarUtilizationType> carUtilizationTypeSet = aFinancialApprovalEO.getCarUtilizationType().getCarUtilizationTypeSet();
		Set<BCnFinancialApprovalFinancingType> financingTypeSet = resolveFinancialApprovalFinancingTypeSet(aFinancialApprovalEO.getFinancingType());

		List<BCcFinancialApprovalAuthorizationRuleVersionEO> ruleVersionList = financeDAO.getFinancialApprovalAuthorizationRuleVersionList(
				financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
				financingTypeSet, aFinancialApprovalEO.getMarketId(),
				aFinancialApprovalEO.getMandantId(),
				carUtilizationTypeSet,
				BCnFinancialApprovalAuthorizationRuleState.ACTIVE,
				true);

		Map<BCcFinancialApprovalAuthorizationRuleVersionEO, List<BCcFinancialApprovalAuthorizationRuleRestrictionEO>> resultMap = new HashMap<>();
		for (BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO : ruleVersionList) {

			Pair<Boolean, BCcFinancialApprovalAuthorizationRuleRestrictionEO> versionRestrictionsResult = validateFinancialApprovalRuleRestrictions(
					aFinancialApprovalEO,
					ruleVersionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection());
			if (!Boolean.TRUE.equals(versionRestrictionsResult.getLeft())) {
				continue;
			}

			List<BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> ruleMandantRestrictionList = ruleVersionEO.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMandant().getMandantId(), aFinancialApprovalEO.getMandantId()))
					.filter(e -> carUtilizationTypeSet.contains(e.getCarUtilizationType()))
					.collect(Collectors.toList());

			if (ruleMandantRestrictionList.isEmpty()) {
				throw new IllegalStateException("No mandant restrictione exist!");
			}

			List<Pair<Boolean, BCcFinancialApprovalAuthorizationRuleRestrictionEO>> mandantRestrictionValidationResultList = ruleMandantRestrictionList.stream()
					.map(e -> validateFinancialApprovalRuleRestrictions(
							aFinancialApprovalEO,
							e.getFinancialApprovalAuthorizationRuleRestrictionCollection()))
					.filter(e -> Boolean.TRUE.equals(e.getLeft()))
					.collect(Collectors.toList());

			if (mandantRestrictionValidationResultList.isEmpty()) {
				continue;
			}

			boolean simpleMandantRestrictionExist = mandantRestrictionValidationResultList.stream().anyMatch(e -> e.getRight() == null);
			if (simpleMandantRestrictionExist && versionRestrictionsResult.getRight() == null) {
				resultMap.put(
						ruleVersionEO,
						Stream.of(versionRestrictionsResult.getRight()).filter(Objects::nonNull).collect(Collectors.toList()));
			}
			else {
				List<BCcFinancialApprovalAuthorizationRuleRestrictionEO> unresolvedRuleRestrictionList = Stream.concat(
						mandantRestrictionValidationResultList.stream()
								.map(Pair::getRight),
						Stream.of(versionRestrictionsResult.getRight())).filter(Objects::nonNull).collect(Collectors.toList());
				resultMap.put(
						ruleVersionEO,
						unresolvedRuleRestrictionList);
			}

		}

		return resultMap;
	}

	private Set<BCnFinancialApprovalFinancingType> resolveFinancialApprovalFinancingTypeSet(BCnProtocolFinancingType aFinancialApprovalFinancingType) {
		Set<BCnFinancialApprovalFinancingType> financingTypeSet = new HashSet<>();
		financingTypeSet.add(BCnFinancialApprovalFinancingType.ALL);
		if (BCnProtocolFinancingType.CASH_PROTOCOL.equals(aFinancialApprovalFinancingType)) {
			financingTypeSet.add(BCnFinancialApprovalFinancingType.CASH);
		}
		else if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(aFinancialApprovalFinancingType)) {
			financingTypeSet.add(BCnFinancialApprovalFinancingType.F2M);
		}
		return financingTypeSet;
	}

	private Pair<Boolean, BCcFinancialApprovalAuthorizationRuleRestrictionEO> validateFinancialApprovalRuleRestrictions(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> aRuleRestrictionList) {

		Map<BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup, Set<BCcFinancialApprovalAuthorizationRuleRestrictionEO>> ruleRestrictionGroupMap = new HashMap<>();

		for (BCcFinancialApprovalAuthorizationRuleRestrictionEO ruleRestrictionEO : aRuleRestrictionList) {

			BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup validationGroup = resolveFinancialApprovalAuthorizationRuleRestrictionValidationGroup(
					ruleRestrictionEO.getRestrictionType());

			Set<BCcFinancialApprovalAuthorizationRuleRestrictionEO> restrictionSet = ruleRestrictionGroupMap.computeIfAbsent(
					validationGroup,
					e -> new HashSet<>());
			restrictionSet.add(ruleRestrictionEO);
		}

		BCcFinancialApprovalAuthorizationRuleRestrictionEO unresolvableRuleRestrictionEO = null;
		for (Set<BCcFinancialApprovalAuthorizationRuleRestrictionEO> ruleRestrictionGroup : ruleRestrictionGroupMap.values()) {
			boolean groupSatisfied = false;
			for (BCcFinancialApprovalAuthorizationRuleRestrictionEO ruleRestrictionEO : ruleRestrictionGroup) {
				Boolean restrictionSatisfied = resolveIsRestrictionSatisfied(aFinancialApprovalEO, ruleRestrictionEO);
				if (restrictionSatisfied == null) {
					unresolvableRuleRestrictionEO = ruleRestrictionEO;
					groupSatisfied = true;
				}
				else if (restrictionSatisfied) {
					unresolvableRuleRestrictionEO = null;
					groupSatisfied = true;
					break;
				}
			}
			if (!groupSatisfied) {
				return Pair.of(false, null);
			}
		}
		return Pair.of(true, unresolvableRuleRestrictionEO);
	}

	private Boolean resolveIsRestrictionSatisfied(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aRestrictionEO) {

		BCnFinancialApprovalAuthorizationRuleRestrictionType restrictionType = aRestrictionEO.getRestrictionType();

		Integer intValue = null;
		BigDecimal bigDecimalValue = null;
		Boolean boolValue = null;

		switch (restrictionType) {
		case TOTAL_CAR_COUNT:
			intValue = aFinancialApprovalEO.getTotalCarCount();
			break;
		case MINIMAL_RETENTION:
			intValue = aFinancialApprovalEO.getMinimalRetentionInMonths();
			break;
		case MAXIMAL_MILEAGE:
			intValue = aFinancialApprovalEO.getMaximalMileage();
			break;
		case ICE_CAR_COUNT:
			intValue = aFinancialApprovalEO.getIceCarCount();
			break;
		case LEV_CAR_COUNT:
			intValue = BCsCommonUtils.sumIntegers(aFinancialApprovalEO.getPhevCarCount(), aFinancialApprovalEO.getBevCarCount());
			break;
		case BUYBACK:
			boolValue = !BCnFinancialApprovalBuybackType.NONE.equals(aFinancialApprovalEO.getBuybackType());
			break;
		case GROSS_PROFIT_PER_VEHICLE:
			bigDecimalValue = normalizeCurrencyValue(aFinancialApprovalEO.getGrossProfitPerCar(), aFinancialApprovalEO);
			break;
		case GROSS_PROFIT_RATIO:
			bigDecimalValue = aFinancialApprovalEO.getGrossProfitRatio();
			break;
		case GROSS_PROFIT_GAP:
			bigDecimalValue = normalizeCurrencyValue(aFinancialApprovalEO.getGrossProfitGap(), aFinancialApprovalEO);
			break;
		case CAR_MODEL:
			return null;
		default:
			throw new IllegalStateException("Unexpected value: " + restrictionType);
		}

		BCnFinancialApprovalAuthorizationRuleOperator operator = aRestrictionEO.getOperator();

		if (intValue != null) {
			Integer intRestrictionValue = aRestrictionEO.getIntegerValue();
			if (intRestrictionValue == null) {
				throw new IllegalStateException("Integer value cannot be null for restriction type: " + restrictionType);
			}
			return resolveIsRestrictionSatisfied(intValue, intRestrictionValue, operator);
		}
		if (bigDecimalValue != null) {
			BigDecimal bigDecimalRestrictionValue = aRestrictionEO.getDecimalValue();
			if (bigDecimalRestrictionValue == null) {
				throw new IllegalStateException("Big Decimal value cannot be null for restriction type: " + restrictionType);
			}
			return resolveIsRestrictionSatisfied(bigDecimalValue, bigDecimalRestrictionValue, operator);
		}
		if (boolValue != null) {
			Boolean boolRestrictionValue = aRestrictionEO.getLogicalValue();
			if (boolRestrictionValue == null) {
				throw new IllegalStateException("Logical value cannot be null for restriction type: " + restrictionType);
			}
			return resolveIsRestrictionSatisfied(boolValue, boolRestrictionValue, operator);
		}
		return false;
	}

	private BigDecimal normalizeCurrencyValue(BigDecimal aValue, BCcFinancialApprovalEO aFinancialApprovalEO) {

		if (aValue == null) {
			return null;
		}
		BCcCurrencyEO currencyEO = aFinancialApprovalEO.getCurrency();

		if (BCsObjectUtils.objectsEqual(currencyEO.getIso3Code(), BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE)) {
			return aValue;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcCurrencyEO defaultCurrencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);
		if (defaultCurrencyEO == null || BCsObjectUtils.objectsEqual(currencyEO, defaultCurrencyEO)) {
			return aValue;
		}

		BigDecimal convertedValue = BCsCommonUtils.multiplyBigDecimals(aValue, aFinancialApprovalEO.getExchangeRate().abs(), 2, false);
		return convertedValue;
	}

	private boolean resolveIsRestrictionSatisfied(
			int aValue,
			int aRestrictionValue,
			BCnFinancialApprovalAuthorizationRuleOperator aOperator) {

		switch (aOperator) {
		case EQUALS:
			return aValue == aRestrictionValue;
		case GREATER_THAN:
			return aValue > aRestrictionValue;
		case GREATER_THAN_OR_EQUALS:
			return aValue >= aRestrictionValue;
		case LESS_THAN:
			return aValue < aRestrictionValue;
		case LESS_THAN_OR_EQUALS:
			return aValue <= aRestrictionValue;
		case INCLUDE:
		case EXCLUDE:
			throw new IllegalStateException("Unexpected operator for comparing integers: " + aOperator);
		default:
			throw new IllegalStateException("Unexpected value: " + aOperator);
		}

	}

	private boolean resolveIsRestrictionSatisfied(
			BigDecimal aValue,
			BigDecimal aRestrictionValue,
			BCnFinancialApprovalAuthorizationRuleOperator aOperator) {

		switch (aOperator) {
		case EQUALS:
			return BCsCommonUtils.bigDecimalsEqual(aValue, aRestrictionValue);
		case GREATER_THAN:
			return aValue.compareTo(aRestrictionValue) > 0;
		case GREATER_THAN_OR_EQUALS:
			return aValue.compareTo(aRestrictionValue) >= 0;
		case LESS_THAN:
			return aValue.compareTo(aRestrictionValue) < 0;
		case LESS_THAN_OR_EQUALS:
			return aValue.compareTo(aRestrictionValue) <= 0;
		case INCLUDE:
		case EXCLUDE:
			throw new IllegalStateException("Unexpected operator for comparing big decimals: " + aOperator);
		default:
			throw new IllegalStateException("Unexpected value: " + aOperator);
		}

	}

	private boolean resolveIsRestrictionSatisfied(
			boolean aValue,
			boolean aRestrictionValue,
			BCnFinancialApprovalAuthorizationRuleOperator aOperator) {

		switch (aOperator) {
		case EQUALS:
			return aValue == aRestrictionValue;
		case GREATER_THAN:
		case GREATER_THAN_OR_EQUALS:
		case LESS_THAN:
		case LESS_THAN_OR_EQUALS:
		case INCLUDE:
		case EXCLUDE:
			throw new IllegalStateException("Unexpected operator for comparing logical values: " + aOperator);
		default:
			throw new IllegalStateException("Unexpected value: " + aOperator);
		}

	}

	@Override
	public BCiFinancialApprovalData resolveFinancialApprovalDefaultData(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = null;
		BCcCustomerEO customerEO;
		BCcProfitabilityStudyEO profitabilityStudyEO = null;
		BCcProtocolEO protocolEO = null;
		BCcProtocolRequestEO protocolRequestEO = null;
		BCcCurrencyEO currencyEO = null;

		if (aProfitabilityStudyId != null) {
			profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
			customerEO = profitabilityStudyEO.getProtocol().getCustomer();
			marketMandantEO = profitabilityStudyEO.getProtocol().getMarketMandant();

			protocolEO = profitabilityStudyEO.getProtocol();
			currencyEO = profitabilityStudyEO.getCurrency();
		}
		else if (aProtocolRequestId != null) {
			protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

			protocolEO = protocolRequestEO.getProtocol();
			marketMandantEO = protocolEO.getMarketMandant();
			customerEO = protocolEO.getCustomer();
		}
		else if (aProtocolId != null) {
			protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

			marketMandantEO = protocolEO.getMarketMandant();
			customerEO = protocolEO.getCustomer();
		}
		else if (aCustomerId != null) {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			if (aMandantId != null) {
				marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);
			}
		}
		else {
			throw new IllegalArgumentException("Missing data!");
		}

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = resolveDefaultFinancialApprovalCustomerCategory(customerEO.getCustomerBusinessType());

		if (currencyEO == null) {
			/* HPTASK simon.kohout 05.12.2022 15:50  */
			currencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);
			if (currencyEO == null) {
				currencyEO = customerEO.getMarket().getCurrency();
			}
		}

		if (protocolEO == null) {
			return new BCcFinancialApprovalData(
					customerEO.getCustomerId(),
					null,
					null,
					marketMandantEO != null ? marketMandantEO.getMarketMandantId() : null,
					null,
					null,
					currencyEO.getCurrencyId(),
					false,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					financialApprovalCustomerCategoryEO != null ? financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId() : null,
					null,
					null,
					null,
					BCnFinancialApprovalTypeCarUtilizationType.ALL,
					Collections.emptyList(),
					null,
					null,
					null);
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO;
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO;
		Integer paymentTermLeadTimeInDays;
		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = customerEO.getCurrentCustomerPaymentTerm();
		if (currentCustomerPaymentTermEO != null) {
			paymentTermLeadTimeTypeEO = currentCustomerPaymentTermEO.getPaymentTermLeadTimeType();
			if (currentCustomerPaymentTermEO.getPaymentTermLeadTime() != null) {
				paymentTermLeadTimeEO = currentCustomerPaymentTermEO.getPaymentTermLeadTime();
				paymentTermLeadTimeInDays = null;
			}
			else {
				paymentTermLeadTimeEO = null;
				paymentTermLeadTimeInDays = 0;
			}
		}
		else {
			paymentTermLeadTimeTypeEO = systemDAO.getDefaultPaymentTermLeadTimeType();
			paymentTermLeadTimeEO = null;
			paymentTermLeadTimeInDays = 0;
		}

		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		Pair<BCnFinancialApprovalTypeCarUtilizationType, Integer> carModelsData = resolveFinancialApprovalCarModelsData(
				protocolEO,
				protocolRequestEO,
				profitabilityStudyEO);

		Integer totalCarCount = carModelsData.getRight();
		BCnFinancialApprovalTypeCarUtilizationType carUtilizationType = carModelsData.getLeft();

		Integer bevCarCount = 0;
		Integer phevCarCount = 0;
		//Integer iceCarCount = totalCarCount;

		BCcDataId dealSheetDocumentId = null;
		if (profitabilityStudyEO != null) {
			BCcDocumentEO documentEO = profitabilityStudyEO.getDealSheetDocument();
			dealSheetDocumentId = documentEO != null ? documentEO.getDocumentId() : null;
		}

		return new BCcFinancialApprovalData(
				customerEO.getCustomerId(),
				protocolEO.getProtocolId(),
				protocolRequestEO != null ? protocolRequestEO.getProtocolRequestId() : null,
				marketMandantEO.getMarketMandantId(),
				profitabilityStudyEO != null ? profitabilityStudyEO.getProfitabilityStudyId() : null,
				profitabilityStudyEO != null ? profitabilityStudyEO.getProfitabilityStudyCode() : null,
				currencyEO.getCurrencyId(),
				protocolEO.isConfidential(),
				totalCarCount,
				totalCarCount,
				BCsCommonUtils.coalesce(BCsCommonUtils.calculatePercentage(totalCarCount, bevCarCount), BigDecimal.ZERO),
				bevCarCount,
				BCsCommonUtils.coalesce(BCsCommonUtils.calculatePercentage(totalCarCount, phevCarCount), BigDecimal.ZERO),
				phevCarCount,
				profitabilityStudyEO != null ? profitabilityStudyEO.getEstimatedRbcvPerCarAmount() : null,
				profitabilityStudyEO != null ? profitabilityStudyEO.getEstimatedRbcvPercentage() : null,
				profitabilityStudyEO != null ? profitabilityStudyEO.getTargetedRbcvAmount() : null,
				profitabilityStudyEO != null ? profitabilityStudyEO.getExchangeRate() : null,
				dealSheetDocumentId,
				financialApprovalCustomerCategoryEO != null ? financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId() : null,
				resolveDefaultFinancialApprovalSalesType(protocolTypeEO.getProtocolSalesType()),
				resolveDefaultProtocolFinancingTye(protocolEO.getProtocolFinancingType()),
				resolveDefaultFinancialApprovalBuybackType(protocolTypeEO.getProtocolBuybackType()),
				carUtilizationType,
				resolveDefaultCarSegmentIdList(carUtilizationType),
				paymentTermLeadTimeTypeEO != null ? paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId() : null,
				paymentTermLeadTimeEO != null ? paymentTermLeadTimeEO.getPaymentTermLeadTimeId() : null,
				paymentTermLeadTimeInDays);
	}

	private BCcFinancialApprovalCustomerCategoryEO resolveDefaultFinancialApprovalCustomerCategory(BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO) {
		if (aCustomerBusinessTypeEO == null) {
			return null;
		}

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				aCustomerBusinessTypeEO.getCustomerBusinessTypeId(), null);

		if (financialApprovalCustomerCategoryList.size() == 1) {
			return financialApprovalCustomerCategoryList.get(0);
		}

		return null;
	}

	private BCnFinancialApprovalSalesType resolveDefaultFinancialApprovalSalesType(BCnProtocolSalesType aProtocolSalesType) {
		if (BCnProtocolSalesType.DIRECT.equals(aProtocolSalesType)) {
			return BCnFinancialApprovalSalesType.DIRECT;
		}
		if (BCnProtocolSalesType.CENTRALIZED.equals(aProtocolSalesType)) {
			return BCnFinancialApprovalSalesType.CENTRALIZED;
		}
		return null;
	}

	private BCnProtocolFinancingType resolveDefaultProtocolFinancingTye(BCnProtocolFinancingType aProtocolFinancingType) {
		if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(aProtocolFinancingType) || BCnProtocolFinancingType.CASH_PROTOCOL.equals(
				aProtocolFinancingType)) {
			return aProtocolFinancingType;
		}
		return null;
	}

	private BCnFinancialApprovalBuybackType resolveDefaultFinancialApprovalBuybackType(BCnProtocolBuybackType aProtocolBuybackType) {
		if (BCnProtocolBuybackType.NO_BUYBACK.equals(aProtocolBuybackType)) {
			return BCnFinancialApprovalBuybackType.NONE;
		}
		return null;
	}

	private List<BCcDataId> resolveDefaultCarSegmentIdList(BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financeDAO.getFinancialApprovalCarSegmentList(
				aCarUtilizationType.getCarUtilizationTypeSet(),
				true);

		List<BCcDataId> carSegmentIdList = financialApprovalCarSegmentList.stream()
				.map(BCcFinancialApprovalCarSegmentEO::getFinancialApprovalCarSegmentId)
				.collect(Collectors.toList());
		return carSegmentIdList;
	}

	@Override
	public BCnFinancialApprovalTypeCarUtilizationType resolveDefaultFinancialApprovalTypeCarUtilizationType(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolId != null ? protocolDAO.getProtocol(aProtocolId, LockMode.NONE) : null;
		BCcProtocolRequestEO protocolRequestEO =
				aProtocolRequestId != null ? protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE) : null;
		BCcProfitabilityStudyEO profitabilityStudyEO =
				aProfitabilityStudyId != null ? protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE) : null;

		Pair<BCnFinancialApprovalTypeCarUtilizationType, Integer> carModelsData = resolveFinancialApprovalCarModelsData(
				protocolEO,
				protocolRequestEO,
				profitabilityStudyEO);

		return carModelsData.getLeft();
	}

	private Pair<BCnFinancialApprovalTypeCarUtilizationType, Integer> resolveFinancialApprovalCarModelsData(
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		Integer totalCarCount = 0;
		Set<BCnCarUtilizationType> carUtilizationTypeSet = new HashSet<>();

		if (aProfitabilityStudyEO != null) {
			for (BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO : aProfitabilityStudyEO.getProfitabilityStudyCarModelCollection()) {
				totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, profitabilityStudyCarModelEO.getCarCount());
				appendCarUtilizationTypes(profitabilityStudyCarModelEO.getCarModel(), carUtilizationTypeSet);
			}
		}
		else if (aProtocolRequestEO != null) {

			for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : aProtocolRequestEO.getProtocolRequestCarModelCollection()) {
				BCiProtocolRequestCarModelEffectiveData protocolRequestCarModelEffectiveData = protocolRequestHelper.resolveProtocolRequestCarModelEffectiveData(
						protocolRequestCarModelEO);

				totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, protocolRequestCarModelEffectiveData.getCarCount());

				if (protocolRequestCarModelEffectiveData.getCarModelId() != null) {
					BCcCarModelEO carModelEO = carModelDAO.getCarModel(protocolRequestCarModelEffectiveData.getCarModelId(), LockMode.NONE);
					appendCarUtilizationTypes(carModelEO, carUtilizationTypeSet);
				}
			}
		}
		else if (aProtocolEO != null) {
			for (BCcProtocolCarModelEO protocolCarModelEO : aProtocolEO.getProtocolCarModelCollection()) {
				if (protocolCarModelEO.isDeleted()) {
					continue;
				}

				totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, protocolCarModelEO.getCarCount());
				appendCarUtilizationTypes(protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel(), carUtilizationTypeSet);
			}
		}

		BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;
		if (carUtilizationTypeSet.size() == 1) {
			carUtilizationType = carUtilizationTypeSet.stream().map(BCnFinancialApprovalTypeCarUtilizationType::resolveFinancialApprovalTypeCarUtilizationType)
					.findFirst()
					.orElse(BCnFinancialApprovalTypeCarUtilizationType.ALL);
		}
		else {
			carUtilizationType = BCnFinancialApprovalTypeCarUtilizationType.ALL;

		}

		return Pair.of(carUtilizationType, totalCarCount);
	}

	private void appendCarUtilizationTypes(BCcCarModelEO aCarModelEO, Set<BCnCarUtilizationType> aCarUtilizationTypeSet) {
		aCarModelEO.getCarModelAttributeCollection().stream()
				.filter(carModelAttributeEO -> BCnCarModelAttributeType.UTILIZATION.equals(carModelAttributeEO.getAttributeType()))
				.map(aCarModelAttributeEO -> BCsCommonDaoUtils.resolveCarUtilizationType(
						aCarModelAttributeEO.getValue(),
						aCarModelEO.getCarModelDefinitionType()))
				.filter(Objects::nonNull)
				.findFirst()
				.ifPresent(aCarUtilizationTypeSet::add);
	}

	@Override
	public void generateFinancialApprovalStateHistory(BCiDataModificationContext aModificationContext, BCcDataId aFinancialApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		financialApprovalHelper.insertFinancialApprovalStateHistory(aModificationContext, financialApprovalEO);
	}

	@Override
	public String resolveFinancialApprovalTypeDefaultName(
			BCcDataId aMarketId, BCcDataId aSourceFinancialApprovalTypeId) {
		if (aSourceFinancialApprovalTypeId == null) {
			return null;
		}
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcFinancialApprovalTypeEO sourceFinancialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aSourceFinancialApprovalTypeId,
				LockMode.NONE);

		return sourceFinancialApprovalTypeEO.getFinancialApprovalTypeName() + " " + marketEO.getMarketName();
	}

	@Override
	public void initializeFinancialApprovalTypeTransaction(
			BCcDataId aMarketId,
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aSourceFinancialApprovalTypeId,
			BCcDataId aTransactionId) {

		if (aSourceFinancialApprovalTypeId == null) {
			return;
		}

		if (aFinancialApprovalTypeId != null) {
			throw new IllegalArgumentException("Source approval type can be defined only for new type!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcFinancialApprovalTypeEO sourceFinancialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aSourceFinancialApprovalTypeId,
				LockMode.NONE);
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = sourceFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();

		int sortOrder = 1;

		List<BCcFinancialApprovalTypeAuthorizationEO> financialApprovalTypeAuthorizationList = resolveMarketRelevantFinancialApprovalTypeAuthorizationList(
				marketEO,
				financialApprovalTypeVersionEO,
				false);

		for (BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO : financialApprovalTypeAuthorizationList) {
			BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = new BCcFinancialApprovalTypeAuthorizationTransactionEO();
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeVersion(null);
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeAuthorization(null);
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalAuthorizationGroup(financialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup());
			financialApprovalTypeAuthorizationTransactionEO.setTransaction(transactionEO);
			financialApprovalTypeAuthorizationTransactionEO.setRanking(financialApprovalTypeAuthorizationEO.getRanking());
			financialApprovalTypeAuthorizationTransactionEO.setAuthorizationLevel(financialApprovalTypeAuthorizationEO.getAuthorizationLevel());
			financialApprovalTypeAuthorizationTransactionEO.setAuthorizationType(financialApprovalTypeAuthorizationEO.getAuthorizationType());
			financialApprovalTypeAuthorizationTransactionEO.setBuyback(financialApprovalTypeAuthorizationEO.isBuyback());
			financialApprovalTypeAuthorizationTransactionEO.setF2m(financialApprovalTypeAuthorizationEO.isF2m());
			financialApprovalTypeAuthorizationTransactionEO.setMandatory(financialApprovalTypeAuthorizationEO.isMandatory());
			financialApprovalTypeAuthorizationTransactionEO.setSortOrder(sortOrder++);
			financialApprovalTypeAuthorizationTransactionEO.setDeleted(false);

			financeDAO.insertFinancialApprovalTypeAuthorizationTransaction(financialApprovalTypeAuthorizationTransactionEO);

			BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData sourceAuthorizationRestrictionEffectiveData = resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
					financialApprovalTypeAuthorizationEO,
					marketEO);
			if (sourceAuthorizationRestrictionEffectiveData.getVolumeThreshold() != null
					|| sourceAuthorizationRestrictionEffectiveData.getMarginThreshold() != null) {
				BCcFinancialApprovalTypeAuthorizationRestrictionEO authorizationRestrictionEO = new BCcFinancialApprovalTypeAuthorizationRestrictionEO();
				authorizationRestrictionEO.setMarket(marketEO);
				authorizationRestrictionEO.setVolumeThreshold(sourceAuthorizationRestrictionEffectiveData.getVolumeThreshold());
				authorizationRestrictionEO.setMarginThreshold(sourceAuthorizationRestrictionEffectiveData.getMarginThreshold());
				authorizationRestrictionEO.setFinancialApprovalTypeAuthorizationTransaction(financialApprovalTypeAuthorizationTransactionEO);

				financeDAO.insertFinancialApprovalTypeAuthorizationRestriction(authorizationRestrictionEO);
			}

		}
	}

	private List<BCcFinancialApprovalTypeAuthorizationEO> resolveMarketRelevantFinancialApprovalTypeAuthorizationList(
			BCcMarketEO aMarketEO,
			BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO,
			boolean aMandatoryOnly) {

		List<BCcFinancialApprovalTypeAuthorizationEO> financialApprovalTypeAuthorizationList = aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection().stream()
				.filter(aFinancialApprovalTypeAuthorizationEO -> BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(
						aFinancialApprovalTypeAuthorizationEO.getAuthorizationLevel()))
				.filter(aFinancialApprovalTypeAuthorizationEO -> {

					if (aMandatoryOnly && !aFinancialApprovalTypeAuthorizationEO.isMandatory()) {
						return false;
					}

					Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> marketRestrictionCollection =
							aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection();

					if (marketRestrictionCollection.isEmpty()) {
						return true;
					}

					boolean included = marketRestrictionCollection.stream().map(BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO::isIncluded).findAny().orElse(
							false);
					boolean isValid;
					if (included) {
						isValid = marketRestrictionCollection.stream().anyMatch(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aMarketEO));
					}
					else {
						isValid = marketRestrictionCollection.stream().noneMatch(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aMarketEO));
					}

					return isValid;
				}).collect(Collectors.toList());

		return financialApprovalTypeAuthorizationList;

	}

	@Override
	public BCcDataId createNationalFinancialApprovalType(
			BCiDataModificationContext aModificationContext,
			BCcDataId aMarketId,
			BCcDataId aSourceFinancialApprovalTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcFinancialApprovalTypeEO sourceFinancialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aSourceFinancialApprovalTypeId,
				LockMode.NONE);

		if (!sourceFinancialApprovalTypeEO.getMarket().isInternationalMarket()) {
			throw new IllegalArgumentException("National approval type can be created only from international source!");
		}
		if (marketEO.isInternationalMarket()) {
			throw new IllegalArgumentException("Market must be natioanl!");
		}

		Date currentDate = aModificationContext.getModificationDate();
		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(aMarketId, sourceFinancialApprovalTypeEO.getMandant().getMandant());

		String financialApprovalTypeCode = getBusinessCodeGeneratorProvider().generateFinancialApprovalTypeCode(
				marketMandantEO.getMarketMandantId(),
				BCsDateTimeUtils.createYearOfDate(
						currentDate,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
		String financialApprovalTypeName = resolveFinancialApprovalTypeDefaultName(
				marketEO.getMarketId(),
				aSourceFinancialApprovalTypeId);

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = new BCcFinancialApprovalTypeEO();
		financialApprovalTypeEO.setMarketMandant(marketMandantEO);
		financialApprovalTypeEO.setFinancialApprovalTypeName(financialApprovalTypeName);
		financialApprovalTypeEO.setFinancialApprovalTypeCode(financialApprovalTypeCode);
		financialApprovalTypeEO.setCarUtilizationType(sourceFinancialApprovalTypeEO.getCarUtilizationType());
		financialApprovalTypeEO.setCreatedBy(userEO);
		financialApprovalTypeEO.setCreatedAt(currentDate);
		financialApprovalTypeEO.setChangedBy(userEO);
		financialApprovalTypeEO.setChangedAt(currentDate);

		financeDAO.insertFinancialApprovalType(financialApprovalTypeEO);

		for (BCcFinancialApprovalTypeCustomerCategoryEO sourceFinancialApprovalTypeCustomerCategoryEO : sourceFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection()) {
			BCcFinancialApprovalTypeCustomerCategoryEO financialApprovalTypeCustomerCategoryEO = new BCcFinancialApprovalTypeCustomerCategoryEO();
			financialApprovalTypeCustomerCategoryEO.setFinancialApprovalType(financialApprovalTypeEO);
			financialApprovalTypeCustomerCategoryEO.setFinancialApprovalCustomerCategory(sourceFinancialApprovalTypeCustomerCategoryEO.getFinancialApprovalCustomerCategory());

			financeDAO.insertFinancialApprovalTypeCustomerCategory(financialApprovalTypeCustomerCategoryEO);
		}

		BCcFinancialApprovalTypeVersionEO sourceFinancialApprovalTypeVersionEO = sourceFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = createFinancialApprovalTypeVersion(
				aModificationContext,
				financialApprovalTypeEO,
				sourceFinancialApprovalTypeVersionEO);

		financeDAO.insertFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);

		List<BCcFinancialApprovalTypeAuthorizationEO> financialApprovalTypeAuthorizationList = resolveMarketRelevantFinancialApprovalTypeAuthorizationList(
				marketEO,
				sourceFinancialApprovalTypeVersionEO,
				true);

		for (BCcFinancialApprovalTypeAuthorizationEO sourceFinancialApprovalTypeAuthorizationEO : financialApprovalTypeAuthorizationList) {

			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = copyFinancialApprovalTypeAuthorization(
					financialApprovalTypeVersionEO,
					sourceFinancialApprovalTypeAuthorizationEO);

			BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData sourceAuthorizationRestrictionEffectiveData = resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
					sourceFinancialApprovalTypeAuthorizationEO,
					marketEO);

			if (sourceAuthorizationRestrictionEffectiveData.getVolumeThreshold() != null
					|| sourceAuthorizationRestrictionEffectiveData.getMarginThreshold() != null) {
				BCcFinancialApprovalTypeAuthorizationRestrictionEO authorizationRestrictionEO = new BCcFinancialApprovalTypeAuthorizationRestrictionEO();
				authorizationRestrictionEO.setMarket(marketEO);
				authorizationRestrictionEO.setVolumeThreshold(sourceAuthorizationRestrictionEffectiveData.getVolumeThreshold());
				authorizationRestrictionEO.setMarginThreshold(sourceAuthorizationRestrictionEffectiveData.getMarginThreshold());
				authorizationRestrictionEO.setFinancialApprovalTypeAuthorization(financialApprovalTypeAuthorizationEO);

				financeDAO.insertFinancialApprovalTypeAuthorizationRestriction(authorizationRestrictionEO);
			}
		}

		financialApprovalTypeEO.setCurrentFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);
		return financialApprovalTypeEO.getFinancialApprovalTypeId();
	}

	@Override
	public BCcDataId resolveModifiableFinancialApprovalTypeVersion(
			BCiDataModificationContext aModificationContext, BCcDataId aFinancialApprovalTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aFinancialApprovalTypeId,
				LockMode.NONE);
		BCcFinancialApprovalTypeVersionEO currentFinancialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();

		/* HPTASK simon.kohout 15.07.2022 15:19 I guess we always need a new version for history... */
//		boolean isUsed = financeDAO.resolveIsFinancialApprovalTypeVersionUsed(currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId());
//		if (!isUsed) {
//			return currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId();
//		}

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = createFinancialApprovalTypeVersion(
				aModificationContext,
				financialApprovalTypeEO,
				null);
		financialApprovalTypeVersionEO.setFinancialApprovalTypeState(currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeState());
		for (BCcFinancialApprovalTypeAuthorizationEO sourceFinancialApprovalTypeAuthorizationEO : currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection()) {

			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = copyFinancialApprovalTypeAuthorization(
					financialApprovalTypeVersionEO,
					sourceFinancialApprovalTypeAuthorizationEO);

			for (BCcFinancialApprovalTypeAuthorizationRestrictionEO sourceAuthorizationRestrictionEO : sourceFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationRestrictionCollection()) {
				BCcFinancialApprovalTypeAuthorizationRestrictionEO authorizationRestrictionEO = new BCcFinancialApprovalTypeAuthorizationRestrictionEO();
				authorizationRestrictionEO.setMarket(sourceAuthorizationRestrictionEO.getMarket());
				authorizationRestrictionEO.setVolumeThreshold(sourceAuthorizationRestrictionEO.getVolumeThreshold());
				authorizationRestrictionEO.setMarginThreshold(sourceAuthorizationRestrictionEO.getMarginThreshold());
				authorizationRestrictionEO.setFinancialApprovalTypeAuthorization(financialApprovalTypeAuthorizationEO);

				financeDAO.insertFinancialApprovalTypeAuthorizationRestriction(authorizationRestrictionEO);
			}

			for (BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO sourceMarketRestrictionEO : sourceFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()) {
				BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO marketRestrictionEO = new BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO();
				marketRestrictionEO.setMarket(sourceMarketRestrictionEO.getMarket());
				marketRestrictionEO.setIncluded(sourceMarketRestrictionEO.isIncluded());
				marketRestrictionEO.setFinancialApprovalTypeAuthorization(financialApprovalTypeAuthorizationEO);

				financeDAO.insertFinancialApprovalTypeAuthorizationMarketRestriction(marketRestrictionEO);
			}

		}

		return financialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId();
	}

	private BCcFinancialApprovalTypeVersionEO createFinancialApprovalTypeVersion(
			BCiDataModificationContext aModificationContext,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			BCcFinancialApprovalTypeVersionEO aOriginalFinancialApprovalTypeVersionEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Date currentDate = aModificationContext.getModificationDate();
		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = new BCcFinancialApprovalTypeVersionEO();
		financialApprovalTypeVersionEO.setFinancialApprovalType(aFinancialApprovalTypeEO);
		financialApprovalTypeVersionEO.setOriginalFinancialApprovalTypeVersion(aOriginalFinancialApprovalTypeVersionEO);
		financialApprovalTypeVersionEO.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.ACTIVE);
		financialApprovalTypeVersionEO.setCreatedBy(userEO);
		financialApprovalTypeVersionEO.setCreatedAt(currentDate);
		financialApprovalTypeVersionEO.setChangedBy(userEO);
		financialApprovalTypeVersionEO.setChangedAt(currentDate);

		financeDAO.insertFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);

		return financialApprovalTypeVersionEO;
	}

	private BCcFinancialApprovalTypeAuthorizationEO copyFinancialApprovalTypeAuthorization(
			BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO,
			BCcFinancialApprovalTypeAuthorizationEO aSourceFinancialApprovalTypeAuthorizationEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = new BCcFinancialApprovalTypeAuthorizationEO();
		financialApprovalTypeAuthorizationEO.setFinancialApprovalTypeVersion(aFinancialApprovalTypeVersionEO);
		financialApprovalTypeAuthorizationEO.setFinancialApprovalAuthorizationGroup(aSourceFinancialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup());
		financialApprovalTypeAuthorizationEO.setRanking(aSourceFinancialApprovalTypeAuthorizationEO.getRanking());
		financialApprovalTypeAuthorizationEO.setAuthorizationLevel(aSourceFinancialApprovalTypeAuthorizationEO.getAuthorizationLevel());
		financialApprovalTypeAuthorizationEO.setAuthorizationType(aSourceFinancialApprovalTypeAuthorizationEO.getAuthorizationType());
		financialApprovalTypeAuthorizationEO.setBuyback(aSourceFinancialApprovalTypeAuthorizationEO.isBuyback());
		financialApprovalTypeAuthorizationEO.setF2m(aSourceFinancialApprovalTypeAuthorizationEO.isF2m());
		financialApprovalTypeAuthorizationEO.setMandatory(aSourceFinancialApprovalTypeAuthorizationEO.isMandatory());
		financialApprovalTypeAuthorizationEO.setSortOrder(aSourceFinancialApprovalTypeAuthorizationEO.getSortOrder());

		financeDAO.insertFinancialApprovalTypeAuthorization(financialApprovalTypeAuthorizationEO);

		return financialApprovalTypeAuthorizationEO;
	}

	@Override
	public void validateFinancialApprovalType(BCcDataId aFinancialApprovalTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aFinancialApprovalTypeId,
				LockMode.NONE);

		validateFinancialApprovalTypeOverlapping(financialApprovalTypeEO);

		BCcMarketEO marketEO = financialApprovalTypeEO.getMarket();

		BCcFinancialApprovalTypeVersionEO currentFinancialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		BCcFinancialApprovalTypeVersionEO originalFinancialApprovalTypeVersionEO = currentFinancialApprovalTypeVersionEO.getOriginalFinancialApprovalTypeVersion();
		if (originalFinancialApprovalTypeVersionEO == null) {
			return;
		}

		BCcFinancialApprovalTypeEO originalFinancialApprovalTypeEO = originalFinancialApprovalTypeVersionEO.getFinancialApprovalType();
		if (!originalFinancialApprovalTypeEO.getMarket().isInternationalMarket()) {
			throw new IllegalStateException("Original approval type must be international!");
		}
		if (financialApprovalTypeEO.getMarket().isInternationalMarket()) {
			throw new IllegalStateException("Dependent approval type must be national!");
		}

		if (!BCsObjectUtils.objectsEqual(
				financialApprovalTypeEO.getCarUtilizationType(),
				originalFinancialApprovalTypeEO.getCarUtilizationType())) {
			throw new IllegalStateException(
					"Inconsistent authorization cofiguration [" + financialApprovalTypeEO.getFinancialApprovalTypeId() + "/"
							+ originalFinancialApprovalTypeEO.getFinancialApprovalTypeId() + "]!");
		}

		Set<BCcDataId> originalFinancialApprovalCustomerCategoryIdSet = originalFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection().stream()
				.map(e -> e.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId())
				.collect(Collectors.toSet());
		Set<BCcDataId> financialApprovalCustomerCategoryIdSet = financialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection().stream()
				.map(e -> e.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId())
				.collect(Collectors.toSet());

		if (!CollectionUtils.isEqualCollection(financialApprovalCustomerCategoryIdSet, originalFinancialApprovalCustomerCategoryIdSet)) {
			throw new IllegalStateException(
					"Inconsistent authorization cofiguration [" + financialApprovalTypeEO.getFinancialApprovalTypeId() + "/"
							+ originalFinancialApprovalTypeEO.getFinancialApprovalTypeId() + "]!");
		}

		/* Authorization validation */
		Map<BCcFinancialApprovalAuthorizationGroupEO, BCcFinancialApprovalTypeAuthorizationEO> authorizationMap = currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection()
				.stream().collect(Collectors.toMap(BCcFinancialApprovalTypeAuthorizationEO::getFinancialApprovalAuthorizationGroup, e -> e));

		List<BCcFinancialApprovalTypeAuthorizationEO> financialApprovalTypeAuthorizationList = resolveMarketRelevantFinancialApprovalTypeAuthorizationList(
				marketEO,
				originalFinancialApprovalTypeVersionEO,
				true);
		for (BCcFinancialApprovalTypeAuthorizationEO originalAuthorizationEO : financialApprovalTypeAuthorizationList) {
			BCcFinancialApprovalTypeAuthorizationEO authorizationEO = authorizationMap.remove(originalAuthorizationEO.getFinancialApprovalAuthorizationGroup());
			if (authorizationEO == null) {
				throw new IllegalStateException(
						"Missing mandatory authorization [" + currentFinancialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId() + "/"
								+ originalAuthorizationEO.getFinancialApprovalTypeAuthorizationId() + "]!");
			}

			if (!BCsObjectUtils.objectsEqual(originalAuthorizationEO.getAuthorizationLevel(), authorizationEO.getAuthorizationLevel())
					|| !BCsObjectUtils.objectsEqual(originalAuthorizationEO.getAuthorizationType(), authorizationEO.getAuthorizationType())
					|| !BCsObjectUtils.objectsEqual(originalAuthorizationEO.isBuyback(), authorizationEO.isBuyback())
					|| !BCsObjectUtils.objectsEqual(originalAuthorizationEO.isF2m(), authorizationEO.isF2m())) {
				throw new IllegalStateException(
						"Inconsistent authorization cofiguration [" + authorizationEO.getFinancialApprovalTypeAuthorizationId() + "/"
								+ originalAuthorizationEO.getFinancialApprovalTypeAuthorizationId() + "]!");
			}

			BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData sourceAuthorizationRestrictionEffectiveData = resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
					originalAuthorizationEO,
					marketEO);
			BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData authorizationRestrictionEffectiveData = resolveEffectiveFinancialApprovalTypeAuthorizationRestrictionData(
					authorizationEO,
					marketEO);

			if (!BCsObjectUtils.objectsEqual(
					authorizationRestrictionEffectiveData.getVolumeThreshold(),
					sourceAuthorizationRestrictionEffectiveData.getVolumeThreshold())
					|| !BCsCommonUtils.bigDecimalsEqual(
					authorizationRestrictionEffectiveData.getMarginThreshold(),
					sourceAuthorizationRestrictionEffectiveData.getMarginThreshold())) {
				throw new IllegalStateException(
						"Inconsistent authorization restrictions [" + authorizationEO.getFinancialApprovalTypeAuthorizationId() + "/"
								+ originalAuthorizationEO.getFinancialApprovalTypeAuthorizationId() + "]!");
			}
		}
	}

	private void validateFinancialApprovalTypeOverlapping(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = aFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		if (!BCnFinancialApprovalTypeState.ACTIVE.equals(financialApprovalTypeVersionEO.getFinancialApprovalTypeState())) {
			return;
		}

		BCnFinancialApprovalTypeCarUtilizationType carUtilizationType = aFinancialApprovalTypeEO.getCarUtilizationType();
		Set<BCcDataId> financialApprovalCustomerCategoryIdSet = aFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection().stream()
				.map(BCcFinancialApprovalTypeCustomerCategoryEO::getFinancialApprovalCustomerCategory)
				.map(BCcFinancialApprovalCustomerCategoryEO::getFinancialApprovalCustomerCategoryId)
				.collect(Collectors.toSet());

		List<BCcFinancialApprovalTypeEO> financialApprovalTypeList = financeDAO.getFinancialApprovalTypeList(
				aFinancialApprovalTypeEO.getMarketId(),
				aFinancialApprovalTypeEO.getMandantId(),
				financialApprovalCustomerCategoryIdSet,
				carUtilizationType,
				null,
				BCnFinancialApprovalTypeState.ACTIVE);

		if (financialApprovalTypeList.size() > 1
				|| (financialApprovalTypeList.size() == 1 && !financialApprovalTypeList.get(0).equals(aFinancialApprovalTypeEO))) {

			String overlappingTypes = financialApprovalTypeList.stream().filter(e -> !BCsObjectUtils.objectsEqual(
					e,
					aFinancialApprovalTypeEO)).map(BCcFinancialApprovalTypeEO::getFinancialApprovalTypeName).collect(Collectors.joining(","));

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FINANCIALAPPROVAL_CORE_FINANCIALAPPROVALTYPECOLISION,
							overlappingTypes),
					BCnMessageType.ERROR);
		}
	}

	@Override
	public void markFinancialApprovalTypeAsObsolete(BCcDataId aFinancialApprovalTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);
		BCcFinancialApprovalTypeVersionEO currentFinancialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();

		Set<BCcDataId> financialApprovalVersionIdSet = new HashSet<>();
		for (BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO : financialApprovalTypeEO.getFinancialApprovalTypeVersionCollection()) {
			if (BCsObjectUtils.objectsEqual(currentFinancialApprovalTypeVersionEO, financialApprovalTypeVersionEO)) {
				continue;
			}
			financialApprovalTypeVersionEO.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.OBSOLETE);
			financialApprovalVersionIdSet.add(financialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId());
		}
		if (financialApprovalVersionIdSet.isEmpty()) {
			return;
		}

		List<BCcFinancialApprovalTypeVersionEO> financialApprovalTypeVersionList = financeDAO.getFinancialApprovalTypeVersionList(
				financialApprovalVersionIdSet,
				Set.of(BCnFinancialApprovalTypeState.ACTIVE, BCnFinancialApprovalTypeState.INACTIVE));

		financialApprovalTypeVersionList.forEach(e -> e.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.OBSOLETE));
	}

	@Override
	public BCcDataId encodeFinancialApprovalTypeAuthorizationDataId(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId) {

		BCcDataId financialApprovalTypeAuthorizationId = BCsFinanceDaoUtils.encodeFinancialApprovalTypeAuthorizationDataId(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aFinancialApprovalTypeAuthorizationTransactionId);

		return financialApprovalTypeAuthorizationId;
	}

	@Override
	public BCiFinancialApprovalTypeAuthorizationDataId decodeFinancialApprovalTypeAuthorizationDataId(BCcDataId aFinancialApprovalTypeAuthorizationId) {
		BCcFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId = BCsFinanceDaoUtils.decodeFinancialApprovalTypeAuthorizationDataId(
				aFinancialApprovalTypeAuthorizationId,
				BCcFinancialApprovalTypeAuthorizationDataId::new);
		return financialApprovalTypeAuthorizationDataId;

	}

	@Override
	public List<BCiFinancialApprovalRuleOverlappingRestriction> validateFinancialApprovalAuthorizationRuleOverlapping(BCcDataId aFinancialApprovalAuthorizationRuleId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalAuthorizationRuleEO ruleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId,
				LockMode.NONE);
		BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO = ruleEO.getCurrentFinancialApprovalAuthorizationRuleVersion();

		if (!BCnFinancialApprovalAuthorizationRuleState.ACTIVE.equals(ruleVersionEO.getAuthorizationRuleState())) {
			return Collections.emptyList();
		}

		List<BCcDataId> marketList = ruleVersionEO.getFinancialApprovalAuthorizationRuleMarketRestrictionCollection().stream()
				.map(BCiMarketDependentEO::getMarketId).collect(Collectors.toList());

		Set<BCcDataId> passengerMandantIdSet = new HashSet<>();
		Set<BCcDataId> commercialMandantIdSet = new HashSet<>();
		Map<Pair<BCnCarUtilizationType, BCnMandant>, Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionEO>> mandantRuleRestrictionMap = new HashMap<>();
		for (BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO ruleMandantRestrictionEO : ruleVersionEO.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection()) {
			BCnCarUtilizationType carUtilizationType = ruleMandantRestrictionEO.getCarUtilizationType();
			if (BCnCarUtilizationType.PASSENGER_CAR.equals(carUtilizationType)) {
				passengerMandantIdSet.add(ruleMandantRestrictionEO.getMandant().getMandantId());
			}
			else if (BCnCarUtilizationType.COMMERCIAL_CAR.equals(carUtilizationType)) {
				commercialMandantIdSet.add(ruleMandantRestrictionEO.getMandant().getMandantId());
			}
			Pair<BCnCarUtilizationType, BCnMandant> pair = Pair.of(
					ruleMandantRestrictionEO.getCarUtilizationType(),
					ruleMandantRestrictionEO.getMandant().getMandant());
			Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionEO> restrictionMap = ruleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream()
					.collect(Collectors.toMap(BCcFinancialApprovalAuthorizationRuleRestrictionEO::getRestrictionType, e -> e));
			mandantRuleRestrictionMap.put(pair, restrictionMap);
		}

		List<BCcFinancialApprovalAuthorizationRuleVersionEO> financialApprovalAuthorizationRuleVersionList = financeDAO.getFinancialApprovalAuthorizationRuleVersionList(
				ruleEO.getAuthorizationRuleType(),
				ruleEO.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId(),
				BCnFinancialApprovalFinancingType.ALL.equals(ruleVersionEO.getFinancingType())
						? null
						: Set.of(BCnFinancialApprovalFinancingType.ALL, ruleVersionEO.getFinancingType()),
				marketList,
				passengerMandantIdSet.isEmpty() ? null : passengerMandantIdSet,
				commercialMandantIdSet.isEmpty() ? null : commercialMandantIdSet,
				BCnFinancialApprovalAuthorizationRuleState.ACTIVE,
				true);

		Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionEO> versionRuleRestrictionMap = ruleVersionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream()
				.collect(Collectors.toMap(BCcFinancialApprovalAuthorizationRuleRestrictionEO::getRestrictionType, e -> e));

		Map<Pair<BCnCarUtilizationType, BCnMandant>, List<String>> resultMap = new HashMap<>();
		for (BCcFinancialApprovalAuthorizationRuleVersionEO comparedRuleVersion : financialApprovalAuthorizationRuleVersionList) {
			if (BCsObjectUtils.objectsEqual(ruleEO, comparedRuleVersion.getFinancialApprovalAuthorizationRule())) {
				continue;
			}

			boolean versionRestrictionsOverlaps = resolveAreRuleRestrictionsOverlapping(
					versionRuleRestrictionMap,
					comparedRuleVersion.getFinancialApprovalAuthorizationRuleRestrictionCollection());
			if (!versionRestrictionsOverlaps) {
				continue;
			}

			for (BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO ruleMandantRestrictionEO : comparedRuleVersion.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection()) {

				Pair<BCnCarUtilizationType, BCnMandant> pair = Pair.of(
						ruleMandantRestrictionEO.getCarUtilizationType(),
						ruleMandantRestrictionEO.getMandant().getMandant());

				boolean mandantRestrictionsOverlaps = resolveAreRuleRestrictionsOverlapping(
						mandantRuleRestrictionMap.get(pair),
						ruleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection());
				if (mandantRestrictionsOverlaps) {
					List<String> ruleNameList = resultMap.computeIfAbsent(pair, e -> new ArrayList<>());
					ruleNameList.add(comparedRuleVersion.getFinancialApprovalAuthorizationRule().getAuthorizationRuleName());
				}
			}
		}

		List<BCiFinancialApprovalRuleOverlappingRestriction> resultList = resultMap.entrySet().stream()
				.map(aEntry -> new BCcFinancialApprovalRuleOverlappingRestriction(
						aEntry.getKey().getLeft(),
						aEntry.getKey().getRight(),
						aEntry.getValue()))
				.collect(Collectors.toList());

		return resultList;
	}

	private boolean resolveAreRuleRestrictionsOverlapping(
			Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionEO> aRuleRestrictionMap,
			Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> aRuleRestrictionCollection) {

		if (aRuleRestrictionMap == null) {
			return false;
		}

		if (aRuleRestrictionMap.isEmpty() && aRuleRestrictionCollection.isEmpty()) {
			return true;
		}

		Map<BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup, Boolean> validationGroupExclusivityMap = new HashMap<>();
		for (BCcFinancialApprovalAuthorizationRuleRestrictionEO ruleRestrictionEO : aRuleRestrictionCollection) {
			BCnFinancialApprovalAuthorizationRuleRestrictionType restrictionType = ruleRestrictionEO.getRestrictionType();

			BCcFinancialApprovalAuthorizationRuleRestrictionEO comparedRuleRestrictionEO = aRuleRestrictionMap.get(restrictionType);
			if (comparedRuleRestrictionEO == null) {
				return true;
			}

			BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup validationGroup = resolveFinancialApprovalAuthorizationRuleRestrictionValidationGroup(
					restrictionType);
			boolean isGroupExclusive = validationGroupExclusivityMap.computeIfAbsent(validationGroup, e -> true);
			if (isGroupExclusive) {
				boolean exclusive = resolveAreRuleRestrictionsExclusive(ruleRestrictionEO, comparedRuleRestrictionEO);
				validationGroupExclusivityMap.put(validationGroup, exclusive);
			}

		}

		boolean exclusiveGroupNotExist = validationGroupExclusivityMap.values().stream().noneMatch(e -> e);
		return exclusiveGroupNotExist;
	}

	private boolean resolveAreRuleRestrictionsExclusive(
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aRestrictionEO,
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aOtherRestrictionEO) {

		if (!BCsObjectUtils.objectsEqual(aRestrictionEO.getRestrictionType(), aOtherRestrictionEO.getRestrictionType())) {
			return true;
		}

		Comparable<?> value = aRestrictionEO.getEffectiveValue();
		Comparable<?> otherValue = aOtherRestrictionEO.getEffectiveValue();

		if (BCsObjectUtils.objectsEqual(aRestrictionEO.getOperator(), aOtherRestrictionEO.getOperator())) {
			if (!BCnFinancialApprovalAuthorizationRuleOperator.EQUALS.equals(aRestrictionEO.getOperator())) {
				return false;
			}
			return !BCsObjectUtils.objectsEqual(aRestrictionEO.getEffectiveValue(), aOtherRestrictionEO.getEffectiveValue());
		}

		if (value == null || otherValue == null || !BCsObjectUtils.objectsEqual(value.getClass(), otherValue.getClass())) {
			return false;
		}

		if (Integer.class.equals(value.getClass())) {
			boolean exclusive = resolveAreRuleNumberRestrictionsExclusive(
					aRestrictionEO.getIntegerValue(),
					aOtherRestrictionEO.getIntegerValue(),
					aRestrictionEO.getOperator(),
					aOtherRestrictionEO.getOperator());

			return exclusive;
		}
		else if (BigDecimal.class.equals(value.getClass())) {
			boolean exclusive = resolveAreRuleNumberRestrictionsExclusive(
					aRestrictionEO.getDecimalValue(),
					aOtherRestrictionEO.getDecimalValue(),
					aRestrictionEO.getOperator(),
					aOtherRestrictionEO.getOperator());

			return exclusive;
		}

		return false;
	}

	private <T extends Comparable<T>> boolean resolveAreRuleNumberRestrictionsExclusive(
			T aValue,
			T aOtherValue,
			BCnFinancialApprovalAuthorizationRuleOperator aOperator,
			BCnFinancialApprovalAuthorizationRuleOperator aOtherOperator) {

		if (aValue == null || aOperator == null) {
			return false;
		}

		if (BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN_OR_EQUALS.equals(aOperator)) {
			if (BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) <= 0;
			}
			if (BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN_OR_EQUALS.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) < 0;
			}
		}
		else if (BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN.equals(aOperator)) {
			if (BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN.equals(aOtherOperator)
					|| BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN_OR_EQUALS.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) <= 0;
			}
		}
		else if (BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN_OR_EQUALS.equals(aOperator)) {
			if (BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) >= 0;
			}
			if (BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN_OR_EQUALS.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) > 0;
			}
		}
		else if (BCnFinancialApprovalAuthorizationRuleOperator.GREATER_THAN.equals(aOperator)) {
			if (BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN.equals(aOtherOperator)
					|| BCnFinancialApprovalAuthorizationRuleOperator.LESS_THAN_OR_EQUALS.equals(aOtherOperator)) {
				return aValue.compareTo(aOtherValue) >= 0;
			}
		}

		return false;
	}

	@Override
	public BCcDataId resolveModifiableFinancialApprovalRuleVersion(
			BCiDataModificationContext aModificationContext,
			BCcDataId aFinancialApprovalRuleId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalAuthorizationRuleEO sourceRuleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aFinancialApprovalRuleId,
				LockMode.NONE);

		BCcFinancialApprovalAuthorizationRuleVersionEO sourceRuleVersionEO = sourceRuleEO.getCurrentFinancialApprovalAuthorizationRuleVersion();

		BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO = createFinancialApprovalAuthorizationRuleVersion(
				aModificationContext,
				sourceRuleEO,
				sourceRuleVersionEO);

		for (BCcFinancialApprovalAuthorizationRuleRestrictionEO sourceRuleRestrictionEO : sourceRuleVersionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection()) {
			createFinancialApprovalAuthorizationRuleRestriction(
					sourceRuleRestrictionEO,
					ruleVersionEO,
					null);
		}

		for (BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO sourceMandantRestrictionEO : sourceRuleVersionEO.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection()) {
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO mandantRestrictionEO = new BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO();
			mandantRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(ruleVersionEO);
			mandantRestrictionEO.setMandant(sourceMandantRestrictionEO.getMandant());
			mandantRestrictionEO.setCarUtilizationType(sourceMandantRestrictionEO.getCarUtilizationType());

			financeDAO.insertFinancialApprovalAuthorizationRuleMandantRestriction(mandantRestrictionEO);

			for (BCcFinancialApprovalAuthorizationRuleRestrictionEO sourceRuleRestrictionEO : sourceMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection()) {
				createFinancialApprovalAuthorizationRuleRestriction(
						sourceRuleRestrictionEO,
						null,
						mandantRestrictionEO);
			}
		}

		for (BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO sourceMarketRestrictionEO : sourceRuleVersionEO.getFinancialApprovalAuthorizationRuleMarketRestrictionCollection()) {
			BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO marketRestrictionEO = new BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO();
			marketRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(ruleVersionEO);
			marketRestrictionEO.setMarket(sourceMarketRestrictionEO.getMarket());

			financeDAO.insertFinancialApprovalAuthorizationRuleMarketRestriction(marketRestrictionEO);
		}

		return ruleVersionEO.getFinancialApprovalAuthorizationRuleVersionId();
	}

	private BCcFinancialApprovalAuthorizationRuleVersionEO createFinancialApprovalAuthorizationRuleVersion(
			BCiDataModificationContext aModificationContext,
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO,
			BCcFinancialApprovalAuthorizationRuleVersionEO aSourceFinancialApprovalAuthorizationRuleVersionEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Date currentDate = aModificationContext.getModificationDate();
		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersionEO = new BCcFinancialApprovalAuthorizationRuleVersionEO();
		financialApprovalAuthorizationRuleVersionEO.setFinancialApprovalAuthorizationRule(aFinancialApprovalAuthorizationRuleEO);
		financialApprovalAuthorizationRuleVersionEO.setAuthorizationRuleState(aSourceFinancialApprovalAuthorizationRuleVersionEO.getAuthorizationRuleState());
		financialApprovalAuthorizationRuleVersionEO.setFinancingType(aSourceFinancialApprovalAuthorizationRuleVersionEO.getFinancingType());
		financialApprovalAuthorizationRuleVersionEO.setDescription(aSourceFinancialApprovalAuthorizationRuleVersionEO.getDescription());
		financialApprovalAuthorizationRuleVersionEO.setCreatedBy(userEO);
		financialApprovalAuthorizationRuleVersionEO.setCreatedAt(currentDate);
		financialApprovalAuthorizationRuleVersionEO.setChangedBy(userEO);
		financialApprovalAuthorizationRuleVersionEO.setChangedAt(currentDate);

		financeDAO.insertFinancialApprovalAuthorizationRuleVersion(financialApprovalAuthorizationRuleVersionEO);

		return financialApprovalAuthorizationRuleVersionEO;
	}

	private BCcFinancialApprovalAuthorizationRuleRestrictionEO createFinancialApprovalAuthorizationRuleRestriction(
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aSourceRuleRestrictionEO,
			BCcFinancialApprovalAuthorizationRuleVersionEO aRuleVersionEO,
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aMandantRestrictionEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationRuleRestrictionEO ruleRestrictionEO = new BCcFinancialApprovalAuthorizationRuleRestrictionEO();
		ruleRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);
		ruleRestrictionEO.setFinancialApprovalAuthorizationRuleMandantRestriction(aMandantRestrictionEO);
		ruleRestrictionEO.setRestrictionType(aSourceRuleRestrictionEO.getRestrictionType());
		ruleRestrictionEO.setOperator(aSourceRuleRestrictionEO.getOperator());
		ruleRestrictionEO.setIntegerValue(aSourceRuleRestrictionEO.getIntegerValue());
		ruleRestrictionEO.setDecimalValue(aSourceRuleRestrictionEO.getDecimalValue());
		ruleRestrictionEO.setStringValue(aSourceRuleRestrictionEO.getStringValue());
		ruleRestrictionEO.setLogicalValue(aSourceRuleRestrictionEO.getLogicalValue());

		financeDAO.insertFinancialApprovalAuthorizationRuleRestriction(ruleRestrictionEO);

		return ruleRestrictionEO;
	}

	private BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup resolveFinancialApprovalAuthorizationRuleRestrictionValidationGroup(
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

		if (BCnFinancialApprovalAuthorizationRuleRestrictionType.MINIMAL_RETENTION.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.MAXIMAL_MILEAGE.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.ICE_CAR_COUNT.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.LEV_CAR_COUNT.equals(aRestrictionType)) {
			return BCnFinancialApprovalAuthorizationRuleRestrictionValidationGroup.VOLUME;
		}
		if (BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP.equals(aRestrictionType)) {
			return BCnFinancialApprovalAuthorizationRuleRestrictionValidationGroup.GROSS_PROFIT;
		}
		return aRestrictionType;
	}

	private static final class BCcFinancialApprovalTypeAssignmentResult implements BCiFinancialApprovalTypeAssignmentResult {

		private final BCcDataId financialApprovalTypeVersionId;
		private final Boolean isInternational;
		private final Set<BCcDataId> financialApprovalAuthorizationRuleIdSet;
		private final List<String> unresolvableFinancialApprovalAuthorizationRuleList;

		BCcFinancialApprovalTypeAssignmentResult(
				BCcDataId aFinancialApprovalTypeVersionId,
				Boolean aIsInternational,
				Set<BCcDataId> aFinancialApprovalAuthorizationRuleIdSet,
				List<String> aUnresolvableFinancialApprovalAuthorizationRuleList) {
			financialApprovalTypeVersionId = aFinancialApprovalTypeVersionId;
			isInternational = aIsInternational;
			financialApprovalAuthorizationRuleIdSet = aFinancialApprovalAuthorizationRuleIdSet;
			unresolvableFinancialApprovalAuthorizationRuleList = aUnresolvableFinancialApprovalAuthorizationRuleList;
		}

		@Override
		public BCcDataId getFinancialApprovalTypeVersionId() {
			return financialApprovalTypeVersionId;
		}

		@Override
		public Boolean getInternational() {
			return isInternational;
		}

		@Override
		public Set<BCcDataId> getFinancialApprovalAuthorizationRuleIdSet() {
			return financialApprovalAuthorizationRuleIdSet;
		}

		@Override
		public List<String> getUnresolvableFinancialApprovalAuthorizationRuleList() {
			return unresolvableFinancialApprovalAuthorizationRuleList;
		}
	}

	private static final class BCcFinancialApprovalTypeAuthorizationDataId implements BCiFinancialApprovalTypeAuthorizationDataId {

		private final BCcDataId financialApprovalTypeAuthorizationId;

		private final BCcDataId financialApprovalTypeId;

		private final BCcDataId financialApprovalTypeAuthorizationTransactionId;

		private BCcFinancialApprovalTypeAuthorizationDataId(
				BCcDataId aFinancialApprovalTypeId,
				BCcDataId aFinancialApprovalTypeAuthorizationId,
				BCcDataId aFinancialApprovalTypeAuthorizationTransactionId) {
			financialApprovalTypeAuthorizationId = aFinancialApprovalTypeAuthorizationId;
			financialApprovalTypeId = aFinancialApprovalTypeId;
			financialApprovalTypeAuthorizationTransactionId = aFinancialApprovalTypeAuthorizationTransactionId;
		}

		@Override
		public boolean isCompositeId() {
			return financialApprovalTypeAuthorizationId == null;
		}

		@Override
		public BCcDataId getFinancialApprovalTypeAuthorizationId() {
			return financialApprovalTypeAuthorizationId;
		}

		@Override
		public BCcDataId getFinancialApprovalTypeId() {
			return financialApprovalTypeId;
		}

		@Override
		public BCcDataId getFinancialApprovalTypeAuthorizationTransactionId() {
			return financialApprovalTypeAuthorizationTransactionId;
		}
	}

	private static final class BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData {
		private final Integer volumeThreshold;
		private final BigDecimal marginThreshold;

		private BCcFinancialApprovalTypeAuthorizationRestrictionEffectiveData(Integer aVolumeThreshold, BigDecimal aMarginThreshold) {
			volumeThreshold = aVolumeThreshold;
			marginThreshold = aMarginThreshold;
		}

		public Integer getVolumeThreshold() {
			return volumeThreshold;
		}

		public BigDecimal getMarginThreshold() {
			return marginThreshold;
		}
	}

	private static final class BCcFinancialApprovalRuleOverlappingRestriction implements BCiFinancialApprovalRuleOverlappingRestriction {
		private final BCnCarUtilizationType carUtilizationType;
		private final BCnMandant mandant;
		private final List<String> overlappingRuleNameList;

		private BCcFinancialApprovalRuleOverlappingRestriction(
				BCnCarUtilizationType aCarUtilizationType,
				BCnMandant aMandant, List<String> aOverlappingRuleNameList) {
			carUtilizationType = aCarUtilizationType;
			mandant = aMandant;
			overlappingRuleNameList = aOverlappingRuleNameList;
		}

		@Override
		public BCnCarUtilizationType getCarUtilizationType() {
			return carUtilizationType;
		}

		@Override
		public BCnMandant getMandant() {
			return mandant;
		}

		@Override
		public List<String> getOverlappingRuleNameList() {
			return overlappingRuleNameList;
		}
	}

	private enum BCnFinancialApprovalAuthorizationRuleRestrictionValidationGroup implements
			BCiFinancialApprovalAuthorizationRuleRestrictionValidationGroup {
		VOLUME, GROSS_PROFIT
	}

}