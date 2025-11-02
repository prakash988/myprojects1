package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCcCarBrandTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiNewCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCarBrandFacade}
 * </p>
 * <p>
 * Description: Car brand facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 15:09
 */
@Service
public class BCcCarBrandFacade extends BCcCommonFacade implements BCiCarBrandFacade {

	private static final String CAR_BRAND_CONFIGURATION_ID_PARAM_NAME = "aCarBrandConfigurationId";
	private static final String CAR_BRAND_ID_PARAM_NAME = "aCarBrandId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCarBrandTOHelper carBrandTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_BRAND_CONFIGURATION_LIST)
	public BCiCarBrandConfigurationBrowseViewOTO getCarBrandConfigurationBrowseView(BCcDataId aMarketId, Integer aYear) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketSecurityCondition carBrandSecurityCondition = adminSecurityResolver.resolveCarBrandSecurityCondition(
				sessionUser, false);

		BCcMarketEO marketEO;
		if (aMarketId == null) {
			marketEO = resolveDefaultMarket(sessionUser, carBrandSecurityCondition.getMarketCondition());
			if (marketEO == null) {
				return getEmptyBrowseView(sessionUser);
			}
		}
		else {
			marketEO = systemDAO.getMarket(aMarketId);
		}

		Integer year = aYear;
		if (aYear == null) {
			year = resolveDefaultYearList(carDAO.getCarBrandConfigurationYearList(marketEO.getMarketId()));
			if (year == null) {
				return getEmptyBrowseView(sessionUser);
			}
		}

		List<BCcCarBrandConfigurationEO> carBrandConfigurationList = carDAO.getCarBrandConfigurationList(null, marketEO.getMarketId(), year);

		BCiExternalCarPoolProvider externalCarPoolProvider = getExternalProviderManager().getCarPoolProvider();
		Set<BCcDataId> carBrandIdSet = carBrandConfigurationList.stream().map(e -> e.getCarBrand().getCarBrandId()).collect(Collectors.toSet());
		List<BCcExternalCarBrandEO> externalCarBrandList = carDAO.getExternalCarBrandList(
				externalCarPoolProvider.getExternalSystemId(),
				marketEO.getMarketId(),
				carBrandIdSet);
		Map<BCcDataId, BCcExternalCarBrandEO> externalCarBrandMap = externalCarBrandList.stream().collect(Collectors.toMap(
				e -> e.getCarBrand().getCarBrandId(),
				e -> e));

		List<BCiCarBrandConfigurationItemOTO> carBrandConfigurationItemOTOList = carBrandConfigurationList.stream()
				.map(eo -> convertCarBrandConfigurationItem(sessionUser, eo, externalCarBrandMap))
				.collect(Collectors.toList());

		String externalCarPoolCarBrandCodeLabel = resolveExternalCarPoolCarBrandCodeLabel(marketEO.getMarketId());

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarBrandMarketFieldPermissionLevel(sessionUser, null);
		BCnPermissionLevel carBrandConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarBrandConfigurationModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel carBrandConfigurationCopyingPermissionLevel =
				adminSecurityResolver.resolveCarBrandConfigurationCopyingPermissionLevel(sessionUser, marketEO.getMarketId());
		BCnPermissionLevel carBrandConfigurationCreationPermissionLevel =
				adminSecurityResolver.resolveCarBrandConfigurationCreationPermissionLevel(sessionUser, null);
		BCnPermissionLevel carBrandCreationPermissionLevel = adminSecurityResolver.resolveCarBrandCreationPermissionLevel(sessionUser);

		boolean isAtLeastOneEnabled = carBrandConfigurationItemOTOList.stream()
				.anyMatch(item -> BCnPermissionLevel.ENABLED.equals(item.getExternalCarBrandDataViewingPermissionLevel()));
		BCnPermissionLevel externalCarBrandDataViewingPermissionLevel = isAtLeastOneEnabled
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;

