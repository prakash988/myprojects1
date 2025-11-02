package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiResourceKeyReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.resource.BCiLocalizationCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCcgdLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCcgdLocalizedValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizedValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizedValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCigdLocalizationDetailOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcLocalizedValueEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;

/**
 * <p>
 * Title: {@link BCcLocalizationFacade}
 * </p>
 * <p>
 * Description: Localization facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 12:10
 */
@Service
public class BCcLocalizationFacade extends BCcCommonFacade implements BCiLocalizationFacade {

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcLocalizationTOHelper localizationTOHelper;

	@Autowired
	private BCiLocalizationCoreService localizationCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiLocalizationDetailOTO getLocalizationDetail(BCcDataId aResourceKeyId) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCcLocalizationContext> localizationContextList = resolveLocalizationContextList(sessionUser, aResourceKeyId);
		BCnPermissionLevel permissionLevel = resolveLocalizationPermissionLevel(localizationContextList, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not access localization");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcResourceKeyEO resourceKeyEO = resourceDAO.getResourceKey(aResourceKeyId, LockMode.NONE);
		Map<BCcLocaleEO, BCcLocalizedValueEO> localizedValueMap = resourceKeyEO.getLocalizedValueCollection().stream()
				.collect(Collectors.toMap(BCcLocalizedValueEO::getLocale, e -> e));

		List<BCiLocalizedValueOTO> localizedValueList = BCsCommonConsts.SUPPORTED_LOCALE_SET.stream()
				.map(systemDAO::getLocale)
				.sorted(Comparator.comparing(e -> e.getLanguage().getIso2Code()))
				.map(e -> {
					BCcLocalizedValueEO localizedValueEO = localizedValueMap.get(e);

					return localizationTOHelper.fillLocalizedValueOTO(
							new BCcgdLocalizedValueOTO(),
							e,
							localizedValueEO != null ? localizedValueEO.getValue() : null);
				}).collect(Collectors.toList());

		BCnPermissionLevel localizationModificationPermissionLevel = resolveLocalizationPermissionLevel(localizationContextList, true);

		BCigdLocalizationDetailOTO localizationDetailOTO = localizationTOHelper.fillLocalizationDetailOTO(
				new BCcgdLocalizationDetailOTO(),
				resourceKeyEO,
				localizationContextList.size() == 1 ? localizationContextList.get(0).getDefaultLocalizedValue() : null,
				localizedValueList,
				localizationModificationPermissionLevel);
		return localizationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void modifyLocalization(BCiLocalizationITO aLocalizationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId resourceKeyId = aLocalizationITO.getResourceKeyId();
		List<BCcLocalizationContext> localizationContextList = resolveLocalizationContextList(sessionUser, resourceKeyId);
		BCnPermissionLevel permissionLevel = resolveLocalizationPermissionLevel(localizationContextList, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify localization");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcResourceKeyEO resourceKeyEO = resourceDAO.getResourceKey(resourceKeyId, LockMode.PESSIMISTIC_WRITE);
		Map<BCcDataId, BCcLocalizedValueEO> localizedValueMap = resourceKeyEO.getLocalizedValueCollection().stream()
				.collect(Collectors.toMap(e -> e.getLocale().getLocaleId(), e -> e));

		Set<BCcDataId> changedLocaleIdSet = new HashSet<>();
		for (BCiLocalizedValueITO localizedValueITO : aLocalizationITO.getLocalizedValueList()) {
			BCcDataId localeId = localizedValueITO.getLocaleId();

			BCcLocalizedValueEO localizedValueEO = localizedValueMap.remove(localeId);
			String value = localizedValueITO.getValue();
			if (StringUtils.isEmpty(value)) {
				if (localizedValueEO != null) {
					resourceDAO.deleteLocalizedValue(localizedValueEO);
				}
				continue;
			}
			if (localizedValueEO == null) {
				BCcLocaleEO localeEO = systemDAO.getLocale(localeId, LockMode.NONE);
				validateLocale(localeEO);

				localizedValueEO = new BCcLocalizedValueEO();
				localizedValueEO.setLocale(localeEO);
				localizedValueEO.setResourceKey(resourceKeyEO);
				localizedValueEO.setValue(value);

				resourceDAO.insertLocalizedValue(localizedValueEO);
				changedLocaleIdSet.add(localeId);
			}
			else if (!BCsObjectUtils.objectsEqual(value, localizedValueEO.getValue())) {
				localizedValueEO.setValue(value);
				changedLocaleIdSet.add(localeId);
			}
		}

		localizedValueMap.values().forEach(resourceDAO::deleteLocalizedValue);

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {

				getTransactionalAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> {
					changedLocaleIdSet.forEach(e -> localizationCoreService.clearDatabaseLocalizationCache(resourceKeyId, e));
				});

			}
		});
	}

	private BCnPermissionLevel resolveLocalizationPermissionLevel(
			List<BCcLocalizationContext> aLocalizationContextList,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = null;
		for (BCcLocalizationContext localizationContext : aLocalizationContextList) {
			BCnPermissionLevel locPermissionLevel = aWritableAccess
					? localizationContext.getModificationPermissionLevel()
					: localizationContext.getViewingPermissionLevel();
			if (BCnPermissionLevel.ENABLED.equals(locPermissionLevel)) {
				if (!aWritableAccess) {
					return locPermissionLevel;
				}
				permissionLevel = locPermissionLevel;
			}
			else {
				if (aWritableAccess) {
					return locPermissionLevel;
				}
				permissionLevel = locPermissionLevel;
			}
		}
		return permissionLevel == null ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private List<BCcLocalizationContext> resolveLocalizationContextList(BCiSessionUser aSessionUser, BCcDataId aResourceKeyId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCiResourceKeyReferenceItemOTO> resourceKeyReferenceItemList = resourceDAO.getResourceKeyReferenceItemList(aResourceKeyId);

		if (resourceKeyReferenceItemList.isEmpty()) {
			throw new BCxDataNotFoundException("The resource key [" + aResourceKeyId + "] was not found!");
		}

//		boolean isResourceKeyReferenced = false;
		List<BCcLocalizationContext> localizationContextList = new ArrayList<>();
		for (BCiResourceKeyReferenceItemOTO resourceKeyReferenceItemOTO : resourceKeyReferenceItemList) {
			BCcDataId paymentTermLeadTimeTypeId = resourceKeyReferenceItemOTO.getPaymentTermLeadTimeTypeId();
			if (paymentTermLeadTimeTypeId != null) {
				BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
						paymentTermLeadTimeTypeId,
						LockMode.NONE);

				localizationContextList.add(new BCcLocalizationContext(
						paymentTermLeadTimeTypeEO.getDefaultLocalizedValue(),
						adminSecurityResolver.resolvePaymentTermLeadTimeTypeLocalizationViewingPermissionLevel(
								aSessionUser,
								paymentTermLeadTimeTypeId,
								resourceKeyReferenceItemOTO.getResourceKeyId()),
						adminSecurityResolver.resolvePaymentTermLeadTimeTypeLocalizationModificationPermissionLevel(
								aSessionUser,
								paymentTermLeadTimeTypeId,
								resourceKeyReferenceItemOTO.getResourceKeyId())));
			}
		}

		return localizationContextList;
	}

	private void validateLocale(BCcLocaleEO aLocaleEO) {
		Locale locale = BCsCommonDaoUtils.resolveLocale(aLocaleEO);
		if (!BCsCommonConsts.SUPPORTED_LOCALE_SET.contains(locale)) {
			throw new IllegalArgumentException("Unsupported language [" + aLocaleEO.getLocaleId() + "]!");
		}
	}

	private static class BCcLocalizationContext {

		private final String defaultLocalizedValue;
		private final BCnPermissionLevel viewingPermissionLevel;
		private final BCnPermissionLevel modificationPermissionLevel;

		private BCcLocalizationContext(
				String aDefaultLocalizedValue,
				BCnPermissionLevel aViewingPermissionLevel,
				BCnPermissionLevel aModificationPermissionLevel) {
			defaultLocalizedValue = aDefaultLocalizedValue;
			viewingPermissionLevel = aViewingPermissionLevel;
			modificationPermissionLevel = aModificationPermissionLevel;
		}

		/**
		 * @return default localized value
		 */
		public String getDefaultLocalizedValue() {
			return defaultLocalizedValue;
		}

		/**
		 * Gets viewing permission level.
		 *
		 * @return the viewing permission level
		 */
		public BCnPermissionLevel getViewingPermissionLevel() {
			return viewingPermissionLevel;
		}

		/**
		 * Gets modification permission level.
		 *
		 * @return the modification permission level
		 */
		public BCnPermissionLevel getModificationPermissionLevel() {
			return modificationPermissionLevel;
		}
	}

}
