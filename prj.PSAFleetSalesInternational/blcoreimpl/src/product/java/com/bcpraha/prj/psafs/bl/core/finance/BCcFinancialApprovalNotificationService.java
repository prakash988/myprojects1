package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCcgdFinancialApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCigdFinancialApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonNotificationService;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCiCommonLocalizedMailService;
import com.bcpraha.prj.psafs.bl.core.finance.mail.BCiFinancialApprovalNotificationMailService;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalNotificationService}
 * </p>
 * <p>
 * Description: financial approval notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.08.2022 15:39
 */
@Service
public class BCcFinancialApprovalNotificationService
		extends
		BCcCommonNotificationService<BCcFinancialApprovalEO, BCiFinancialApprovalNotificationMailDataOTO, BCiFinancialApprovalNotificationMailService>
		implements BCiFinancialApprovalNotificationService {

	@Autowired
	private BCiFinancialApprovalNotificationMailService financialApprovalNotificationMailService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	protected BCiFinancialApprovalNotificationMailService getMailService() {
		return financialApprovalNotificationMailService;
	}

	@Override
	public void notifyFinancialApprovalCancellation(BCcDataId aFinancialApprovalId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = financialApprovalEO.getMarketMandant();
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		List<BCcUserEO> userList = resolveUserList(
				financialApprovalEO,
				() -> financialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection().stream()
						.flatMap(e -> e.getFinancialApprovalAuthorizationCollection().stream())
						.map(BCcFinancialApprovalAuthorizationEO::getFinancialApprovalAuthorizationGroup).collect(Collectors.toList()));

		sendEmail(
				marketEO,
				financialApprovalEO,
				BCnEmailTemplateType.FINANCIAL_APPROVAL_CANCELLATION,
				userList,
				true);
	}

	@Override
	protected void sendEmail(
			BCcMarketEO aMarketEO,
			BCcFinancialApprovalEO aSourceData,
			BCnEmailTemplateType aEmailTemplateType,
			boolean aSendEmailsInNewTransaction,
			Collection<Pair<String, BCcUserEO>> aUserCollection) {

		BCnEmailTemplateType emailTemplateType = resolveEffectiveEmailTemplateType(aSourceData, aEmailTemplateType);
		super.sendEmail(aMarketEO, aSourceData, emailTemplateType, aSendEmailsInNewTransaction, aUserCollection);
	}

	@Override
	public void notifyFinancialApprovalValidation(BCcDataId aFinancialApprovalAuthorizationRankingGroupId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = financeDAO.getFinancialApprovalAuthorizationRankingGroup(
				aFinancialApprovalAuthorizationRankingGroupId,
				LockMode.NONE);

		BCcFinancialApprovalEO financialApprovalEO = financialApprovalAuthorizationRankingGroupEO.getFinancialApproval();

		BCcMarketMandantEO marketMandantEO = financialApprovalEO.getMarketMandant();
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		List<BCcUserEO> userList = resolveUserList(
				financialApprovalEO,
				() -> financialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream()
						.map(BCcFinancialApprovalAuthorizationEO::getFinancialApprovalAuthorizationGroup)
						.collect(Collectors.toList()));

		BCnEmailTemplateType validationFinancialApprovalEmailType = resolveValidationFinancialApprovalEmailType(
				financialApprovalAuthorizationRankingGroupEO);

		sendEmail(
				marketEO,
				financialApprovalEO,
				validationFinancialApprovalEmailType,
				userList,
				true);

		sendAdditionalNotification(financialApprovalAuthorizationRankingGroupEO, true);
	}

	private BCnEmailTemplateType resolveValidationFinancialApprovalEmailType(
			BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO) {
		BCnFinancialApprovalAuthorizationLevel authorizationLevel = aFinancialApprovalAuthorizationRankingGroupEO.getAuthorizationLevel();

		if (BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(authorizationLevel)) {
			return BCnEmailTemplateType.FINANCIAL_APPROVAL_NATIONAL_VALIDATION;
		}
		else if (BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(authorizationLevel)) {
			return BCnEmailTemplateType.FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION;
		}
		else {
			throw new IllegalStateException(
					"Unsupported financial approval authorization level [" + authorizationLevel + "]!");
		}
	}

	private void sendAdditionalNotification(
			BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO, boolean aSendEmailsInNewTransaction) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApproval();
		BCcMarketEO marketEO = financialApprovalEO.getMarket();

		BCnEmailTemplateType emailTemplateType = resolveEffectiveEmailTemplateType(
				financialApprovalEO,
				BCnEmailTemplateType.FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL);

		Map<String, BCcUserEO> emailMap = resolveAdditionalNotificationEmailMap(aFinancialApprovalAuthorizationRankingGroupEO);

		Map<BCcLanguageEO, BCiCommonLocalizedMailService.BCiTemplateLanguageContext> templateLanguageContextCache = new HashMap<>();
		BCcLanguageEO defaultLanguageEO = resolveDefaultLanguage();
		Map<BCiCommonLocalizedMailService.BCiTemplateLanguageContext, Set<String>> map = emailMap.entrySet().stream()
				.collect(Collectors.groupingBy(
						aEntry -> {
							BCiCommonLocalizedMailService.BCiTemplateLanguageContext templateLanguageContext = resolveTemplateLanguageContext(
									marketEO,
									aEntry.getValue(),
									templateLanguageContextCache,
									defaultLanguageEO,
									emailTemplateType);
							return templateLanguageContext;

						}, Collectors.mapping(Map.Entry::getKey, Collectors.toSet())));

		map.forEach((key, value) -> {
			BCiFinancialApprovalNotificationMailDataOTO financialApprovalNotificationMailDataOTO = resolveNotificationMailDataOTO(
					key,
					financialApprovalEO,
					emailTemplateType,
					value);

			sendEmail(() -> financialApprovalNotificationMailDataOTO, aSendEmailsInNewTransaction);
		});
	}

	private BCnEmailTemplateType resolveEffectiveEmailTemplateType(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnEmailTemplateType aEmailTemplateType) {

		if (!BCnEmailTemplateContext.FINANCIAL_APPROVAL.equals(aEmailTemplateType.getContext())) {
			throw new IllegalArgumentException("Unsupported email context [" + aEmailTemplateType.getContext() + "]!");
		}

		if (!aFinancialApprovalEO.isConfidential()) {
			return aEmailTemplateType;
		}

		BCnEmailTemplateType emailTemplateType = Arrays.stream(BCnEmailTemplateType.values())
				.filter(e -> BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL.equals(e.getContext()))
				.filter(e -> BCsObjectUtils.objectsEqual(
						aEmailTemplateType,
						e.getMainEmailType())).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("No cofidential template type was found!"));

		return emailTemplateType;
	}

	private Map<String, BCcUserEO> resolveAdditionalNotificationEmailMap(BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApproval();

		List<BCcDataId> financialApprovalAuthorizationGroupIdList = aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream()
				.map(aFinancialApprovalAuthorizationEO -> aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup().getFinancialApprovalAuthorizationGroupId())
				.collect(Collectors.toList());

		List<BCcDataId> financialApprovalCarSegmentIdList = financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
				.map(BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment)
				.map(BCcFinancialApprovalCarSegmentEO::getFinancialApprovalCarSegmentId)
				.collect(Collectors.toList());

		BCnFinancialApprovalBuybackType buybackType = financialApprovalEO.getBuybackType();
		boolean isBuyBack = !BCnFinancialApprovalBuybackType.NONE.equals(buybackType);

		BCnProtocolFinancingType financingType = financialApprovalEO.getFinancingType();
		boolean isF2m = !BCnProtocolFinancingType.CASH_PROTOCOL.equals(financingType);

		List<BCcFinancialApprovalEmailNotificationEO> financialApprovalEmailNotificationList = financeDAO.getFinancialApprovalEmailNotificationList(
				financialApprovalEO.getMarketId(),
				financialApprovalEO.getMandantId(),
				financialApprovalEO.getFinancialApprovalCustomerCategory().getDataId(),
				isBuyBack,
				isF2m,
				financialApprovalEO.isConfidential(),
				financialApprovalAuthorizationGroupIdList,
				financialApprovalCarSegmentIdList);

		Set<String> emailSet = financialApprovalEmailNotificationList.stream()
				.map(BCcFinancialApprovalEmailNotificationEO::getEmail)
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());

		List<BCcUserEO> userList = systemDAO.getUserList(null, null, null, false, null, emailSet);

		Map<String, BCcUserEO> emailMap;
		if (!userList.isEmpty()) {
			emailMap = userList.stream()
					.filter(Objects::nonNull)
					.filter(userEO -> userEO.getEmail() != null)
					.collect(Collectors.groupingBy(
							BCcUserEO::getEmail,
							Collectors.collectingAndThen(
									Collectors.toList(),
									aUserList -> {
										if (aUserList.size() == 1) {
											return aUserList.get(0);
										}
										return null;
									})));
		}
		else {
			emailMap = new HashMap<>();
		}

		for (String email : emailSet) {
			emailMap.putIfAbsent(email, null);
		}

		return emailMap;
	}

	@Override
	public void notifyFinancialApprovalApproved(BCcDataId aFinancialApprovalId) {
		notifyFinancialApprovalResult(aFinancialApprovalId, BCnEmailTemplateType.FINANCIAL_APPROVAL_APPROVED);
	}

	@Override
	public void notifyFinancialApprovalRejected(BCcDataId aFinancialApprovalId) {
		notifyFinancialApprovalResult(aFinancialApprovalId, BCnEmailTemplateType.FINANCIAL_APPROVAL_REJECTED);
	}

	private void notifyFinancialApprovalResult(
			BCcDataId aFinancialApprovalId,
			BCnEmailTemplateType aFinancialApprovalEmailType) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		BCcUserEO responsibleUserEO = financialApprovalEO.getResponsibleUser();
		BCcUserEO createdByUserEO = financialApprovalEO.getCreatedBy();

		BCcMarketMandantEO marketMandantEO = financialApprovalEO.getMarketMandant();
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		Set<BCcUserEO> userSet = Stream.of(responsibleUserEO, createdByUserEO).collect(Collectors.toSet());

		sendEmail(marketEO, financialApprovalEO, aFinancialApprovalEmailType, userSet, true);
	}

	@Override
	public void notifyFinancialApprovalRequestCreation(BCcDataId aFinancialApprovalRequestId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aFinancialApprovalRequestId,
				LockMode.NONE);

		BCcFinancialApprovalEO financialApprovalEO = financialApprovalRequestEO.getFinancialApproval();

		BCcMarketMandantEO marketMandantEO = financialApprovalEO.getMarketMandant();
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		List<BCcUserEO> userList = resolveUserList(
				financialApprovalEO,
				() -> financialApprovalRequestEO.getFinancialApprovalRequestAuthorizationGroupCollection().stream()
						.map(BCcFinancialApprovalRequestAuthorizationGroupEO::getFinancialApprovalAuthorizationGroup)
						.collect(Collectors.toList()));

		sendEmail(
				marketEO,
				financialApprovalEO,
				BCnEmailTemplateType.FINANCIAL_APPROVAL_REQUEST_CREATION,
				userList,
				true);
	}

	@Override
	public void notifyPendingFinancialApprovalAuthorization(BCcDataId aFinancialApprovalAuthorizationRankingGroupId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = financeDAO.getFinancialApprovalAuthorizationRankingGroup(
				aFinancialApprovalAuthorizationRankingGroupId,
				LockMode.NONE);
		financialApprovalAuthorizationRankingGroupEO.setNotificationSentAt(BCsDateTimeUtils.createCurrentDate());

		BCcFinancialApprovalEO financialApprovalEO = financialApprovalAuthorizationRankingGroupEO.getFinancialApproval();
		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream()
				.filter(
						financialApprovalAuthorizationEO -> BCnFinancialApprovalAuthorizationState.PENDING.equals(financialApprovalAuthorizationEO.getAuthorizationState()))
				.map(BCcFinancialApprovalAuthorizationEO::getFinancialApprovalAuthorizationGroup)
				.collect(Collectors.toList());

		List<BCcUserEO> userList = resolveUserList(financialApprovalEO, () -> financialApprovalAuthorizationGroupList);

		sendEmail(
				financialApprovalEO.getMarket(),
				financialApprovalEO,
				BCnEmailTemplateType.FINANCIAL_APPROVAL_PENDING_AUTHORIZATION,
				userList,
				false);
	}

	@Override
	protected BCiFinancialApprovalNotificationMailDataOTO resolveNotificationMailDataOTO(
			BCiCommonLocalizedMailService.BCiTemplateLanguageContext aContext,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnEmailTemplateType aEmailTemplateType,
			Set<String> aEmailAddressSet) {

		String emailAddresses = String.join(",", aEmailAddressSet);
		String url = applicationLinkProvider.getFinancialApprovalUrl(aFinancialApprovalEO.getFinancialApprovalId(), false);

		BCigdFinancialApprovalNotificationMailDataOTO financialApprovalNotificationMailDataOTO = new BCcgdFinancialApprovalNotificationMailDataOTO();
		financialApprovalNotificationMailDataOTO.setMarketCode(aContext.getMarketCode());
		financialApprovalNotificationMailDataOTO.setLanguageCode(aContext.getLanguageCode());

		financialApprovalNotificationMailDataOTO.setFinancialApprovalId(aFinancialApprovalEO.getFinancialApprovalId());
		financialApprovalNotificationMailDataOTO.setMarketName(aFinancialApprovalEO.getMarket().getMarketName());
		financialApprovalNotificationMailDataOTO.setMandant(aFinancialApprovalEO.getMandant().getMandant());
		financialApprovalNotificationMailDataOTO.setCustomerName(aFinancialApprovalEO.getCustomer().getCustomerLegalName());
		financialApprovalNotificationMailDataOTO.setUrl(url);
		financialApprovalNotificationMailDataOTO.setBcc(emailAddresses);
		financialApprovalNotificationMailDataOTO.setEmailTemplateType(aEmailTemplateType);

		return financialApprovalNotificationMailDataOTO;
	}

	private List<BCcUserEO> resolveUserList(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			Supplier<List<BCcFinancialApprovalAuthorizationGroupEO>> aListSupplier) {

		List<BCnUserRole> userRoleList = new ArrayList<>();
		List<BCcUserEO> additionalUserList = new ArrayList<>();
		for (BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO : aListSupplier.get()) {
			BCnFinancialApprovalAuthorizationGroupType authorizationGroupType = financialApprovalAuthorizationGroupEO.getAuthorizationGroupType();
			if (BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(authorizationGroupType)) {
				BCcUserRoleDefinitionEO userRoleDefinitionEO = financialApprovalAuthorizationGroupEO.getUserRoleDefinition();
				userRoleList.add(userRoleDefinitionEO.getUserRole());
			}
			else if (BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR.equals(authorizationGroupType)) {
				additionalUserList.add(aFinancialApprovalEO.getCreatedBy());
			}
			else if (!BCnFinancialApprovalAuthorizationGroupType.HISTORICAL.equals(authorizationGroupType)) {
				throw new IllegalStateException("Unsupported authorization group type [" + authorizationGroupType + "]!");
			}
		}

		List<BCcUserEO> finalUserList = null;
		if (!userRoleList.isEmpty()) {
			finalUserList = resolveUserList(
					aFinancialApprovalEO.getMarketMandant(),
					aFinancialApprovalEO.isConfidential(),
					userRoleList);
		}
		if (!additionalUserList.isEmpty()) {
			if (finalUserList == null || finalUserList.isEmpty()) {
				finalUserList = additionalUserList;
			}
			else {
				finalUserList.addAll(additionalUserList);
			}
		}

		return finalUserList == null ? Collections.emptyList() : finalUserList;
	}

	private List<BCcUserEO> resolveUserList(
			BCcMarketMandantEO aMarketMandantEO,
			boolean aIsConfidential,
			List<BCnUserRole> aUserRoleList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcUserEO> userList = systemDAO.getUserList(
				aMarketMandantEO.getMarketId(),
				aMarketMandantEO.getMandantId(),
				null,
				aIsConfidential ? true : null,
				aUserRoleList,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		return userList;
	}
}
