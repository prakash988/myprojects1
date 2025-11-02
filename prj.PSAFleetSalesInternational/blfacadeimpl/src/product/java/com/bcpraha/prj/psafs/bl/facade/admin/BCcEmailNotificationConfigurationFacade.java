package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailNotificationConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventGroupType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCcEmailNotificationConfigurationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailNotificationConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailNotificationEventGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailNotificationEventItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationEventGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationEventItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiNewEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationEventTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationFacade}
 * </p>
 * <p>
 * Description: Email notification configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.06.2023 11:28
 */
@Service
public class BCcEmailNotificationConfigurationFacade extends BCcCommonFacade implements BCiEmailNotificationConfigurationFacade {

	private static final String EMAIL_NOTIFICATION_CONFIGURATION_ID_PARAM_NAME = "aEmailNotificationConfigurationId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcEmailNotificationConfigurationTOHelper emailConfigurationTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_NOTIFICATION_CONFIGURATION_LIST)
	public BCiEmailNotificationConfigurationBrowseViewOTO getEmailNotificationConfigurationBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition emailNotificationConfigurationSecurityCondition = adminSecurityResolver
				.resolveEmailNotificationConfigurationSecurityCondition(sessionUser, false);

		List<BCiEmailNotificationConfigurationItemOTO> emailNotificationConfigurationItemList = systemDAO.getEmailNotificationConfigurationItemList(
				emailNotificationConfigurationSecurityCondition.getMarketCondition(),
				aDataFilter);

