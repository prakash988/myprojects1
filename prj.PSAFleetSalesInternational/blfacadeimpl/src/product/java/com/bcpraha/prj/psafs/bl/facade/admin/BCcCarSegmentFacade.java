package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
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
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.carsegment.BCcCarSegmentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdCarSegmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiNewCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCarSegmentFacade}
 * </p>
 * <p>
 * Description: Car segment facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02/02/2021 18:24
 */
@Service
public class BCcCarSegmentFacade extends BCcCommonFacade implements BCiCarSegmentFacade {

	private static final String CAR_SEGMENT_CONFIGURATION_ID_PARAM_NAME = "aCarSegmentConfigurationId";
	private static final String CAR_SEGMENT_ID_PARAM_NAME = "aCarSegmentId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCarSegmentTOHelper carSegmentTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_SEGMENT_CONFIGURATION_LIST)
	public BCiCarSegmentConfigurationBrowseViewOTO getCarSegmentConfigurationBrowseView(Integer aYear) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Integer year = aYear;
		if (aYear == null) {  // use the most recent year as a default
			year = resolveDefaultYearList(carDAO.getCarSegmentConfigurationYearList());
			if (year == null) {
				BCigdCarSegmentConfigurationBrowseViewOTO emptyCarSegmentConfigurationBrowseViewOTO =
						carSegmentTOHelper.fillCarSegmentConfigurationBrowseViewOTO(
								new BCcgdCarSegmentConfigurationBrowseViewOTO(),
								new ArrayList<>(),
								0L,
								null,
								BCnPermissionLevel.HIDDEN,
								BCnPermissionLevel.HIDDEN,
								BCnPermissionLevel.HIDDEN,
								BCnPermissionLevel.HIDDEN);
				return emptyCarSegmentConfigurationBrowseViewOTO;
			}
		}

		BCcMarketEO marketEO = resolveMarket(sessionUser);

		List<BCcCarSegmentConfigurationEO> carSegmentConfigurationList = carDAO.getCarSegmentConfigurationList(null, year,
				false);
		List<BCiCarSegmentConfigurationItemOTO> carSegmentConfigurationItemOTOList = carSegmentConfigurationList.stream()
				.map(eo -> convertCarSegmentConfigurationItem(sessionUser, marketEO, eo))
				.collect(Collectors.toList());

		BCnPermissionLevel carSegmentConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel carSegmentConfigurationCopyingPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationCopyingPermissionLevel(sessionUser);
		BCnPermissionLevel carSegmentConfigurationCreationPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationCreationPermissionLevel(sessionUser, null);
		BCnPermissionLevel carSegmentCreationPermissionLevel = adminSecurityResolver.resolveCarSegmentCreationPermissionLevel(sessionUser);