		BCigdCarBrandConfigurationBrowseViewOTO carBrandConfigurationBrowseViewOTO =
				carBrandTOHelper.fillCarBrandConfigurationBrowseViewOTO(
						new BCcgdCarBrandConfigurationBrowseViewOTO(),
						carBrandConfigurationItemOTOList,
						(long) carBrandConfigurationItemOTOList.size(),
						marketEO,
						year,
						externalCarPoolCarBrandCodeLabel,
						marketFieldPermissionLevel,
						carBrandConfigurationModificationPermissionLevel,
						carBrandConfigurationCopyingPermissionLevel,
						carBrandConfigurationCreationPermissionLevel,
						carBrandCreationPermissionLevel,
						externalCarBrandDataViewingPermissionLevel);
		return carBrandConfigurationBrowseViewOTO;
	}

	private BCigdCarBrandConfigurationBrowseViewOTO getEmptyBrowseView(BCiSessionUser aSessionUser) {
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarBrandMarketFieldPermissionLevel(aSessionUser, null);

		BCigdCarBrandConfigurationBrowseViewOTO emptyCarBrandConfigurationBrowseViewOTO =
				carBrandTOHelper.fillCarBrandConfigurationBrowseViewOTO(
						new BCcgdCarBrandConfigurationBrowseViewOTO(),
						new ArrayList<>(),
						0L,
						null,
						null,
						null,
						marketFieldPermissionLevel,
						BCnPermissionLevel.HIDDEN,
						BCnPermissionLevel.HIDDEN,
						BCnPermissionLevel.HIDDEN,
						BCnPermissionLevel.HIDDEN,
						BCnPermissionLevel.HIDDEN);
		return emptyCarBrandConfigurationBrowseViewOTO;
	}

	private String resolveExternalCarPoolCarBrandCodeLabel(BCcDataId aMarketId) {
		BCiExternalCarPoolProvider externalCarPoolProvider = getExternalProviderManager().getCarPoolProvider();
		String externalCarPoolProviderServiceName = externalCarPoolProvider.resolveExternalCarPoolProviderServiceName(aMarketId);
		String externalCarPoolCarBrandCodeLabel = BCsLocalizator.getText(
				BCrgPSAFSBundle.CARBRAND_FACADE_EXTERNALCARPOOLCARBRANDCODELABEL,
				externalCarPoolProviderServiceName);

		return externalCarPoolCarBrandCodeLabel;
	}

	/**
	 * Convert EO to (Item)OTO.
	 */
	private BCiCarBrandConfigurationItemOTO convertCarBrandConfigurationItem(
			BCiSessionUser aSessionUser, BCcCarBrandConfigurationEO aCarBrandConfigurationEO,
			Map<BCcDataId, BCcExternalCarBrandEO> aExternalCarBrandMap) {

		BCnPermissionLevel deletionPermissionLevel = adminSecurityResolver.resolveCarBrandConfigurationDeletionPermissionLevel(
				aSessionUser,
				aCarBrandConfigurationEO.getCarBrandConfigurationId());

		BCnPermissionLevel externalCarBrandDataViewingPermissionLevel = adminSecurityResolver.resolveExternalCarBrandDataViewingPermissionLevel(
				aSessionUser,
				aCarBrandConfigurationEO.getCarBrand().getCarBrandId(),
				aCarBrandConfigurationEO.getMarketId());

		BCcExternalCarBrandEO externalCarBrandEO = aExternalCarBrandMap.get(aCarBrandConfigurationEO.getCarBrand().getCarBrandId());
		String externalCarPoolCarBrandCode = (externalCarBrandEO != null) ? externalCarBrandEO.getExternalDataIdent() : null;

		BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO = carBrandTOHelper.fillCarBrandConfigurationItemOTO(
				new BCcgdCarBrandConfigurationItemOTO(),
				aCarBrandConfigurationEO,
				externalCarPoolCarBrandCode,
				deletionPermissionLevel,
				externalCarBrandDataViewingPermissionLevel);
		return carBrandConfigurationItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_BRAND_CONFIGURATION, paramName = CAR_BRAND_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarBrandEO.class, idParamName = CAR_BRAND_ID_PARAM_NAME)
	public BCiCarBrandConfigurationItemOTO createCarBrandConfiguration(BCcDataId aMarketId, BCcDataId aCarBrandId, Integer aYear) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCarBrandSecurityCondition(
				sessionUser, true);

		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aCarBrandId, LockMode.PESSIMISTIC_WRITE);
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		validateCarBrandConfiguration(carBrandEO, aYear, marketEO);
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		List<BCcCarBrandConfigurationEO> carBrandConfigurationList = carDAO.getCarBrandConfigurationList(null, aMarketId, aYear);
		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(carBrandConfigurationList);

		BCcCarBrandConfigurationEO carBrandConfigurationEO = createCarBrandConfiguration(carBrandEO, marketEO, aYear,
				maxSortOrder + 1);

		BCiExternalCarPoolProvider carPoolProvider = getExternalProviderManager().getCarPoolProvider();
		List<BCcExternalCarBrandEO> externalCarBrandList = carDAO.getExternalCarBrandList(
				carPoolProvider.getExternalSystemId(),
				aMarketId,
				List.of(carBrandEO.getCarBrandId()));
		Map<BCcDataId, BCcExternalCarBrandEO> externalCarBrandMap = externalCarBrandList.stream().collect(Collectors.toMap(
				e -> e.getCarBrand().getCarBrandId(),
				e -> e));

		BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO = convertCarBrandConfigurationItem(
				sessionUser,
				carBrandConfigurationEO,
				externalCarBrandMap);
		return carBrandConfigurationItemOTO;
	}

	private void validateCarBrandConfiguration(BCcCarBrandEO aCarBrandEO, Integer aYear, BCcMarketEO aMarketEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcCarBrandConfigurationEO> list = carDAO.getCarBrandConfigurationList(aCarBrandEO.getCarBrandId(), aMarketEO.getMarketId(),
				aYear);

		if (!list.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CARBRAND_FACADE_DUPLICATECARBRANDCONFIGURATION,
							aCarBrandEO.getCarBrandName(),
							aYear,
							aMarketEO.getMarketName()),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void swapCarBrandConfigurationSortOrder(BCcDataId aFirstCarBrandConfigurationId, BCcDataId aSecondCarBrandConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCnPermissionLevel firstCarBrandConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarBrandConfigurationModificationPermissionLevel(sessionUser, aFirstCarBrandConfigurationId);
		BCnPermissionLevel secondCarBrandConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarBrandConfigurationModificationPermissionLevel(sessionUser, aSecondCarBrandConfigurationId);

		if (!BCnPermissionLevel.ENABLED.equals(firstCarBrandConfigurationModificationPermissionLevel)
				|| !BCnPermissionLevel.ENABLED.equals(secondCarBrandConfigurationModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify some of the car brand configurations!");
		}

		BCcCarBrandConfigurationEO firstCarBrandConfigurationEO = carDAO.getCarBrandConfiguration(
				aFirstCarBrandConfigurationId, LockMode.PESSIMISTIC_WRITE);
		BCcCarBrandConfigurationEO secondCarBrandConfigurationEO = carDAO.getCarBrandConfiguration(
				aSecondCarBrandConfigurationId, LockMode.PESSIMISTIC_WRITE);

		if (!BCsObjectUtils.objectsEqual(firstCarBrandConfigurationEO.getMarket(), secondCarBrandConfigurationEO.getMarket())) {
			throw new IllegalArgumentException("The car brand configurations have to be for the same market!");
		}
		if (!BCsObjectUtils.objectsEqual(firstCarBrandConfigurationEO.getYear(), secondCarBrandConfigurationEO.getYear())) {
			throw new IllegalArgumentException("The car brand configurations have to be for the same year!");
		}

		Integer firstSortOrder = firstCarBrandConfigurationEO.getSortOrder();
		Integer secondSortOrder = secondCarBrandConfigurationEO.getSortOrder();
		BCcDataId marketId = firstCarBrandConfigurationEO.getMarket().getMarketId();
		Integer year = firstCarBrandConfigurationEO.getYear();

		List<BCcCarBrandConfigurationEO> carBrandConfigurationList = carDAO.getCarBrandConfigurationList(null, marketId, year);
		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(carBrandConfigurationList);

		firstCarBrandConfigurationEO.setSortOrder(
				maxSortOrder + 1);  // we're avoiding a unique constraint violation by temporarily setting an unused value
		carDAO.flush();
		secondCarBrandConfigurationEO.setSortOrder(firstSortOrder);
		carDAO.flush();
		firstCarBrandConfigurationEO.setSortOrder(secondSortOrder);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_BRAND_CONFIGURATION, paramName = CAR_BRAND_CONFIGURATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarBrandConfigurationEO.class, idParamName = CAR_BRAND_CONFIGURATION_ID_PARAM_NAME)
	public void deleteCarBrandConfiguration(BCcDataId aCarBrandConfigurationId, Long aChangeTimestamp) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandConfigurationEO carBrandConfigurationEO = carDAO.getCarBrandConfiguration(
				aCarBrandConfigurationId, LockMode.PESSIMISTIC_WRITE);

		carBrandConfigurationEO.setChangeTimestamp(aChangeTimestamp);
		carDAO.deleteCarBrandConfiguration(carBrandConfigurationEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.COPY_CAR_BRAND_CONFIGURATION, paramName = "aMarketId")
	public void copyCarBrandConfigurations(Integer aSourceYear, BCcDataId aMarketId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCarBrandSecurityCondition(
				sessionUser, true);
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		List<Integer> yearsList = carDAO.getCarBrandConfigurationYearList(aMarketId);
		Integer targetYear = resolveTargetYear(yearsList);

		List<BCcCarBrandConfigurationEO> sourceCarBrandConfigurationsList = carDAO.getCarBrandConfigurationList(
				null, null, aSourceYear);
		for (BCcCarBrandConfigurationEO sourceCarBrandConfigurationEO : sourceCarBrandConfigurationsList) {
			createCarBrandConfiguration(
					sourceCarBrandConfigurationEO.getCarBrand(),
					sourceCarBrandConfigurationEO.getMarket(),
					targetYear,
					sourceCarBrandConfigurationEO.getSortOrder());
		}
	}

	private int resolveTargetYear(List<Integer> aYearsList) {
		Optional<Integer> maxYear = aYearsList.stream().max(Comparator.naturalOrder());
		Integer currentYear = BCsDateTimeUtils.createMonthYearOfDate(BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()).getYear();
		Integer targetYear;  // we want a year with no configurations that is > sourceYear
		if (maxYear.isPresent() && maxYear.get() >= currentYear) {
			targetYear = maxYear.get() + 1;
		}
		else {
			targetYear = currentYear;
		}
		return targetYear;
	}

	/**
	 * This creates a new carBrandConfiguration without the unnecessary validations, etc.
	 *
	 * @return car brand configuration
	 */
	private BCcCarBrandConfigurationEO createCarBrandConfiguration(
			BCcCarBrandEO aCarBrandEO,
			BCcMarketEO aMarketEO,
			Integer aYear,
			Integer aSortOrder) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandConfigurationEO newCarBrandConfigurationEO = new BCcCarBrandConfigurationEO();
		newCarBrandConfigurationEO.setCarBrand(aCarBrandEO);
		newCarBrandConfigurationEO.setMarket(aMarketEO);
		newCarBrandConfigurationEO.setYear(aYear);
		newCarBrandConfigurationEO.setSortOrder(aSortOrder);

		return carDAO.insertCarBrandConfiguration(newCarBrandConfigurationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_BRAND, paramName = CAR_BRAND_ID_PARAM_NAME)
	public BCiCarBrandDetailOTO getCarBrandDetail(BCcDataId aCarBrandId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aCarBrandId, LockMode.NONE);

		BCnPermissionLevel carBrandModificationPermissionLevel = adminSecurityResolver.resolveCarBrandModificationPermissionLevel(
				sessionUser, aCarBrandId);
		BCnPermissionLevel carBrandDeletionPermissionLevel = adminSecurityResolver.resolveCarBrandDeletionPermissionLevel(
				sessionUser, aCarBrandId);

		BCiCarBrandDetailOTO carBrandDetailOTO = carBrandTOHelper.fillCarBrandDetailOTO(
				new BCcgdCarBrandDetailOTO(),
				carBrandEO,
				carBrandModificationPermissionLevel,
				carBrandDeletionPermissionLevel);
		return carBrandDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_BRAND)
	public BCiCarBrandDetailOTO getCarBrandDetailForNew() {
		BCnPermissionLevel carBrandModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carBrandDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCarBrandDetailOTO carBrandDetailOTO = carBrandTOHelper.fillCarBrandDetailOTOForNew(
				new BCcgdCarBrandDetailOTO(),
				carBrandModificationPermissionLevel,
				carBrandDeletionPermissionLevel);
		return carBrandDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_BRAND)
	public BCcDataId createCarBrand(BCiNewCarBrandITO aNewCarBrandITO) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandEO newCarBrandEO = new BCcCarBrandEO();

		updateCarBrand(newCarBrandEO, aNewCarBrandITO);
		carDAO.insertCarBrand(newCarBrandEO);

		return newCarBrandEO.getCarBrandId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_BRAND, paramName = "aChangedCarBrandITO.carBrandId")
	@EntityLock(entityClass = BCcCarBrandEO.class, idParamName = "aChangedCarBrandITO.carBrandId")
	public void modifyCarBrand(BCiChangedCarBrandITO aChangedCarBrandITO) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aChangedCarBrandITO.getCarBrandId(), LockMode.PESSIMISTIC_WRITE);

		carBrandEO.setChangeTimestamp(aChangedCarBrandITO.getChangeTimestamp());
		updateCarBrand(carBrandEO, aChangedCarBrandITO);
	}

	private void updateCarBrand(BCcCarBrandEO aCarBrandEO, BCiCarBrandITO aCarBrandITO) {
		if (!BCsObjectUtils.objectsEqual(aCarBrandEO.getCarBrandName(), aCarBrandITO.getCarBrandName())) {
			validateCarBrandName(aCarBrandEO, aCarBrandITO.getCarBrandName());

			aCarBrandEO.setCarBrandName(aCarBrandITO.getCarBrandName());
		}
		if (!BCsObjectUtils.objectsEqual(aCarBrandEO.getCarBrandCode(), aCarBrandITO.getCarBrandCode())) {
			validateCarBrandCode(aCarBrandEO, aCarBrandITO.getCarBrandCode());

			aCarBrandEO.setCarBrandCode(aCarBrandITO.getCarBrandCode());
		}
	}

	private void validateCarBrandName(BCcCarBrandEO aCarBrandEO, String aName) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCarBrandEO,
				aName,
				(aValue) -> carDAO.getCarBrandList(aValue, null, null, null, null),
				BCrgPSAFSBundle.CARBRAND_FACADE_DUPLICATECARBRAND,
				BCcgFacadeTOMetadata.ADMIN_CARBRAND_CAR_BRAND_CONFIGURATION_ITEM_OTO.CAR_BRAND_NAME);
	}

	private void validateCarBrandCode(BCcCarBrandEO aCarBrandEO, String aCode) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCarBrandEO,
				aCode,
				(aValue) -> carDAO.getCarBrandList(null, aValue, null, null, null),
				BCrgPSAFSBundle.CARBRAND_FACADE_DUPLICATECARBRAND,
				BCcgFacadeTOMetadata.ADMIN_CARBRAND_CAR_BRAND_CONFIGURATION_ITEM_OTO.CAR_BRAND_CODE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_BRAND, paramName = CAR_BRAND_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarBrandEO.class, idParamName = CAR_BRAND_ID_PARAM_NAME)
	public void deleteCarBrand(BCcDataId aCarBrandId, Long aChangeTimestamp) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aCarBrandId, LockMode.PESSIMISTIC_WRITE);

		carBrandEO.setChangeTimestamp(aChangeTimestamp);
		carDAO.deleteCarBrand(carBrandEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiExternalCarBrandDataOTO getExternalCarBrandData(BCcDataId aCarBrandId, BCcDataId aMarketId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveExternalCarBrandDataModificationPermissionLevel(
				sessionUser,
				aCarBrandId,
				aMarketId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view external brand configuration!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiExternalCarPoolProvider externalCarPoolProvider = getExternalProviderManager().getCarPoolProvider();

		String externalCarPoolCarBrandCodeLabel = resolveExternalCarPoolCarBrandCodeLabel(aMarketId);

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aCarBrandId, LockMode.NONE);

		BCcExternalCarBrandEO externalCarBrandEO = carDAO.findExternalCarBrand(
				externalCarPoolProvider.getExternalSystemId(),
				aMarketId,
				aCarBrandId);

		String externalCarPoolCarBrandCode = (externalCarBrandEO != null) ? externalCarBrandEO.getExternalDataIdent() : null;

		BCnPermissionLevel modificationPermissionLevel = adminSecurityResolver.resolveExternalCarBrandDataModificationPermissionLevel(
				sessionUser,
				aCarBrandId,
				aMarketId);
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarBrandMarketFieldPermissionLevel(
				sessionUser,
				aCarBrandId);

		BCiExternalCarBrandDataOTO externalCarBrandDataOTO = carBrandTOHelper.fillExternalCarBrandDataOTO(
				new BCcgdExternalCarBrandDataOTO(),
				marketEO,
				carBrandEO,
				externalCarPoolCarBrandCode,
				externalCarPoolCarBrandCodeLabel,
				marketFieldPermissionLevel,
				modificationPermissionLevel);

		return externalCarBrandDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	@EntityLock(entityClass = BCcCarBrandEO.class, idParamName = "aExternalCarBrandDataITO.carBrandId")
	public void modifyExternalCarBrandData(BCiExternalCarBrandDataITO aExternalCarBrandDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveExternalCarBrandDataModificationPermissionLevel(
				sessionUser,
				aExternalCarBrandDataITO.getCarBrandId(),
				aExternalCarBrandDataITO.getMarketId());

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify external brand configuration!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiExternalCarPoolProvider carPoolProvider = getExternalProviderManager().getCarPoolProvider();
		BCcExternalCarBrandEO externalCarBrandEO = carDAO.findExternalCarBrand(
				carPoolProvider.getExternalSystemId(),
				aExternalCarBrandDataITO.getMarketId(),
				aExternalCarBrandDataITO.getCarBrandId());

		BCsFacadeValidationUtils.validateDuplicity2(
				externalCarBrandEO,
				aExternalCarBrandDataITO.getExternalCarPoolCarBrandCode(),
				aS -> carDAO.findExternalCarBrand(
						carPoolProvider.getExternalSystemId(),
						aExternalCarBrandDataITO.getMarketId(),
						aS),
				BCrgPSAFSBundle.CARBRAND_FACADE_EXTERNALCARBRANDCODEALREADYEXISTS,
				BCcgFacadeTOMetadata.ADMIN_CARBRAND_EXTERNAL_CAR_BRAND_DATA_OTO.EXTERNAL_CAR_POOL_CAR_BRAND_CODE);

		if (externalCarBrandEO == null) {
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aExternalCarBrandDataITO.getCarBrandId(), LockMode.NONE);
			BCcMarketEO marketEO = systemDAO.getMarket(aExternalCarBrandDataITO.getMarketId());
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(carPoolProvider.getExternalSystemId());

			externalCarBrandEO = new BCcExternalCarBrandEO();
			externalCarBrandEO.setCarBrand(carBrandEO);
			externalCarBrandEO.setExternalSystem(externalSystemEO);
			externalCarBrandEO.setMarket(marketEO);
			externalCarBrandEO.setExternalDataIdent(aExternalCarBrandDataITO.getExternalCarPoolCarBrandCode());

			carDAO.insertExternalCarBrand(externalCarBrandEO);
		}
		else {
			externalCarBrandEO.setExternalDataIdent(aExternalCarBrandDataITO.getExternalCarPoolCarBrandCode());
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarBrandList(BCcDataId aMarketId, Integer aYear) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarBrandEO> recordList = carDAO.getCarBrandList(null, null, aMarketId, aYear, false);

		List<BCiKeyValueOTO<BCcDataId, String>> carBrandOTOList = recordList.stream()
				.map(x -> carBrandTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), x.getCarBrandId(), x.getCarBrandName()))
				.collect(Collectors.toList());

		return carBrandOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableCarBrandConfigurationYearList(BCcDataId aMarketId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<Integer> list = carDAO.getCarBrandConfigurationYearList(aMarketId);
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCarBrandSecurityCondition(
				getSessionUser(), true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(), true);
		return marketList;
	}

}