		Long emailNotificationConfigurationItemCount = systemDAO.getEmailNotificationConfigurationItemCount(
				emailNotificationConfigurationSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel emailNotificationConfigurationListExportPermissionLevel = adminSecurityResolver
				.resolveEmailNotificationConfigurationListExportPermissionLevel(sessionUser);
		BCnPermissionLevel emailNotificationConfigurationCreationPermissionLevel = adminSecurityResolver
				.resolveEmailNotificationConfigurationCreationPermissionLevel(sessionUser);

		BCiEmailNotificationConfigurationBrowseViewOTO emailNotificationConfigurationBrowseViewOTO = emailConfigurationTOHelper.fillEmailNotificationConfigurationBrowseViewOTO(
				new BCcgdEmailNotificationConfigurationBrowseViewOTO(),
				emailNotificationConfigurationItemList,
				emailNotificationConfigurationItemCount,
				emailNotificationConfigurationListExportPermissionLevel,
				emailNotificationConfigurationCreationPermissionLevel);

		return emailNotificationConfigurationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_NOTIFICATION_CONFIGURATION_LIST)
	public BCiGridConfigurationOTO modifyEmailNotificationConfigurationGridConfiguration(
			BCnEmailNotificationConfigurationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_EMAIL_NOTIFICATION_CONFIGURATION_LIST)
	public String getEmailNotificationConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createEmailNotificationConfigurationBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createEmailNotificationConfigurationBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailNotificationConfigurationSecurityCondition(
				sessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> systemDAO.getEmailNotificationConfigurationItemList(
						emailTemplateConfigurationSecurityCondition.getMarketCondition(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_NOTIFICATION_CONFIGURATION, paramName = EMAIL_NOTIFICATION_CONFIGURATION_ID_PARAM_NAME)
	public BCiEmailNotificationConfigurationDetailOTO getEmailNotificationConfigurationDetail(BCcDataId aEmailNotificationConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = systemDAO.getEmailNotificationConfiguration(
				aEmailNotificationConfigurationId,
				LockMode.NONE);

		Set<BCnEmailNotificationEventType> emailNotificationEventTypeSet = emailNotificationConfigurationEO.getEmailNotificationEventTypeCollection().stream()
				.map(BCcEmailNotificationEventTypeEO::getEventType)
				.collect(Collectors.toSet());

		List<BCiEmailNotificationEventGroupOTO> eventGroupList = resolveEmailNotificationEventGroupList(
				sessionUser,
				aEmailNotificationConfigurationId,
				emailNotificationEventTypeSet);

		BCnPermissionLevel emailNotificationConfigurationModificationPermissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationModificationPermissionLevel(
				sessionUser,
				aEmailNotificationConfigurationId);
		BCnPermissionLevel emailNotificationConfigurationDeletionPermissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationDeletionPermissionLevel(
				sessionUser,
				aEmailNotificationConfigurationId);

		BCnPermissionLevel emailNotificationConfigurationMarketFieldPermissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationMarketFieldPermissionLevel(
				sessionUser,
				aEmailNotificationConfigurationId);

		BCigdEmailNotificationConfigurationDetailOTO emailNotificationConfigurationDetailOTO = emailConfigurationTOHelper.fillEmailNotificationConfigurationDetailOTO(
				new BCcgdEmailNotificationConfigurationDetailOTO(),
				emailNotificationConfigurationEO,
				eventGroupList,
				emailNotificationConfigurationMarketFieldPermissionLevel,
				emailNotificationConfigurationModificationPermissionLevel,
				emailNotificationConfigurationDeletionPermissionLevel);

		return emailNotificationConfigurationDetailOTO;
	}

	private List<BCiEmailNotificationEventGroupOTO> resolveEmailNotificationEventGroupList(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId,
			Set<BCnEmailNotificationEventType> aSelectedEmailNotificationEventTypeSet) {

		Map<BCnEmailNotificationEventGroupType, List<BCiEmailNotificationEventItemOTO>> eventItemMap =
				Arrays.stream(BCnEmailNotificationEventType.values())
						.map(aEventType -> emailConfigurationTOHelper.fillEmailNotificationEventItemOTO(
								new BCcgdEmailNotificationEventItemOTO(),
								aEventType,
								aSelectedEmailNotificationEventTypeSet.contains(aEventType),
								adminSecurityResolver.resolveEmailNotificationConfigurationTypeFieldPermissionLevel(
										aSessionUser,
										aEmailNotificationConfigurationId,
										aEventType)))
						.collect(Collectors.groupingBy(
								aEmailNotificationEventItemOTO -> aEmailNotificationEventItemOTO.getEventType().getEventGroupType(),
								Collectors.collectingAndThen(
										Collectors.toList(),
										(aList -> aList.stream().sorted(Comparator.comparing(BCiEmailNotificationEventItemOTO::getEventType)).collect(Collectors.toList())))));

		List<BCiEmailNotificationEventGroupOTO> eventGroupList = eventItemMap.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(entry -> emailConfigurationTOHelper.fillEmailNotificationEventGroupOTO(
						new BCcgdEmailNotificationEventGroupOTO(),
						entry.getKey(),
						entry.getValue()))
				.collect(Collectors.toList());

		return eventGroupList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_EMAIL_NOTIFICATION_CONFIGURATION)
	public BCiEmailNotificationConfigurationDetailOTO getEmailNotificationConfigurationDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveEmailNotificationConfigurationSecurityCondition(
				sessionUser,
				true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		List<BCiEmailNotificationEventGroupOTO> eventGroupList = resolveEmailNotificationEventGroupList(
				sessionUser,
				null,
				Collections.emptySet());

		BCnPermissionLevel emailNotificationConfigurationModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel emailNotificationConfigurationDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationMarketFieldPermissionLevel(
				sessionUser,
				null);

		BCigdEmailNotificationConfigurationDetailOTO emailNotificationConfigurationDetailOTO = emailConfigurationTOHelper.fillEmailNotificationConfigurationDetailOTOForNew(
				new BCcgdEmailNotificationConfigurationDetailOTO(),
				marketEO,
				eventGroupList,
				marketFieldPermissionLevel,
				emailNotificationConfigurationModificationPermissionLevel,
				emailNotificationConfigurationDeletionPermissionLevel);
		return emailNotificationConfigurationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_EMAIL_NOTIFICATION_CONFIGURATION)
	public BCcDataId createEmailNotificationConfiguration(BCiNewEmailNotificationConfigurationITO aNewEmailNotificationConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveEmailNotificationConfigurationSecurityCondition(
				sessionUser, true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewEmailNotificationConfigurationITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcEmailNotificationConfigurationEO newEmailNotificationConfigurationEO = new BCcEmailNotificationConfigurationEO();
		newEmailNotificationConfigurationEO.setMarket(marketEO);

		newEmailNotificationConfigurationEO = updateEmailNotificationConfigurationData(
				newEmailNotificationConfigurationEO,
				aNewEmailNotificationConfigurationITO);

		return newEmailNotificationConfigurationEO.getEmailNotificationConfigurationId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_EMAIL_NOTIFICATION_CONFIGURATION, paramName = "aChangedEmailNotificationConfigurationITO.emailNotificationConfigurationId")
	@EntityLock(entityClass = BCcEmailNotificationConfigurationEO.class, idParamName = "aChangedEmailNotificationConfigurationITO.emailNotificationConfigurationId")
	public void modifyEmailNotificationConfiguration(BCiChangedEmailNotificationConfigurationITO aChangedEmailNotificationConfigurationITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = systemDAO.getEmailNotificationConfiguration(
				aChangedEmailNotificationConfigurationITO.getEmailNotificationConfigurationId(),
				LockMode.PESSIMISTIC_WRITE);

		emailNotificationConfigurationEO.setChangeTimestamp(aChangedEmailNotificationConfigurationITO.getChangeTimestamp());
		updateEmailNotificationConfigurationData(emailNotificationConfigurationEO, aChangedEmailNotificationConfigurationITO);
	}

	private BCcEmailNotificationConfigurationEO updateEmailNotificationConfigurationData(
			BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO,
			BCiEmailNotificationConfigurationITO aEmailNotificationConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId userId = aEmailNotificationConfigurationITO.getUserId();

		String email = aEmailNotificationConfigurationITO.getEmail();
		BCcUserEO userEO = null;
		if (userId != null) {
			userEO = systemDAO.getUser(userId, LockMode.NONE);

			if (email != null) {
				String effectiveEmail = userEO.getEffectiveEmail();
				if (!email.equals(effectiveEmail)) {
					throw new IllegalArgumentException("Only email or user can be filled, both is not allowed!");
				}
			}
			email = null;
		}
		else if (email == null) {
			throw new IllegalArgumentException("Email or user has to be filled!");
		}

		updateValue(
				userEO,
				aEmailNotificationConfigurationEO.getUser(),
				aEmailNotificationConfigurationEO::setUser,
				false);

		updateValue(
				email,
				aEmailNotificationConfigurationEO.getEmail(),
				aEmailNotificationConfigurationEO::setEmail,
				false);

		updateValue(
				aEmailNotificationConfigurationITO.getComment(),
				aEmailNotificationConfigurationEO.getComment(),
				aEmailNotificationConfigurationEO::setComment,
				false);

		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = aEmailNotificationConfigurationEO;
		if (emailNotificationConfigurationEO.getEmailNotificationConfigurationId() == null) {
			emailNotificationConfigurationEO = systemDAO.insertEmailNotificationConfiguration(emailNotificationConfigurationEO);
		}

		List<BCnEmailNotificationEventType> emailNotificationEventTypeList = aEmailNotificationConfigurationITO.getEmailNotificationEventTypeList();

		Map<BCnEmailNotificationEventType, BCcEmailNotificationEventTypeEO> map = emailNotificationConfigurationEO.getEmailNotificationEventTypeCollection().stream()
				.collect(Collectors.toMap(
						BCcEmailNotificationEventTypeEO::getEventType,
						emailNotificationEventTypeEO -> emailNotificationEventTypeEO));

		for (BCnEmailNotificationEventType eventType : emailNotificationEventTypeList) {
			BCcEmailNotificationEventTypeEO emailNotificationEventTypeEO = map.remove(eventType);
			if (emailNotificationEventTypeEO == null) {

				BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationTypeFieldPermissionLevel(
						sessionUser,
						aEmailNotificationConfigurationEO.getEmailNotificationConfigurationId(),
						eventType);

				if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					throw new IllegalArgumentException("User is not allowed to modify event type [" + eventType + "]!");
				}

				BCcEmailNotificationEventTypeEO newEmailNotificationEventTypeEO = new BCcEmailNotificationEventTypeEO();
				newEmailNotificationEventTypeEO.setEmailNotificationConfiguration(emailNotificationConfigurationEO);
				newEmailNotificationEventTypeEO.setEventType(eventType);
				systemDAO.insertEmailNotificationEventType(newEmailNotificationEventTypeEO);
			}
		}

		if (!map.isEmpty()) {
			for (BCcEmailNotificationEventTypeEO emailNotificationEventTypeEO : map.values()) {
				BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationTypeFieldPermissionLevel(
						sessionUser,
						aEmailNotificationConfigurationEO.getEmailNotificationConfigurationId(),
						emailNotificationEventTypeEO.getEventType());

				if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					throw new IllegalArgumentException(
							"User is not allowed to modify event type [" + emailNotificationEventTypeEO.getEventType() + "]!");
				}
				systemDAO.deleteEmailNotificationEventType(emailNotificationEventTypeEO);
			}
		}

		return emailNotificationConfigurationEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_EMAIL_NOTIFICATION_CONFIGURATION, paramName = EMAIL_NOTIFICATION_CONFIGURATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcEmailNotificationConfigurationEO.class, idParamName = EMAIL_NOTIFICATION_CONFIGURATION_ID_PARAM_NAME)
	public void deleteEmailNotificationConfiguration(BCcDataId aEmailNotificationConfigurationId, Long aChangeTimestamp) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = systemDAO.getEmailNotificationConfiguration(
				aEmailNotificationConfigurationId,
				LockMode.PESSIMISTIC_WRITE);

		emailNotificationConfigurationEO.setChangeTimestamp(aChangeTimestamp);

		systemDAO.deleteEmailNotificationConfiguration(emailNotificationConfigurationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveEmailNotificationConfigurationSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiEmailNotificationUserOTO> getAvailableUserList(BCcDataId aMarketId, String aSearchPattern) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcUserEO> userList = systemDAO.getUserList(
				aMarketId,
				null,
				aSearchPattern,
				true,
				null,
				null);

		List<BCiEmailNotificationUserOTO> emailNotificationUserList = userList.stream()
				.map(userEO -> emailConfigurationTOHelper.fillEmailNotificationUserOTO(new BCcgdEmailNotificationUserOTO(), userEO))
				.collect(Collectors.toList());

		return emailNotificationUserList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {
		BCiGeneralMarketSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveEmailNotificationConfigurationSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketCondition(),
				true);

		return availableMarketNameList;
	}

}
