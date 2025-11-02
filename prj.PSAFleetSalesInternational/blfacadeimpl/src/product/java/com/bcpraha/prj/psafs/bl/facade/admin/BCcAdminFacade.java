package com.bcpraha.prj.psafs.bl.facade.admin;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.lib.quartz.bl.common.metadata.BCcgdQuartzSecurityMetadata;
import com.bcpraha.lib.quartz.bl.facade.job.BCiQuartzTOResolver;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.BCiProtocolCommercialPolicyBackupProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.report.BCiUserLoginStatisticsReportService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRolePropertiesEO;

/**
 * <p>
 * Title: {@link BCcAdminFacade}
 * </p>
 * <p>
 * Description: Admin Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:15:25
 */
@Service
public class BCcAdminFacade extends BCcCommonFacade implements BCiAdminFacade {

	private static final String USER_ID_PARAM_NAME = "aUserId";
	private static final String CUSTOMER_INTEREST_ID_PARAM_NAME = "aCustomerInterestId";
	private static final String QUARTZ_JOB_ID_PARAM_NAME = "aQuartzJobId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcAdminTOHelper adminTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiUserLoginStatisticsReportService userLoginStatisticsReportService;

	@Autowired
	private BCiProtocolCommercialPolicyBackupProvider protocolCommercialPolicyBackupProvider;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiQuartzTOResolver quartzTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel viewUserBrowsePermissionLevel = adminSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCustomerInterestBrowse = adminSecurityResolver.resolveCustomerInterestListViewingPermissionLevel(sessionUser);

		BCiAdminManagementPermissionOTO adminManagementPermissionOTO = adminTOHelper.fillAdminManagementPermissionOTO(
				new BCcgdAdminManagementPermissionOTO(),
				viewUserBrowsePermissionLevel,
				viewCustomerInterestBrowse);

		return adminManagementPermissionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiUserBrowseViewOTO getUserBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel userListExportPermissionLevel = adminSecurityResolver.resolveUserListExportPermissionLevel(sessionUser);

		List<BCiUserItemOTO> userItemList = systemDAO.getUserItemList(aDataFilter);
		Long userItemCount = systemDAO.getUserItemCount(aDataFilter);

		BCiUserBrowseViewOTO userBrowseViewOTO = adminTOHelper.fillUserBrowseViewOTO(
				new BCcgdUserBrowseViewOTO(),
				userItemList,
				userItemCount,
				userListExportPermissionLevel);