		BCigdCarSegmentConfigurationBrowseViewOTO carSegmentConfigurationBrowseViewOTO =
				carSegmentTOHelper.fillCarSegmentConfigurationBrowseViewOTO(
						new BCcgdCarSegmentConfigurationBrowseViewOTO(),
						carSegmentConfigurationItemOTOList,
						(long) carSegmentConfigurationItemOTOList.size(),
						year,
						carSegmentConfigurationModificationPermissionLevel,
						carSegmentConfigurationCopyingPermissionLevel,
						carSegmentConfigurationCreationPermissionLevel,
						carSegmentCreationPermissionLevel);
		return carSegmentConfigurationBrowseViewOTO;
	}

	private BCiCarSegmentConfigurationItemOTO convertCarSegmentConfigurationItem(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO) {

		BCnPermissionLevel deletionPermissionLevel = adminSecurityResolver.resolveCarSegmentConfigurationDeletionPermissionLevel(
				aSessionUser,
				aCarSegmentConfigurationEO.getCarSegmentConfigurationId());

		BCcCarSegmentDescriptionEO carSegmentDescriptionEO = resolveCarSegmentDescription(
				aMarketEO,
				aCarSegmentConfigurationEO.getCarSegment());

		BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO = carSegmentTOHelper.fillCarSegmentConfigurationItemOTO(
				new BCcgdCarSegmentConfigurationItemOTO(),
				aCarSegmentConfigurationEO,
				carSegmentDescriptionEO,
				deletionPermissionLevel);
		return carSegmentConfigurationItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_SEGMENT_CONFIGURATION, paramName = CAR_SEGMENT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarSegmentEO.class, idParamName = CAR_SEGMENT_ID_PARAM_NAME)
	public BCiCarSegmentConfigurationItemOTO createCarSegmentConfiguration(BCcDataId aCarSegmentId, Integer aYear) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aCarSegmentId, LockMode.PESSIMISTIC_WRITE);
		validateCarSegmentConfiguration(carSegmentEO, aYear);

		List<BCcCarSegmentConfigurationEO> carSegmentConfigurationList = carDAO.getCarSegmentConfigurationList(null, aYear, null);
		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(carSegmentConfigurationList);

		BCcMarketEO marketEO = resolveMarket(sessionUser);
		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = createCarSegmentConfiguration(carSegmentEO, aYear, maxSortOrder + 1);

		BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO = convertCarSegmentConfigurationItem(
				sessionUser,
				marketEO,
				carSegmentConfigurationEO);
		return carSegmentConfigurationItemOTO;
	}

	private void validateCarSegmentConfiguration(BCcCarSegmentEO aCarSegmentEO, Integer aYear) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarSegmentConfigurationEO> list = carDAO.getCarSegmentConfigurationList(aCarSegmentEO.getCarSegmentId(), aYear, null);

		if (!list.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CARSEGMENT_FACADE_DUPLICATECARSEGMENTCONFIGURATION, aCarSegmentEO.getCarSegmentName(), aYear),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void swapCarSegmentConfigurationSortOrder(BCcDataId aFirstCarSegmentConfigurationId, BCcDataId aSecondCarSegmentConfigurationId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCnPermissionLevel firstCarSegmentConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationModificationPermissionLevel(sessionUser, aFirstCarSegmentConfigurationId);
		BCnPermissionLevel secondCarSegmentConfigurationModificationPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationModificationPermissionLevel(sessionUser, aSecondCarSegmentConfigurationId);

		if (!BCnPermissionLevel.ENABLED.equals(firstCarSegmentConfigurationModificationPermissionLevel)
				|| !BCnPermissionLevel.ENABLED.equals(secondCarSegmentConfigurationModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify some of the car segment configurations!");
		}

		BCcCarSegmentConfigurationEO firstCarSegmentConfigurationEO = carDAO.getCarSegmentConfiguration(
				aFirstCarSegmentConfigurationId,
				LockMode.PESSIMISTIC_WRITE);
		BCcCarSegmentConfigurationEO secondCarSegmentConfigurationEO = carDAO.getCarSegmentConfiguration(
				aSecondCarSegmentConfigurationId,
				LockMode.PESSIMISTIC_WRITE);

		if (!BCsObjectUtils.objectsEqual(firstCarSegmentConfigurationEO.getYear(), secondCarSegmentConfigurationEO.getYear())) {
			throw new IllegalArgumentException("The car segment configurations have to be for the same year!");
		}

		Integer firstSortOrder = firstCarSegmentConfigurationEO.getSortOrder();
		Integer secondSortOrder = secondCarSegmentConfigurationEO.getSortOrder();
		Integer year = firstCarSegmentConfigurationEO.getYear(); // the year is common for both EOs (and sortOrder is relative to it)

		List<BCcCarSegmentConfigurationEO> carSegmentConfigurationList = carDAO.getCarSegmentConfigurationList(null, year, null);
		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(carSegmentConfigurationList);

		firstCarSegmentConfigurationEO.setSortOrder(
				maxSortOrder + 1);  // we're avoiding a unique constraint violation by temporarily setting an unused value
		carDAO.flush();
		secondCarSegmentConfigurationEO.setSortOrder(firstSortOrder);
		carDAO.flush();
		firstCarSegmentConfigurationEO.setSortOrder(secondSortOrder);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_SEGMENT_CONFIGURATION, paramName = CAR_SEGMENT_CONFIGURATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarSegmentConfigurationEO.class, idParamName = CAR_SEGMENT_CONFIGURATION_ID_PARAM_NAME)
	public void deleteCarSegmentConfiguration(BCcDataId aCarSegmentConfigurationId, Long aChangeTimestamp) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = carDAO.getCarSegmentConfiguration(
				aCarSegmentConfigurationId, LockMode.PESSIMISTIC_WRITE);

		carSegmentConfigurationEO.setChangeTimestamp(aChangeTimestamp);
		carDAO.deleteCarSegmentConfiguration(carSegmentConfigurationEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.COPY_CAR_SEGMENT_CONFIGURATION)
	public void copyCarSegmentConfigurations(Integer aSourceYear) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<Integer> yearsList = carDAO.getCarSegmentConfigurationYearList();
		Integer targetYear = resolveTargetYear(yearsList);

		List<BCcCarSegmentConfigurationEO> sourceCarSegmentConfigurationsList = carDAO.getCarSegmentConfigurationList(null, aSourceYear, null);
		for (BCcCarSegmentConfigurationEO sourceCarSegmentConfigurationEO : sourceCarSegmentConfigurationsList) {
			createCarSegmentConfiguration(
					sourceCarSegmentConfigurationEO.getCarSegment(),
					targetYear,
					sourceCarSegmentConfigurationEO.getSortOrder());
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
	 * This creates a new carSegmentConfiguration without the unnecessary validations, etc.
	 *
	 * @return car segment configuration
	 */
	private BCcCarSegmentConfigurationEO createCarSegmentConfiguration(BCcCarSegmentEO aCarSegmentEO, Integer aYear, Integer aSortOrder) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentConfigurationEO newCarSegmentConfigurationEO = new BCcCarSegmentConfigurationEO();
		newCarSegmentConfigurationEO.setCarSegment(aCarSegmentEO);
		newCarSegmentConfigurationEO.setYear(aYear);
		newCarSegmentConfigurationEO.setSortOrder(aSortOrder);

		return carDAO.insertCarSegmentConfiguration(newCarSegmentConfigurationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_SEGMENT, paramName = CAR_SEGMENT_ID_PARAM_NAME)
	public BCiCarSegmentDetailOTO getCarSegmentDetail(BCcDataId aCarSegmentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aCarSegmentId, LockMode.NONE);

		BCnPermissionLevel carSegmentModificationPermissionLevel = adminSecurityResolver.resolveCarSegmentModificationPermissionLevel(
				sessionUser, aCarSegmentId);
		BCnPermissionLevel carSegmentDeletionPermissionLevel = adminSecurityResolver.resolveCarSegmentDeletionPermissionLevel(
				sessionUser, aCarSegmentId);

		BCcMarketEO marketEO = resolveMarket(sessionUser);
		BCcCarSegmentDescriptionEO carSegmentDescriptionEO = resolveCarSegmentDescription(
				marketEO,
				carSegmentEO);

		BCiCarSegmentDetailOTO carSegmentDetailOTO = carSegmentTOHelper.fillCarSegmentDetailOTO(
				new BCcgdCarSegmentDetailOTO(),
				carSegmentEO,
				marketEO,
				carSegmentDescriptionEO,
				carSegmentModificationPermissionLevel,
				carSegmentDeletionPermissionLevel);
		return carSegmentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_SEGMENT)
	public BCiCarSegmentDetailOTO getCarSegmentDetailForNew() {

		BCnPermissionLevel carSegmentModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carSegmentDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcMarketEO marketEO = resolveMarket(getSessionUser());

		BCiCarSegmentDetailOTO carSegmentDetailOTO = carSegmentTOHelper.fillCarSegmentDetailOTOForNew(
				new BCcgdCarSegmentDetailOTO(),
				marketEO,
				carSegmentModificationPermissionLevel,
				carSegmentDeletionPermissionLevel);
		return carSegmentDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_SEGMENT)
	public BCcDataId createCarSegment(BCiNewCarSegmentITO aNewCarSegmentITO) {

		BCcCarSegmentEO newCarSegmentEO = new BCcCarSegmentEO();
		updateCarSegment(getSessionUser(), newCarSegmentEO, aNewCarSegmentITO);

		return newCarSegmentEO.getCarSegmentId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_SEGMENT, paramName = "aChangedCarSegmentITO.carSegmentId")
	@EntityLock(entityClass = BCcCarSegmentEO.class, idParamName = "aChangedCarSegmentITO.carSegmentId")
	public void modifyCarSegment(BCiChangedCarSegmentITO aChangedCarSegmentITO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aChangedCarSegmentITO.getCarSegmentId(), LockMode.PESSIMISTIC_WRITE);

		carSegmentEO.setChangeTimestamp(aChangedCarSegmentITO.getChangeTimestamp());
		updateCarSegment(getSessionUser(), carSegmentEO, aChangedCarSegmentITO);
	}

	private void updateCarSegment(
			BCiSessionUser aSessionUser,
			BCcCarSegmentEO aCarSegmentEO,
			BCiCarSegmentITO aCarSegmentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcMarketEO marketEO = resolveMarket(aSessionUser);

		if (!BCsObjectUtils.objectsEqual(marketEO.getMarketId(), aCarSegmentITO.getMarketId())) {
			throw new IllegalStateException("Invalid market");
		}

		if (!BCsObjectUtils.objectsEqual(aCarSegmentEO.getCarSegmentName(), aCarSegmentITO.getCarSegmentName())) {
			validateCarSegmentName(aCarSegmentEO, aCarSegmentITO.getCarSegmentName());

			aCarSegmentEO.setCarSegmentName(aCarSegmentITO.getCarSegmentName());
		}
		if (!BCsObjectUtils.objectsEqual(aCarSegmentEO.getCarSegmentCode(), aCarSegmentITO.getCarSegmentCode())) {
			validateCarSegmentCode(aCarSegmentEO, aCarSegmentITO.getCarSegmentCode());

			aCarSegmentEO.setCarSegmentCode(aCarSegmentITO.getCarSegmentCode());
		}

		if (aCarSegmentEO.getCarSegmentId() == null) {
			carDAO.insertCarSegment(aCarSegmentEO);
		}

		aCarSegmentEO.setCarUtilizationType(aCarSegmentITO.getCarUtilizationType());

		BCcCarSegmentDescriptionEO carSegmentDescriptionEO = resolveCarSegmentDescription(
				marketEO,
				aCarSegmentEO);
		if (carSegmentDescriptionEO == null) {
			carSegmentDescriptionEO = new BCcCarSegmentDescriptionEO();
			carSegmentDescriptionEO.setCarSegment(aCarSegmentEO);
			carSegmentDescriptionEO.setMarket(marketEO);
		}

		carSegmentDescriptionEO.setCarModels(aCarSegmentITO.getMarketCarModels());
		carSegmentDescriptionEO.setCarSegmentDescription(aCarSegmentITO.getMarketCarSegmentDescription());

		if (carSegmentDescriptionEO.getCarSegmentDescriptionId() == null) {
			carDAO.insertCarSegmentDescription(carSegmentDescriptionEO);
		}
	}

	private void validateCarSegmentName(BCcCarSegmentEO aCarSegmentEO, String aName) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCarSegmentEO,
				aName,
				(aValue) -> carDAO.getCarSegmentList(aValue, null, null, null),
				BCrgPSAFSBundle.CARSEGMENT_FACADE_DUPLICATECARSEGMENT,
				BCcgFacadeTOMetadata.ADMIN_CARSEGMENT_CAR_SEGMENT_CONFIGURATION_ITEM_OTO.CAR_SEGMENT_NAME);
	}

	private void validateCarSegmentCode(BCcCarSegmentEO aCarSegmentEO, String aCode) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCarSegmentEO,
				aCode,
				(aValue) -> carDAO.getCarSegmentList(null, aValue, null, null),
				BCrgPSAFSBundle.CARSEGMENT_FACADE_DUPLICATECARSEGMENT,
				BCcgFacadeTOMetadata.ADMIN_CARSEGMENT_CAR_SEGMENT_CONFIGURATION_ITEM_OTO.CAR_SEGMENT_CODE);
	}

	private BCcMarketEO resolveMarket(BCiSessionUser aSessionUser) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		return marketEO;
	}

	private BCcCarSegmentDescriptionEO resolveCarSegmentDescription(
			BCcMarketEO aMarketEO,
			BCcCarSegmentEO aCarSegmentEO) {

		List<BCcCarSegmentDescriptionEO> carSegmentDescriptionList = aCarSegmentEO.getCarSegmentDescriptionCollection().stream()
				.filter(csd -> BCsObjectUtils.objectsEqual(csd.getMarket(), aMarketEO))
				.collect(Collectors.toList());

		if (carSegmentDescriptionList.size() > 1) {
			throw new IllegalStateException("There should be only one car segment description for car segment with given market");
		}
		BCcCarSegmentDescriptionEO carSegmentDescriptionEO = null;
		if (carSegmentDescriptionList.size() == 1) {
			carSegmentDescriptionEO = carSegmentDescriptionList.get(0);
		}

		return carSegmentDescriptionEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_SEGMENT, paramName = CAR_SEGMENT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarSegmentEO.class, idParamName = CAR_SEGMENT_ID_PARAM_NAME)
	public void deleteCarSegment(BCcDataId aCarSegmentId, Long aChangeTimestamp) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aCarSegmentId, LockMode.PESSIMISTIC_WRITE);

		carSegmentEO.setChangeTimestamp(aChangeTimestamp);
		carDAO.deleteCarSegment(carSegmentEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarSegmentList(Integer aYear) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarSegmentEO> recordList = carDAO.getCarSegmentList(null, null, aYear, false);

		List<BCiKeyValueOTO<BCcDataId, String>> carSegmentOTOList = recordList.stream()
				.map(x -> carSegmentTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), x.getCarSegmentId(), x.getCarSegmentName()))
				.collect(Collectors.toList());

		return carSegmentOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableCarSegmentConfigurationYearList() {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<Integer> list = carDAO.getCarSegmentConfigurationYearList();
		return list;
	}
}
