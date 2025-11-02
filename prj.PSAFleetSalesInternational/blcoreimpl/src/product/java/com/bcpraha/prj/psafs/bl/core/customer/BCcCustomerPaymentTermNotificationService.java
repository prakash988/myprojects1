package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPaymentTermApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerPaymentTermApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonNotificationService;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCiCommonLocalizedMailService;
import com.bcpraha.prj.psafs.bl.core.customer.mail.BCiCustomerPaymentTermNotificationMailService;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermNotificationService}
 * </p>
 * <p>
 * Description: Customer payment term notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.06.2023 11:10
 */
@Service
public class BCcCustomerPaymentTermNotificationService extends
		BCcCommonNotificationService<Pair<BCcDataId, BCcCustomerPaymentTermEO>, BCiCustomerPaymentTermApprovalNotificationMailDataOTO, BCiCustomerPaymentTermNotificationMailService>
		implements BCiCustomerPaymentTermNotificationService {

	@Autowired
	private BCiCustomerPaymentTermNotificationMailService customerPaymentTermNotificationMailService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	protected BCiCustomerPaymentTermNotificationMailService getMailService() {
		return customerPaymentTermNotificationMailService;
	}

	@Override
	public void notifyCustomerPaymentTermExpired(BCcDataId aCustomerPaymentTermId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);
		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();

		List<Pair<String, BCcUserEO>> pairList = resolveEmailNotificationRecepientList(
				marketEO.getMarketId(),
				BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_EXPIRATION,
				Collections.emptyList());

		sendEmail(
				marketEO,
				Pair.of(null, customerPaymentTermEO),
				BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_EXPIRATION,
				true,
				pairList);
	}

	@Override
	public void notifyCustomerPaymentTermInvalidVat(BCcDataId aCustomerPaymentTermId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermEO.getCustomerPaymentTermApprovalItem();
		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();

		if (customerPaymentTermApprovalItemEO != null
				&& BCnCustomerPaymentTermApprovalState.RUNNING.equals(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState())) {

			List<BCcUserEO> userList = resolveUserList(
					marketEO.getMarketId(),
					() -> customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection().stream()
							.filter(group -> BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(group.getAuthorizationState()))
							.flatMap(group -> group.getCustomerPaymentTermApprovalAuthorizationCollection().stream()
									.filter(authorization -> BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(authorization.getAuthorizationState())))
							.map(BCcCustomerPaymentTermApprovalAuthorizationEO::getPaymentTermApprovalAuthorizationGroup).collect(Collectors.toList()));

			sendEmail(
					marketEO,
					Pair.of(
							customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalId(),
							customerPaymentTermEO),
					BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT,
					userList,
					true);
		}
		else {
			List<Pair<String, BCcUserEO>> pairList = resolveEmailNotificationRecepientList(
					marketEO.getMarketId(),
					BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_INVALID_VAT,
					Collections.emptyList());

			sendEmail(
					marketEO,
					Pair.of(null, customerPaymentTermEO),
					BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_INVALID_VAT,
					true,
					pairList);
		}
	}

	@Override
	public void notifyCustomerPaymentTermApprovalCreated(BCcDataId aCustomerPaymentTermApprovalItemId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalItem(
				aCustomerPaymentTermApprovalItemId,
				LockMode.NONE);

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();

		List<Pair<String, BCcUserEO>> pairList = resolveEmailNotificationRecepientList(
				marketEO.getMarketId(),
				BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION,
				Collections.emptyList());

		sendEmail(
				marketEO,
				Pair.of(
						customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalId(),
						customerPaymentTermEO),
				BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION,
				true,
				pairList);
	}

	@Override
	public void notifyCustomerPaymentTermApprovalValidation(BCcDataId aCustomerPaymentTermApprovalAuthorizationRankingGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO =
				customerDAO.getCustomerPaymentTermApprovalAuthorizationRankingGroup(
						aCustomerPaymentTermApprovalAuthorizationRankingGroupId,
						LockMode.NONE);

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalItem();
		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();

		List<BCcUserEO> userList = resolveUserList(
				marketEO.getMarketId(),
				() -> customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalAuthorizationCollection()
						.stream()
						.map(BCcCustomerPaymentTermApprovalAuthorizationEO::getPaymentTermApprovalAuthorizationGroup)
						.collect(Collectors.toList()));

		sendEmail(
				marketEO,
				Pair.of(
						customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalId(),
						customerPaymentTermEO),
				BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION,
				userList,
				true
		);
	}

	@Override
	public void notifyCustomerPaymentTermApprovalCancelled(BCcDataId aCustomerPaymentTermApprovalItemId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalItem(
				aCustomerPaymentTermApprovalItemId,
				LockMode.NONE);

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();

		List<BCcUserEO> userList = resolveUserList(
				marketEO.getMarketId(),
				() -> customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection().stream()
						.flatMap(e -> e.getCustomerPaymentTermApprovalAuthorizationCollection().stream())
						.map(BCcCustomerPaymentTermApprovalAuthorizationEO::getPaymentTermApprovalAuthorizationGroup).collect(Collectors.toList()));

		List<Pair<String, BCcUserEO>> pairList = resolveEmailNotificationRecepientList(
				marketEO.getMarketId(),
				BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION,
				userList);

		sendEmail(
				marketEO,
				Pair.of(
						customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalId(),
						customerPaymentTermEO),
				BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION,
				true,
				pairList);
	}

	@Override
	public void notifyCustomerPaymentTermApprovalApproved(BCcDataId aCustomerPaymentTermApprovalItemId) {
		notifyOnlyCreator(aCustomerPaymentTermApprovalItemId, BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED);
	}

	@Override
	public void notifyCustomerPaymentTermApprovalRejected(BCcDataId aCustomerPaymentTermApprovalItemId) {
		notifyOnlyCreator(aCustomerPaymentTermApprovalItemId, BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED);
	}

	private void notifyOnlyCreator(BCcDataId aCustomerPaymentTermApprovalItemId, BCnEmailTemplateType aEmailTemplateType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalItem(
				aCustomerPaymentTermApprovalItemId,
				LockMode.NONE);

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();

		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval();

		Set<BCcUserEO> userSet = new HashSet<>();

		if (customerPaymentTermApprovalEO.getCreateUserId() != null) {
			BCcUserEO userEO = systemDAO.getUser(customerPaymentTermApprovalEO.getCreateUserId(), LockMode.NONE);
			userSet.add(userEO);
		}

		userSet.add(customerPaymentTermEO.getCreatedBy());

		BCcMarketEO marketEO = customerPaymentTermEO.getMarket();
		sendEmail(
				marketEO,
				Pair.of(customerPaymentTermApprovalEO.getCustomerPaymentTermApprovalId(), customerPaymentTermEO),
				aEmailTemplateType,
				userSet,
				true
		);
	}

	private List<BCcUserEO> resolveUserList(
			BCcDataId aMarketId,
			Supplier<List<BCcPaymentTermApprovalAuthorizationGroupEO>> aListSupplier) {

		List<BCnUserRole> userRoleList = aListSupplier.get().stream()
				.map(paymentTermApprovalAuthorizationGroupEO -> paymentTermApprovalAuthorizationGroupEO.getUserRoleDefinition().getUserRole())
				.collect(Collectors.toList());

		List<BCcUserEO> finalUserList = Collections.emptyList();
		if (!userRoleList.isEmpty()) {
			finalUserList = resolveUserList(aMarketId, userRoleList);
		}

		return finalUserList;
	}

	private List<BCcUserEO> resolveUserList(BCcDataId aMarketId, List<BCnUserRole> aUserRoleList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> userList = systemDAO.getUserList(
				aMarketId,
				null,
				null,
				null,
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

	@Override
	protected BCiCustomerPaymentTermApprovalNotificationMailDataOTO resolveNotificationMailDataOTO(
			BCiCommonLocalizedMailService.BCiTemplateLanguageContext aContext,
			Pair<BCcDataId, BCcCustomerPaymentTermEO> aPair,
			BCnEmailTemplateType aEmailTemplateType,
			Set<String> aEmailAddressSet) {

		BCcDataId customerPaymentTermApprovalId = aPair.getKey();
		BCcCustomerPaymentTermEO customerPaymentTermEO = aPair.getValue();

		String emailAddresses = String.join(",", aEmailAddressSet);

		String url;
		BCiResourceKey urlTextBCcResourceKey;
		if (customerPaymentTermApprovalId != null) {
			url = applicationLinkProvider.getCustomerPaymentTermApprovalUrl(
					customerPaymentTermApprovalId,
					false);
			urlTextBCcResourceKey = BCrgPSAFSBundle.CUSTOMERPAYMENTTERMNOTIFICATIONSERVICE_CORE_APPLICATIONLINK;
		}
		else {
			url = applicationLinkProvider.getCustomerUrl(
					customerPaymentTermEO.getCustomer().getCustomerId(),
					false);
			urlTextBCcResourceKey = BCrgPSAFSBundle.CUSTOMERPAYMENTTERMNOTIFICATIONSERVICE_CORE_APPLICATIONLINK1;
		}

		BCigdCustomerPaymentTermApprovalNotificationMailDataOTO customerPaymentTermApprovalNotificationMailDataOTO = new BCcgdCustomerPaymentTermApprovalNotificationMailDataOTO();
		customerPaymentTermApprovalNotificationMailDataOTO.setMarketCode(aContext.getMarketCode());
		customerPaymentTermApprovalNotificationMailDataOTO.setLanguageCode(aContext.getLanguageCode());

		customerPaymentTermApprovalNotificationMailDataOTO.setMarketName(customerPaymentTermEO.getMarket().getMarketName());
		customerPaymentTermApprovalNotificationMailDataOTO.setCustomerName(customerPaymentTermEO.getCustomer().getCustomerLegalName());
		customerPaymentTermApprovalNotificationMailDataOTO.setUrl(url);
		customerPaymentTermApprovalNotificationMailDataOTO.setUrlTextResourceKey(urlTextBCcResourceKey);
		customerPaymentTermApprovalNotificationMailDataOTO.setBcc(emailAddresses);
		customerPaymentTermApprovalNotificationMailDataOTO.setEmailTemplateType(aEmailTemplateType);

		return customerPaymentTermApprovalNotificationMailDataOTO;
	}

	private List<Pair<String, BCcUserEO>> resolveEmailNotificationRecepientList(
			BCcDataId aMarketId,
			BCnEmailNotificationEventType aEventType,
			List<BCcUserEO> aAdditionalUserList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcEmailNotificationConfigurationEO> emailNotificationConfigurationList = systemDAO.getEmailNotificationConfigurationList(
				aMarketId,
				aEventType);

		List<Pair<String, BCcUserEO>> pairList = Stream.concat(
						aAdditionalUserList.stream().map(this::resolvePairUserList),
						emailNotificationConfigurationList.stream()
								.map((Function<BCcEmailNotificationConfigurationEO, Pair<String, BCcUserEO>>) aEmailNotificationConfigurationEO -> {
									String email = aEmailNotificationConfigurationEO.getEmail();
									BCcUserEO userEO = aEmailNotificationConfigurationEO.getUser();
									if (email == null && userEO == null) {
										throw new IllegalStateException("Email notification configuration has email and user null, one of them has to be not null!");
									}

									if (email != null && userEO != null) {
										throw new IllegalStateException(
												"Email notification configuration has email and user not null, only one has to be not null!");
									}

									if (email != null) {
										return Pair.of(email, null);
									}
									else {
										return resolvePairUserList(userEO);
									}
								}))
				.filter(Objects::nonNull)
				.filter(e -> e.getKey() != null)
				.filter(distinctByKey(Pair::getKey))
				.collect(Collectors.toList());

		return pairList;
	}

	private <T> Predicate<T> distinctByKey(Function<? super T, ?> aKeyExtractor) {
		Set<Object> seen = new HashSet<>();
		return t -> seen.add(aKeyExtractor.apply(t));
	}
}