		return userBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiGridConfigurationOTO modifyUserGridConfiguration(BCnUserGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnUserGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> activeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(activeCondition);
		}

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_USER_LIST)
	public String getUserBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createUserBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createUserBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getUserItemList(aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getUserItemCount(aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER, paramName = USER_ID_PARAM_NAME)
	public BCiUserDetailOTO getUserDetail(BCcDataId aUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		// Action permission level
		BCnPermissionLevel userModificationPermissionLevel = adminSecurityResolver.resolveUserModificationPermissionLevel(sessionUser, aUserId);

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();

		List<BCiUserRoleOTO> userRoleList = userRoleCollection.stream()
				.sorted((aUserRoleEO1, aUserRoleEO2) -> {
					BCcMarketEO marketEO1 = aUserRoleEO1.getMarket();
					BCcMarketEO marketEO2 = aUserRoleEO2.getMarket();
					if (marketEO1.isInternationalMarket() && !marketEO2.isInternationalMarket()) {
						return -1;
					}
					else if (marketEO2.isInternationalMarket() && !marketEO1.isInternationalMarket()) {
						return 1;
					}
					return marketEO1.getMarketCode().compareTo(marketEO2.getMarketCode());
				})
				.map(aUserRoleEO -> {
					BCcMarketEO marketEO = aUserRoleEO.getMarket();
					BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();

					String text = resolveUserRoleText(aUserRoleEO);

					List<BCiUserSalesAreaOTO> userSalesAreaList;
					if (userRole.isSalesAreaSupported()) {
						userSalesAreaList = createUserRoleContextStream(aUserRoleEO)
								.filter(aUserRoleContext -> marketEO.equals(aUserRoleContext.getMarket()))
								.filter(aUserRoleContext -> aUserRoleContext.getMandant() != null)
								.sorted(Comparator.comparing(e -> e.getMandant().getMandantCode()))
								.map(e -> {
									List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
											null,
											null,
											e.getMarket().getMarketId(),
											e.getMandant().getMandantId(),
											userRole.getSalesAreaType(),
											null,
											null,
											aUserId,
											null);
									return adminTOHelper.fillUserSalesAreaOTO(
											new BCcgdUserSalesAreaOTO(),
											e.getMandant(),
											e.getUserRolePropertiesEO(),
											salesAreaList);
								}).collect(Collectors.toList());
					}
					else {
						userSalesAreaList = Collections.emptyList();
					}

					List<BCcKamDistrictEO> kamDistrictList;
					boolean kamDistrictSupported = userRole.isKamDistrictSupported();
					if (kamDistrictSupported) {
						kamDistrictList = systemDAO.getKamDistrictList(null, marketEO.getMarketId(), aUserId, null, null, null, null, null);
					}
					else {
						kamDistrictList = Collections.emptyList();
					}

					BCnPermissionLevel isConfidentialDataAccessibleFieldPermissionLevel = adminSecurityResolver.resolveUserIsConfidentialDataAccessibleFieldPermissionLevel(
							sessionUser,
							aUserRoleEO.getUserRoleId());

					return adminTOHelper.fillUserRoleOTO(
							new BCcgdUserRoleOTO(),
							aUserRoleEO,
							text,
							userSalesAreaList,
							kamDistrictSupported,
							kamDistrictList,
							isConfidentialDataAccessibleFieldPermissionLevel);
				}).collect(Collectors.toList());

		BCiUserDetailOTO userDetailOTO = adminTOHelper.fillUserDetailOTO(
				new BCcgdUserDetailOTO(),
				userEO,
				userRoleList,
				userModificationPermissionLevel);

		return userDetailOTO;
	}

	private String resolveUserRoleText(BCcUserRoleEO aUserRoleEO) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCcDataId userId = aUserRoleEO.getUser().getUserId();

		String text = createUserRoleContextStream(aUserRoleEO)
				.map(e -> {
					BCnUserRole userRole = e.getUserRole();
					BCcMarketEO marketEO = e.getMarket();
					BCcMandantEO mandantEO = e.getMandant();

					String restriction = "";
					if (!BCsObjectUtils.objectsEqual(e.getMarket(), aUserRoleEO.getMarket())) {
						restriction += marketEO.getMarketCode();
					}
					if (mandantEO != null) {
						restriction += BCsLocalizator.getText(mandantEO.getMandant().getLocalizationKey());

						if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup())) {
							BCcDealerEO dealerEO = e.getDealer();
							if (dealerEO == null) {
								BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(marketEO.getMarketId(), mandantEO.getMandantId(), userId);
								if (dealerPersonEO != null) {
									dealerEO = dealerPersonEO.getDealer();
								}
							}

							if (dealerEO != null) {
								restriction += " - " + BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber());
							}
						}
					}

					return restriction;
				})
				.filter(StringUtils::isNotEmpty)
				.sorted(Comparator.naturalOrder()).collect(Collectors.joining(","));

		return text;
	}

	private Stream<BCcUserRoleContextData> createUserRoleContextStream(BCcUserRoleEO aUserRoleEO) {

		BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();
		BCcMarketEO marketEO = aUserRoleEO.getMarket();

		Map<Pair<BCcMarketEO, BCcMandantEO>, BCcUserRolePropertiesEO> userRolePropertiesMap = aUserRoleEO.getUserRolePropertiesCollection().stream().
				collect(Collectors.toMap(e -> Pair.of(e.getMarket(), e.getMandant()), e -> e));

		BCcUserRoleContextData primaryContext = new BCcUserRoleContextData(
				userRole,
				marketEO,
				aUserRoleEO.getMandant(),
				aUserRoleEO.getDealer(),
				userRolePropertiesMap.get(Pair.of(marketEO, aUserRoleEO.getMandant())));

		Stream<BCcUserRoleContextData> contextStream = Stream.concat(
						Stream.of(primaryContext),
						aUserRoleEO.getUserRoleMarketRestrictionCollection().stream()
								.flatMap(aUserRoleMarketRestrictionEO -> {

									Collection<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionCollection = aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection();
									if (userRoleMarketMandantRestrictionCollection.isEmpty()) {
										Pair<BCcMarketEO, Object> key = Pair.of(marketEO, null);
										return Stream.of(new BCcUserRoleContextData(userRole, marketEO, null, null, userRolePropertiesMap.get(key)));
									}

									return aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection()
											.stream()
											.map(e -> new BCcUserRoleContextData(
													userRole,
													marketEO,
													e.getMandant(),
													null,
													userRolePropertiesMap.get(Pair.of(marketEO, e.getMandant()))));
								})).distinct()
				.filter(Objects::nonNull);

		return contextStream;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_USER, paramName = "aChangedUserITO.userId")
	@EntityLock(entityClass = BCcUserEO.class, idParamName = "aChangedUserITO.userId")
	public void modifyUser(BCiChangedUserITO aChangedUserITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId userId = aChangedUserITO.getUserId();
		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.PESSIMISTIC_WRITE);

		userEO.setChangeTimestamp(aChangedUserITO.getChangeTimestamp());

		Set<BCcDataId> updatedKamDistrictIdSet = new HashSet<>();
		Set<BCcDataId> updatedSalesAreaIdSet = new HashSet<>();
		boolean changed = updateUserRoles(
				sessionUser,
				userEO,
				aChangedUserITO.getUserRoleList(),
				updatedKamDistrictIdSet,
				updatedSalesAreaIdSet);
		changed = updateValue(aChangedUserITO.getEmail(), userEO.getEffectiveEmail(), userEO::setPreferredEmail, changed);
		changed = updateValue(aChangedUserITO.getPhone(), userEO.getEffectivePhone(), userEO::setPreferredPhone, changed);

		if (changed) {
			userEO.setForceDirty(true);
		}

		if (!updatedKamDistrictIdSet.isEmpty() || !updatedSalesAreaIdSet.isEmpty()) {
			notifyRelatedCustomers(updatedKamDistrictIdSet, updatedSalesAreaIdSet);
		}
	}

	/**
	 * Updates user roles.
	 *
	 * @param aSessionUser session user
	 * @param aUserEO user EO
	 * @param aUserRoleList list contains a required user roles
	 * @param aUpdatedKamDistrictIdSet updated kam district id set
	 */
	private boolean updateUserRoles(
			BCiSessionUser aSessionUser,
			BCcUserEO aUserEO,
			List<BCiUserRoleITO> aUserRoleList,
			Set<BCcDataId> aUpdatedKamDistrictIdSet,
			Set<BCcDataId> aUpdatedSalesAreaIdSet) {

		if (aUserRoleList == null) {
			return false;
		}

		Map<BCcDataId, BCiUserRoleITO> userRoleMap = aUserRoleList.stream()
				.collect(Collectors.toMap(BCiUserRoleITO::getUserRoleId, aUserRoleITO -> aUserRoleITO));

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		if (aUserRoleList.size() != userRoleCollection.size()) {
			throw new IllegalArgumentException("User role list for update is not the same as user role list connected to user!");
		}

		boolean changed = false;
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			BCiUserRoleITO userRoleITO = userRoleMap.get(userRoleEO.getUserRoleId());
			if (userRoleITO == null) {
				throw new IllegalArgumentException("User role list for update is not the same as user role list connected to user!");
			}

			changed = validateAndUpdateValue(
					userRoleITO.isConfidentialDataAccessible(),
					userRoleEO.isConfidentialDataAccessible(),
					/* HPTASK simon.kohout 22.12.2023 9:53 use DB metadata */
					true,
					() -> adminSecurityResolver.resolveUserIsConfidentialDataAccessibleFieldPermissionLevel(
							aSessionUser,
							userRoleEO.getUserRoleId()),
					BCcgFacadeTOMetadata.ADMIN_USER_ROLE_OTO.CONFIDENTIAL_DATA_ACCESSIBLE,
					userRoleEO::setConfidentialDataAccessAllowed,
					changed);

			boolean userSalesAreaChanged = updateUserSalesAreas(userRoleITO, userRoleEO, aUpdatedSalesAreaIdSet);
			boolean userKamDistrictsChanged = updateUserKamDistricts(userRoleITO, userRoleEO, aUpdatedKamDistrictIdSet);

			changed = changed || userSalesAreaChanged || userKamDistrictsChanged;
		}

		return changed;
	}

	private boolean updateUserSalesAreas(
			BCiUserRoleITO aUserRoleITO,
			BCcUserRoleEO aUserRoleEO,
			Set<BCcDataId> aUpdatedSalesAreaIdSet) {

		boolean changed = false;

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = aUserRoleEO.getUser();
		BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();
		BCcMarketEO marketEO = aUserRoleEO.getMarket();
		BCcDataId marketId = marketEO.getMarketId();

		List<BCiUserSalesAreaITO> userSalesAreaList = aUserRoleITO.getSalesAreaList();

		if (!userRole.isSalesAreaSupported()) {
			if (!userSalesAreaList.isEmpty()) {
				throw new IllegalArgumentException("The sales areas are not supported for the user role [" + userRole.getName() + "]!");
			}
			return false;
		}

		Set<BCcDataId> mandantIdSet = aUserRoleEO.getUserRoleMarketRestrictionCollection().stream()
				.filter(aUserRoleMarketRestrictionEO -> marketId.equals(aUserRoleMarketRestrictionEO.getMarket().getMarketId()))
				.flatMap(aUserRoleMarketRestrictionEO -> aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection().stream()
						.map(aUserRoleMarketMandantRestrictionEO -> aUserRoleMarketMandantRestrictionEO.getMandant().getMandantId()))
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());
		Set<BCcDataId> lkamMarketMandantIdSet = new HashSet<>();

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				null,
				null,
				marketId,
				null,
				userRole.getSalesAreaType(),
				null,
				null,
				userEO.getUserId(),
				null);

		for (BCiUserSalesAreaITO userSalesAreaITO : userSalesAreaList) {
			if (!mandantIdSet.remove(userSalesAreaITO.getMandantId())) {
				throw new IllegalArgumentException(
						"The user sales area ITO record is not connected to supported mandants or the mandant was already processed!");
			}
			if (userSalesAreaITO.isLkam()) {
				BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, userSalesAreaITO.getMandantId());
				lkamMarketMandantIdSet.add(marketMandantEO.getMarketMandantId());
			}
			for (BCcDataId salesAreaId : userSalesAreaITO.getSalesAreaIdList()) {
				BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(salesAreaId, LockMode.NONE);

				BCsFacadeValidationUtils.validateMarketContext(marketEO, salesAreaEO);
				if (!BCsObjectUtils.objectsEqual(salesAreaEO.getMandantId(), userSalesAreaITO.getMandantId())) {
					throw new IllegalArgumentException(
							"The sales area [" + salesAreaEO.getSalesAreaName() + "] is not connected to the mandant [" + userSalesAreaITO.getMandantId()
									+ "]!");
				}
				if (!BCsObjectUtils.objectsEqual(salesAreaEO.getSalesAreaType(), userRole.getSalesAreaType())) {
					throw new IllegalArgumentException(
							"The sales area [" + salesAreaEO.getSalesAreaName() + "] has different type as expected [" + userRole.getSalesAreaType()
									+ "]!");
				}

				boolean exists = salesAreaList.remove(salesAreaEO);
				if (!exists) {
					if (salesAreaEO.getResponsibleUser() != null) {
						throw new IllegalArgumentException(
								"The sales area [" + salesAreaEO.getSalesAreaName() + "] is already connected to some other user ["
										+ salesAreaEO.getResponsibleUserId() + "]!");
					}

					aUpdatedSalesAreaIdSet.add(salesAreaEO.getSalesAreaId());
					salesAreaEO.setResponsibleUser(userEO);
					changed = true;
				}
			}
		}

		if (!mandantIdSet.isEmpty()) {
			throw new IllegalArgumentException("The user sales area ITO record is missing for some mandants!");
		}

		if (!salesAreaList.isEmpty()) {
			salesAreaList.forEach(aSalesAreaEO -> {
				aUpdatedSalesAreaIdSet.add(aSalesAreaEO.getSalesAreaId());
				aSalesAreaEO.setResponsibleUser(null);
			});

			changed = true;
		}
		changed = updateUserRoleProperties(aUserRoleEO, lkamMarketMandantIdSet) || changed;

		return changed;
	}

	private boolean updateUserRoleProperties(BCcUserRoleEO aUserRoleEO, Set<BCcDataId> aLkamMarketMandantIdSet) {

		Collection<BCcUserRolePropertiesEO> userRolePropertiesCollection = aUserRoleEO.getUserRolePropertiesCollection();
		boolean changed = false;
		for (BCcUserRolePropertiesEO userRolePropertiesEO : userRolePropertiesCollection) {
			boolean isLkam = aLkamMarketMandantIdSet.remove(userRolePropertiesEO.getMarketMandantId());
			changed = updateValue(isLkam, userRolePropertiesEO.isLkam(), aBoolean -> userRolePropertiesEO.setLkam(isLkam), changed);
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		for (BCcDataId marketMandantId : aLkamMarketMandantIdSet) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);

			BCsFacadeValidationUtils.validateMarketContext(aUserRoleEO.getMarket(), marketMandantEO);

			BCcUserRolePropertiesEO userRolePropertiesEO = new BCcUserRolePropertiesEO();
			userRolePropertiesEO.setUserRole(aUserRoleEO);
			userRolePropertiesEO.setMarketMandant(marketMandantEO);
			userRolePropertiesEO.setLkam(true);

			systemDAO.insertUserRoleProperties(userRolePropertiesEO);
			changed = true;
		}

		return changed;
	}

	private boolean updateUserKamDistricts(
			BCiUserRoleITO aUserRoleITO,
			BCcUserRoleEO aUserRoleEO,
			Set<BCcDataId> aUpdatedKamDistrictIdSet) {

		boolean changed = false;

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = aUserRoleEO.getUser();
		BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();
		BCcMarketEO marketEO = aUserRoleEO.getMarket();

		List<BCcDataId> kamDistrictIdList = aUserRoleITO.getKamDistrictIdList();

		if (!userRole.isKamDistrictSupported()) {
			if (!kamDistrictIdList.isEmpty()) {
				throw new IllegalArgumentException("The KAM districts are not supported for the user role [" + userRole.getName() + "]!");
			}
			return false;
		}

		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(
				null,
				marketEO.getMarketId(),
				userEO.getUserId(),
				null,
				null,
				null,
				null,
				null);

		for (BCcDataId kamDistrictId : kamDistrictIdList) {
			BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(kamDistrictId, LockMode.NONE);

			BCsFacadeValidationUtils.validateMarketContext(marketEO, kamDistrictEO);

			boolean exists = kamDistrictList.remove(kamDistrictEO);
			if (!exists) {
				changed = true;
				kamDistrictEO.setResponsibleUser(userEO);
				aUpdatedKamDistrictIdSet.add(kamDistrictEO.getKamDistrictId());
			}
		}

		if (!kamDistrictList.isEmpty()) {
			kamDistrictList.forEach(aKamDistrictEO -> {
				aUpdatedKamDistrictIdSet.add(aKamDistrictEO.getKamDistrictId());
				aKamDistrictEO.setResponsibleUser(null);
			});

			changed = true;
		}

		return changed;
	}

	/**
	 * Notifies all customers related to the given KAM districts and sales areas about an update. (after transaction completion)
	 *
	 * @param aKamDistrictIdSet kam district id set
	 * @param aSalesAreaIdSet sales area id set
	 */
	private void notifyRelatedCustomers(Set<BCcDataId> aKamDistrictIdSet, Set<BCcDataId> aSalesAreaIdSet) {
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCompletion(int aStatus) {
				getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> {
					BCiDaoManager daoManager = getDaoManager();
					BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

					BCsConcurrencyUtils.executeInPagedBatch(
							(BCcDataId aLastId, Integer aRecordCount) -> customerDAO.getCustomerIdList(
									null,
									null,
									aKamDistrictIdSet == null || aKamDistrictIdSet.isEmpty() ? null : aKamDistrictIdSet,
									aSalesAreaIdSet == null || aSalesAreaIdSet.isEmpty() ? null : aSalesAreaIdSet,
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
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									aLastId,
									aRecordCount),
							aCustomerId -> getExternalSystemNotifier().notifyExternalSystem(
									BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
									aCustomerId),
							1000,
							500,
							getTransactionalConcurrencyMediator(),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
				});
			}
		});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> recordList = systemDAO.getUserList(null, null, aSearchPattern, true, sessionUser.getUserId(), null);

		List<BCiKeyValueOTO<BCcDataId, String>> userList = recordList.stream()
				.map(aUserEO -> adminTOHelper.createUserOTO(aUserEO, true))
				.collect(Collectors.toList());

		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesAreaList(BCnMandant aMandant, BCcDataId aUserRoleId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		BCcUserRoleEO userRoleEO = systemDAO.getUserRole(aUserRoleId, LockMode.NONE);
		BCnUserRole userRole = userRoleEO.getUserRoleDefinition().getUserRole();

		if (!userRole.isSalesAreaSupported()) {
			throw new IllegalArgumentException("The sales areas are not supported for the user role [" + userRole.getName() + "]!");
		}

		BCcMarketEO marketEO = userRoleEO.getMarket();

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getUnassignedSalesAreaList(
				marketEO.getMarketId(),
				mandantEO.getMandantId(),
				userRole.getSalesAreaType(),
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = salesAreaList.stream()
				.filter(aSalesAreaEO -> !StringUtils.isEmpty(aSalesAreaEO.getSalesAreaName()))
				.map(aSalesAreaEO -> systemTOHelper.fillSalesAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), aSalesAreaEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiUserKamDistrictKeyValueOTO> getAvailableKamDistrictList(BCcDataId aUserRoleId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserRoleEO userRoleEO = systemDAO.getUserRole(aUserRoleId, LockMode.NONE);
		BCnUserRole userRole = userRoleEO.getUserRoleDefinition().getUserRole();

		if (!userRole.isKamDistrictSupported()) {
			throw new IllegalArgumentException("The KAM districts are not supported for the user role [" + userRole.getName() + "]!");
		}

		BCcDataId userId = userRoleEO.getUser().getUserId();
		BCcMarketEO marketEO = userRoleEO.getMarket();

		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(null, marketEO.getMarketId(), null, null, null, null, null, null);

		List<BCiUserKamDistrictKeyValueOTO> keyValueList = kamDistrictList.stream()
				.filter(e -> !StringUtils.isEmpty(e.getKamDistrictName()))
				.map(e -> adminTOHelper.fillUserKamDistrictKeyValueOTO(
						new BCcgdUserKamDistrictKeyValueOTO(),
						e,
						e.getResponsibleUserId() != null && !BCsObjectUtils.objectsEqual(userId, e.getResponsibleUserId())))
				.collect(Collectors.toList());

		return keyValueList;
	}

	/* Customer interest management */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST_LIST)
	public BCiCustomerInterestBrowseViewOTO getCustomerInterestBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId currentMarketId = sessionUser.getCurrentMarketId();

		List<BCiCustomerInterestItemOTO> customerInterestItemList = customerDAO.getCustomerInterestItemList(
				currentMarketId,
				aDataFilter);
		Long customerInterestItemCount = customerDAO.getCustomerInterestItemCount(currentMarketId, aDataFilter);

		BCnPermissionLevel customerInterestListExportPermissionLevel = adminSecurityResolver.resolveCustomerInterestListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerInterestCreationPermissionLevel = adminSecurityResolver.resolveCustomerInterestCreationPermissionLevel(
				sessionUser);

		BCiCustomerInterestBrowseViewOTO customerInterestBrowseViewOTO = adminTOHelper.fillCustomerInterestBrowseViewOTO(
				new BCcgdCustomerInterestBrowseViewOTO(),
				customerInterestItemList,
				customerInterestItemCount,
				customerInterestListExportPermissionLevel,
				customerInterestCreationPermissionLevel);

		return customerInterestBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST_LIST)
	public BCiGridConfigurationOTO modifyCustomerInterestConfiguration(
			BCnCustomerInterestGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_INTEREST_LIST)
	public String getCustomerInterestBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerInterestBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerInterestBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> customerDAO.getCustomerInterestItemList(getSessionUser().getCurrentMarketId(), filter));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST, paramName = CUSTOMER_INTEREST_ID_PARAM_NAME)
	public BCiCustomerInterestDetailOTO getCustomerInterestDetail(BCcDataId aCustomerInterestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcCustomerInterestEO customerInterestEO = getDaoManager().getCustomerDAO().getCustomerInterest(aCustomerInterestId, LockMode.NONE);
		BCnPermissionLevel customerInterestModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestModificationPermissionLevel(
				sessionUser,
				aCustomerInterestId);
		BCnPermissionLevel customerInterestDeletionPermissionLevel = adminSecurityResolver.resolveCustomerInterestDeletionPermissionLevel(
				sessionUser,
				aCustomerInterestId);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestTypeModificationPermissionLevel(
				sessionUser,
				aCustomerInterestId);

		BCiCustomerInterestDetailOTO customerInterestDetailOTO = adminTOHelper.fillCustomerInterestDetailOTO(
				new BCcgdCustomerInterestDetailOTO(),
				customerInterestEO,
				customerInterestModificationPermissionLevel,
				customerInterestDeletionPermissionLevel,
				customerInterestTypeModificationPermissionLevel);

		return customerInterestDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_INTEREST)
	public BCcDataId createCustomerInterest(BCiNewCustomerInterestITO aNewCustomerInterestITO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<String> customerInterestNameList = aNewCustomerInterestITO.getCustomerInterestNameList();
		if (customerInterestNameList == null || customerInterestNameList.size() != 1) {
			throw new IllegalArgumentException("Customer interest name list has to contain exactly ONE name!");
		}

		BCcCustomerInterestGroupEO customerInterestGroupEO = customerDAO.getCustomerInterestGroup(
				aNewCustomerInterestITO.getCustomerInterestGroupId(),
				LockMode.NONE);
		String customerInterestName = customerInterestNameList.get(0);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		validateCustomerInterestType(customerInterestGroupEO.getCustomerInterestType(), null, customerInterestTypeModificationPermissionLevel);
		validateCustomerInterestName(customerInterestGroupEO.getCustomerInterestGroupId(), customerInterestName);

		String customerInterestCode = resolveCustomerInterestCode(customerInterestGroupEO.getCustomerInterestGroupId(), customerInterestName);

		BCcCustomerInterestEO customerInterestEO = new BCcCustomerInterestEO();
		customerInterestEO.setActive(aNewCustomerInterestITO.isActive());
		customerInterestEO.setCustomerInterestCode(customerInterestCode);
		customerInterestEO.setCustomerInterestGroup(customerInterestGroupEO);
		customerInterestEO.setCustomerInterestName(customerInterestName);

		customerInterestEO = customerDAO.insertCustomerInterest(customerInterestEO);

		return customerInterestEO.getCustomerInterestId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_INTEREST, paramName = "aChangedCustomerInterestITO.customerInterestId")
	@EntityLock(entityClass = BCcCustomerInterestEO.class, idParamName = "aChangedCustomerInterestITO.customerInterestId")
	public void modifyCustomerInterest(BCiChangedCustomerInterestITO aChangedCustomerInterestITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerInterestId = aChangedCustomerInterestITO.getCustomerInterestId();

		BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(customerInterestId, LockMode.PESSIMISTIC_WRITE);

		String newCustomerInterestName = aChangedCustomerInterestITO.getCustomerInterestName();

		BCcCustomerInterestGroupEO customerInterestGroupEO = customerDAO.getCustomerInterestGroup(
				aChangedCustomerInterestITO.getCustomerInterestGroupId(),
				LockMode.NONE);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestTypeModificationPermissionLevel(
				sessionUser,
				customerInterestId);

		validateCustomerInterestType(
				customerInterestGroupEO.getCustomerInterestType(),
				customerInterestEO.getCustomerInterestGroup().getCustomerInterestType(),
				customerInterestTypeModificationPermissionLevel);

		String customerInterestCode;
		if (customerInterestEO.getCustomerInterestName().equals(newCustomerInterestName)) {
			customerInterestCode = customerInterestEO.getCustomerInterestCode();
		}
		else {
			validateCustomerInterestName(customerInterestGroupEO.getCustomerInterestGroupId(), newCustomerInterestName);
			customerInterestCode = resolveCustomerInterestCode(
					customerInterestGroupEO.getCustomerInterestGroupId(),
					aChangedCustomerInterestITO.getCustomerInterestName());
		}

		customerInterestEO.setActive(aChangedCustomerInterestITO.isActive());
		customerInterestEO.setChangeTimestamp(aChangedCustomerInterestITO.getChangeTimestamp());
		customerInterestEO.setCustomerInterestCode(customerInterestCode);
		customerInterestEO.setCustomerInterestGroup(customerInterestGroupEO);
		customerInterestEO.setCustomerInterestName(aChangedCustomerInterestITO.getCustomerInterestName());
	}

	private String resolveCustomerInterestCode(BCcDataId aCustomerInterestGroupId, String aCustomerInterestName) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		String customerInterestCode = Normalizer.normalize(aCustomerInterestName.toUpperCase(), Normalizer.Form.NFD).replaceAll("\\W", "_");
		if (customerInterestCode.length() > BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH) {
			customerInterestCode = customerInterestCode.substring(
					0,
					BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH);
		}

		BCcCustomerInterestEO customerInterestEO = customerDAO.findCustomerInterest(
				aCustomerInterestGroupId,
				customerInterestCode,
				null);

		int i = 0;

		while (customerInterestEO != null) {

			String counter = String.valueOf(++i);
			customerInterestCode = customerInterestCode.substring(0, customerInterestCode.length() - 1 - counter.length()) + "_" + counter;

			customerInterestEO = customerDAO.findCustomerInterest(
					aCustomerInterestGroupId,
					customerInterestCode,
					null);
		}

		return customerInterestCode;
	}

	/**
	 * Validates the customer interest type
	 *
	 * @param aNewCustomerInterestType New customer care type
	 * @param aOldCustomerInterestType Old customer care type
	 * @param aCustomerInterestTypePermissionLevel The permission level for modification of the
	 * 		customer interest type
	 */
	private void validateCustomerInterestType(
			BCnCustomerInterestType aNewCustomerInterestType,
			BCnCustomerInterestType aOldCustomerInterestType,
			BCnPermissionLevel aCustomerInterestTypePermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aCustomerInterestTypePermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewCustomerInterestType, aOldCustomerInterestType)) {
				throw new AccessDeniedException("The customer interest type can't be changed!");
			}
		}
	}

	private void validateCustomerInterestName(
			BCcDataId aCustomerInterestGroupId,
			String aCustomerInterestName) {

		BCcCustomerInterestEO customerInterest = getDaoManager().getCustomerDAO().findCustomerInterest(
				aCustomerInterestGroupId,
				null,
				aCustomerInterestName);
		if (customerInterest != null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_INTEREST_NAMEALREADYEXISTS));
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CUSTOMER_INTEREST, paramName = CUSTOMER_INTEREST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerInterestEO.class, idParamName = CUSTOMER_INTEREST_ID_PARAM_NAME)
	public void deleteCustomerInterest(BCcDataId aCustomerInterestId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerInterestEO customerInterest = customerDAO.getCustomerInterest(aCustomerInterestId, LockMode.PESSIMISTIC_WRITE);
		customerDAO.deleteCustomerInterest(customerInterest);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerInterestGroupList(BCnCustomerInterestType aCustomerInterestType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerInterestGroupEO> customerInterestGroupList = customerDAO.getCustomerInterestGroupList(
				sessionUser.getCurrentMarketId(),
				aCustomerInterestType);

		List<BCiKeyValueOTO<BCcDataId, String>> libraryItemList = adminTOHelper.createLibraryItemList(customerInterestGroupList);
		return libraryItemList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnExternalSystemDataExportType> getAvailableExternalSystemDataExportTypeList(BCcDataId aExternalSystemId) {

		BCiExternalProviderManager externalProviderManager = getExternalProviderManager();
		BCiExternalCommonProvider provider = externalProviderManager.getProvider(aExternalSystemId);

		return Arrays.asList(provider.getSupportedDataExportTypes());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_USER_LOGIN_STATISTICS_REPORT)
	public BCiUserLoginStatisticsConfigOTO getUserLoginStatisticsConfig(final BCnUserRole aUserRole) {

		Date firstLoginDate = getDaoManager().getSystemDAO().findFirstLoginDateForUserRole(getSessionUser().getCurrentMandantId(), aUserRole);

		BCigdUserLoginStatisticsConfigOTO userLoginStatisticsConfigOTO = new BCcgdUserLoginStatisticsConfigOTO();
		userLoginStatisticsConfigOTO.setFirstLoginDate(firstLoginDate);

		return userLoginStatisticsConfigOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_USER_LOGIN_STATISTICS_REPORT)
	public String getUserLoginStatisticsReportAsyncProcess(final BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createUserLoginStatisticsReport(
				aProcessTask,
				aUserLoginStatisticsDataITO));
		return pId;
	}

	private BCcDataId createUserLoginStatisticsReport(
			BCcProcessTask<BCcDataId> aProcessTask,
			final BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsReportFilterITO) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				userLoginStatisticsReportService,
				aProcessTask,
				() -> resolveUserLoginStatisticsReportData(getSessionUser(), aUserLoginStatisticsReportFilterITO));
		return docId;
	}

	private BCiUserLoginStatisticsReportDataOTO resolveUserLoginStatisticsReportData(
			BCiSessionUser aSessionUser,
			BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsReportFilterITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDataId mandantId = aSessionUser.getCurrentMandantId();

		BCnUserRole userRole = aUserLoginStatisticsReportFilterITO.getUserRole();
		List<BCnUserRole> userRoleList = userRole == null ? null : List.of(userRole);
		// We want to get ALL the data if this flag is set to false
		Boolean onlyActive = Boolean.TRUE.equals(aUserLoginStatisticsReportFilterITO.getOnlyActiveUsers()) ? true : null;
		boolean atLeastOneLogin = Boolean.TRUE.equals(aUserLoginStatisticsReportFilterITO.getAtLeastOneAction());

		Date dateFrom = BCsDateTimeUtils.resolveStartOfDay(
				aUserLoginStatisticsReportFilterITO.getDateFrom(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date dateTo = BCsDateTimeUtils.resolveEndOfDay(
				aUserLoginStatisticsReportFilterITO.getDateTo(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		List<BCcUserEO> userList = systemDAO.getUserList(
				null,
				mandantId,
				null,
				null, userRoleList,
				onlyActive,
				null,
				null,
				null,
				atLeastOneLogin ? dateFrom : null,
				atLeastOneLogin ? dateTo : null,
				null, null);

		Map<BCcDataId, Date> latestUserLoginMap = systemDAO.getLatestUserLoginMap(mandantId, null, userRoleList, onlyActive, null);

		Map<BCcDataId, BCiUserLoginStatisticsItemOTO> userLoginStatisticsMap = systemDAO.getUserLoginStatisticsMap(
				mandantId,
				null,
				userRoleList,
				onlyActive,
				dateFrom,
				dateTo,
				null);

		List<BCiUserLoginStatisticsReportItemOTO> userLoginStatisticsItemList = new ArrayList<>(
				userList.size());

		for (BCcUserEO userEO : userList) {

			BCcDataId userId = userEO.getUserId();
			List<BCcDealerEO> dealerList = dealerDAO.getDealerListForUser(mandantId, userId, null, null);

			Date lastLoginDate = latestUserLoginMap.get(userId);
			Long totalLoginCount = null;
			Long totalLoginMillis = null;

			BCiUserLoginStatisticsItemOTO userStatistics = userLoginStatisticsMap.get(userId);
			if (userStatistics != null) {
				totalLoginCount = userStatistics.getTotalLoginCount();
				totalLoginMillis = userStatistics.getTotalActiveTimeMillis();
			}

			BCigdUserLoginStatisticsReportItemOTO userLoginStatisticsReportItemOTO = adminTOHelper.fillUserLoginStatisticsReportItemOTO(
					new BCcgdUserLoginStatisticsReportItemOTO(),
					userEO,
					dealerList,
					aSessionUser.getCurrentMandant(),
					totalLoginCount,
					totalLoginMillis,
					lastLoginDate);

			userLoginStatisticsItemList.add(userLoginStatisticsReportItemOTO);
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiUserLoginStatisticsReportDataOTO userLoginStatisticsReportDataOTO = adminTOHelper.fillUserLoginStatisticsReportDataOTO(
				new BCcgdUserLoginStatisticsReportDataOTO(),
				aUserLoginStatisticsReportFilterITO,
				userLoginStatisticsItemList,
				currentDate);
		return userLoginStatisticsReportDataOTO;
	}

	/* Protocol commercial policy */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_PROTOCOL_COMMERCIAL_POLICY_DATA)
	public String getExportProtocolCommercialPolicyDataAsyncProcess(BCcDataId aMandantId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(sessionUser.getCurrentMarketId(), aMandantId);
		BCiGeneralMarketMandantSecurityCondition protocolCommercialPolicySecurityCondition = adminSecurityResolver.resolveProtocolCommercialPolicySecurityCondition(
				sessionUser);
		validateMarketMandant(protocolCommercialPolicySecurityCondition.getMarketMandantCondition(), marketMandantEO);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				exportProtocolProtocolCommercialPolicyData(sessionUser, marketMandantEO.getMarketMandantId(), aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.IMPORT_PROTOCOL_COMMERCIAL_POLICY_DATA)
	public String getImportProtocolCommercialPolicyDataAsyncProcess(BCcDataId aMandantId, BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(sessionUser.getCurrentMarketId(), aMandantId);

		BCiGeneralMarketMandantSecurityCondition protocolCommercialPolicySecurityCondition = adminSecurityResolver.resolveProtocolCommercialPolicySecurityCondition(
				sessionUser);
		validateMarketMandant(protocolCommercialPolicySecurityCondition.getMarketMandantCondition(), marketMandantEO);

		boolean isProtocolCommercialPolicyEmpty = protocolCommercialPolicyBackupProvider.resolveIsProtocolCommercialPolicyEmpty(marketMandantEO.getMarketMandantId());
		if (!isProtocolCommercialPolicyEmpty) {
			throw new IllegalStateException("Data can not be imported!");
		}

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask ->
				importProtocolProtocolCommercialPolicyData(sessionUser, marketMandantEO.getMarketMandantId(), aDocumentId, aProcessTask));
		return pId;

	}

	private void importProtocolProtocolCommercialPolicyData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask) {

		protocolCommercialPolicyBackupProvider.importData(aSessionUser, aMarketMandantId, aDocumentId, aProcessTask);
	}

	private BCcDataId exportProtocolProtocolCommercialPolicyData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId documentId = protocolCommercialPolicyBackupProvider.exportData(aSessionUser, aMarketMandantId, aProcessTask);
		if (aProcessTask != null) {
			aProcessTask.setData(documentId);
		}
		return documentId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantListForProtocolCommercialPolicy() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveProtocolCommercialPolicySecurityCondition(
				sessionUser);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				sessionUser.getCurrentMarketId());

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB_LIST)
	public BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView() {
		BCiQuartzJobBrowseViewOTO quartzJobBrowseView = quartzTOResolver.getQuartzJobBrowseView(
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));
		return quartzJobBrowseView;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public BCiQuartzJobDetailOTO getQuartzJobDetail(BCcDataId aQuartzJobId) {
		BCiQuartzJobDetailOTO quartzJobDetailOTO = quartzTOResolver.getQuartzJobDetail(
				aQuartzJobId,
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));

		return quartzJobDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.MODIFY_QUARTZ_JOB, paramName = "aQuartzJobITO.quartzJobId")
	public void modifyQuartJob(BCiQuartzJobITO aQuartzJobITO) {
		quartzTOResolver.modifyQuartzJob(aQuartzJobITO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.EXECUTE_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public void executeQuartJob(BCcDataId aQuartzJobId) {
		quartzTOResolver.executeQuartzJob(aQuartzJobId);
	}

	private static final class BCcUserRoleContextData {

		private final BCnUserRole userRole;
		private final BCcMarketEO marketEO;
		private final BCcMandantEO mandantEO;
		private final BCcDealerEO dealerEO;
		private final BCcUserRolePropertiesEO userRolePropertiesEO;

		private BCcUserRoleContextData(
				BCnUserRole aUserRole,
				BCcMarketEO aMarketEO,
				BCcMandantEO aMandantEO,
				BCcDealerEO aDealerEO,
				BCcUserRolePropertiesEO aUserRolePropertiesEO) {
			userRole = aUserRole;
			marketEO = aMarketEO;
			mandantEO = aMandantEO;
			dealerEO = aDealerEO;
			userRolePropertiesEO = aUserRolePropertiesEO;
		}

		/**
		 * @return the userRole
		 */
		public BCnUserRole getUserRole() {
			return userRole;
		}

		/**
		 * @return the marketEO
		 */
		public BCcMarketEO getMarket() {
			return marketEO;
		}

		/**
		 * @return the mandantEO
		 */
		public BCcMandantEO getMandant() {
			return mandantEO;
		}

		public BCcDealerEO getDealer() {
			return dealerEO;
		}

		/**
		 * @return user role properties
		 */
		public BCcUserRolePropertiesEO getUserRolePropertiesEO() {
			return userRolePropertiesEO;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}
			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}
			BCcUserRoleContextData that = (BCcUserRoleContextData) aOther;
			return userRole == that.userRole && Objects.equals(marketEO, that.marketEO) && Objects.equals(mandantEO, that.mandantEO)
					&& Objects.equals(dealerEO, that.dealerEO);
		}

		@Override
		public int hashCode() {
			return Objects.hash(userRole, marketEO, mandantEO, dealerEO);
		}
	}

}
