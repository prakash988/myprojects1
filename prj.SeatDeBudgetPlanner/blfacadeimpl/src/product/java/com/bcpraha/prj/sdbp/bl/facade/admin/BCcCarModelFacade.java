package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.car.BCiCarTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.carmodel.BCcCarModelTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelFacade}
 * </p>
 * <p>
 * Description: Car model facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/10/2023 1:21 PM
 */
@Service
public class BCcCarModelFacade extends BCcCommonFacade implements BCiCarModelFacade {

	private static final String CAR_MODEL_ID_PARAM_NAME = "aCarModelId";
	private static final String CAR_MODEL_SET_ID_PARAM_NAME = "aCarModelSetId";

	@Autowired
	private BCiPlanningCoreService planningCoreService;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiCarModelBrowseViewOTO getCarModelBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiGeneralCarBrandSecurityCondition generalCarBrandSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				false);
		Collection<BCnCarBrand> carBrandCollection = generalCarBrandSecurityCondition.getCarBrandCondition().getCarBrandSet();

		List<BCiCarModelItemOTO> carModelList = carDAO.getCarModelItemList(carBrandCollection, aDataFilter);
		Long count = carDAO.getCarModelItemCount(carBrandCollection, aDataFilter);

		BCnPermissionLevel carModelCreationPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(sessionUser);
		BCnPermissionLevel carModelListExportPermissionLevel = adminSecurityResolver.resolveCarModelListExportPermissionLevel(sessionUser);

		BCiCarModelBrowseViewOTO carModelBrowseViewOTO = carModelTOHelper.fillCarModelBrowseViewOTO(
				new BCcgdCarModelBrowseViewOTO(),
				carModelList,
				count,
				carModelCreationPermissionLevel,
				carModelListExportPermissionLevel);

		return carModelBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			BCnCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_LIST)
	public String getCarModelBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createCarModelBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_LIST)
	public BCcDataId getCarModelBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCarModelBrowseExport(aFilter, null);
	}

	private BCcDataId createCarModelBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralCarBrandSecurityCondition generalCarBrandSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				false);
		Collection<BCnCarBrand> carBrandCollection = generalCarBrandSecurityCondition.getCarBrandCondition().getCarBrandSet();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getCarDAO().getCarModelItemList(carBrandCollection, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetail(BCcDataId aCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

		BCnPermissionLevel carModelModificationPermissionLevel = adminSecurityResolver.resolveCarModelModificationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelDeletionPermissionLevel = adminSecurityResolver.resolveCarModelDeletionPermissionLevel(
				sessionUser,
				aCarModelId);

		BCnPermissionLevel carModelCodeFieldPermissionLevel = adminSecurityResolver.resolveCarModelCodeFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carBrandFieldPermissionLevel = adminSecurityResolver.resolveCarModelCarBrandFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCarModelActiveFieldPermissionLevel(
				sessionUser,
				aCarModelId);

		BCiCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTO(
				new BCcgdCarModelDetailOTO(),
				carModelEO,
				carModelCodeFieldPermissionLevel,
				carBrandFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel);

		return carModelDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetailForNew() {

		BCnPermissionLevel carModelModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel carModelCodeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carBrandFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel activeFieldPermissionLevel = BCnPermissionLevel.ENABLED;

		BCigdCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTOForNew(
				new BCcgdCarModelDetailOTO(),
				carModelCodeFieldPermissionLevel,
				carBrandFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel);

		return carModelDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL)
	public BCcDataId createCarModel(BCiNewCarModelITO aNewCarModelITO) {

		BCcCarModelEO carModelEO = new BCcCarModelEO();

		updateCarModelData(getSessionUser(), carModelEO, aNewCarModelITO);

		return carModelEO.getCarModelId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL, paramName = "aChangedCarModelITO.carModelId")
	public void modifyCarModel(BCiChangedCarModelITO aChangedCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(
				aChangedCarModelITO.getCarModelId(),
				LockMode.PESSIMISTIC_WRITE);

		carModelEO.setChangeTimestamp(aChangedCarModelITO.getChangeTimestamp());
		updateCarModelData(sessionUser, carModelEO, aChangedCarModelITO);
	}

	private void updateCarModelData(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			BCiCarModelITO aCarModelITO) {

		validateCarModelCode(aCarModelEO, aCarModelITO.getCarModelCode(), aCarModelITO.getCarBrand());

		boolean changed = validateAndUpdateValue(
				aCarModelITO.getCarBrand(),
				aCarModelEO.getCarBrand(),
				!BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_BRAND_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelCarBrandFieldPermissionLevel(aSessionUser, aCarModelEO.getCarModelId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_BRAND,
				aCarModelEO::setCarBrand,
				false);
		changed = validateAndUpdateValue(
				aCarModelITO.getCarModelCode(),
				aCarModelEO.getCarModelCode(),
				!BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelCodeFieldPermissionLevel(aSessionUser, aCarModelEO.getCarModelId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				aCarModelEO::setCarModelCode,
				changed);
		changed = updateValue(
				aCarModelITO.getCarModelName(),
				aCarModelEO.getCarModelName(),
				aCarModelEO::setCarModelName,
				changed);
		changed = validateAndUpdateValue(
				aCarModelITO.isActive(),
				aCarModelEO.isActive(),
				!BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelActiveFieldPermissionLevel(aSessionUser, aCarModelEO.getCarModelId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.ACTIVE,
				aCarModelEO::setActive,
				changed);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aCarModelEO.getCarModelId() == null) {
			aCarModelEO.setCreatedBy(userEO);
			aCarModelEO.setCreatedAt(currentDate);
			aCarModelEO.setChangedBy(userEO);
			aCarModelEO.setChangedAt(currentDate);

			carDAO.insertCarModel(aCarModelEO);

			planningCoreService.generateValueLevelsForCarModels(List.of(aCarModelEO.getCarModelId()));
		}

		if (changed) {
			aCarModelEO.setChangedBy(userEO);
			aCarModelEO.setChangedAt(currentDate);
		}
	}

	private void validateCarModelCode(
			BCcCarModelEO aCarModelEO,
			String aCarModelCode,
			BCnCarBrand aCarBrand) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity2(
				aCarModelEO,
				aCarModelCode,
				(e) -> carDAO.findCarModel(aCarBrand, e),
				BCrgSDBPBundle.CARMODEL_FACADE_CARMODELALREADYEXISTS,
				BCcgFacadeTOMetadata.ADMIN_CAR_CAR_MODEL_DETAIL_OTO.CAR_MODEL_CODE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public void deleteCarModel(BCcDataId aCarModelId, Long aChangeTimestamp) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);
		carModelEO.setChangeTimestamp(aChangeTimestamp);

		carDAO.deleteCarModel(carModelEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCiCarModelSetItemOTO> carModelSetItemList = carDAO.getCarModelSetItemList(aDataFilter);
		Long carModelSetItemCount = carDAO.getCarModelSetItemCount(aDataFilter);

		BCnPermissionLevel carModelSetCreationPermissionLevel = adminSecurityResolver.resolveCarModelSetCreationPermissionLevel(sessionUser);
		BCnPermissionLevel carModelSetListExportPermissionLevel = adminSecurityResolver.resolveCarModelSetListExportPermissionLevel(sessionUser);

		BCiCarModelSetBrowseViewOTO carModelSetBrowseViewOTO = carModelTOHelper.fillCarModelSetBrowseViewOTO(
				new BCcgdCarModelSetBrowseViewOTO(),
				carModelSetItemList,
				carModelSetItemCount,
				carModelSetCreationPermissionLevel,
				carModelSetListExportPermissionLevel);

		return carModelSetBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiGridConfigurationOTO modifyCarModelSetGridConfiguration(
			BCnCarModelSetGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_SET_LIST)
	public String getCarModelSetBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createCarModelSetBrowseExport(aFilter, aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_SET_LIST)
	public BCcDataId getCarModelSetBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCarModelSetBrowseExport(aFilter, null);
	}

	private BCcDataId createCarModelSetBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getCarDAO().getCarModelSetItemList(filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiCarModelSetDetailOTO getCarModelSetDetail(BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aCarModelSetId, null, null);
		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = carModelList.stream()
				.map(aCarModelEO -> carModelTOHelper.fillCarModelSetMemberItemOTO(new BCcgdCarModelSetMemberItemOTO(), aCarModelEO))
				.collect(Collectors.toList());

		BCnPermissionLevel carModelSetModificationPermissionLevel = adminSecurityResolver.resolveCarModelSetModificationPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetDeletionPermissionLevel = adminSecurityResolver.resolveCarModelSetDeletionPermissionLevel(
				sessionUser,
				aCarModelSetId);

		BCnPermissionLevel planningInstrumentTypeFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetPlanningInstrumentTypeFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetActiveFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel yearFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetYearFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);

		BCigdCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTO(
				new BCcgdCarModelSetDetailOTO(),
				carModelSetEO,
				carModelSetMemberItemList,
				planningInstrumentTypeFieldPermissionLevel,
				activeFieldPermissionLevel,
				yearFieldPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel);

		return carModelSetDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET)
	public BCiCarModelSetDetailOTO getCarModelSetDetailForNew() {

		BCnPermissionLevel carModelSetModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel planningInstrumentTypeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel activeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel yearFieldPermissionLevel = BCnPermissionLevel.ENABLED;

		Integer year = resolveDefaultYear(getSessionUser());

		BCigdCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTOForNew(
				new BCcgdCarModelSetDetailOTO(),
				year,
				planningInstrumentTypeFieldPermissionLevel,
				activeFieldPermissionLevel,
				yearFieldPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel);

		return carModelSetDetailOTO;
	}

	/**
	 * Returns either current year (when it is available) or highest available year
	 *
	 * @return year
	 */
	private Integer resolveDefaultYear(BCiSessionUser aSessionUser) {
		List<Integer> availableYearsSorted = getAvailableYearList(null, null);

		if (!availableYearsSorted.isEmpty()) {
			Integer currentYear = resolveCurrentYear(aSessionUser);
			if (availableYearsSorted.contains(currentYear)) {
				return currentYear;
			}
			else {
				return availableYearsSorted.get(availableYearsSorted.size() - 1);
			}
		}

		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET)
	public BCcDataId createCarModelSet(BCiNewCarModelSetITO aNewCarModelSetITO) {

		BCcCarModelSetEO carModelSetEO = new BCcCarModelSetEO();
		updateCarModelSetData(getSessionUser(), carModelSetEO, aNewCarModelSetITO);

		return carModelSetEO.getCarModelSetId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL_SET, paramName = "aChangedCarModelSetITO.carModelSetId")
	public void modifyCarModelSet(BCiChangedCarModelSetITO aChangedCarModelSetITO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aChangedCarModelSetITO.getCarModelSetId(), LockMode.PESSIMISTIC_WRITE);
		updateCarModelSetData(getSessionUser(), carModelSetEO, aChangedCarModelSetITO);
	}

	private void updateCarModelSetData(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			BCiCarModelSetITO aCarModelSetITO) {

		validateCarModelSetYear(aCarModelSetEO, aCarModelSetITO.getYear(), aCarModelSetITO.getPlanningInstrumentType());

		boolean changed = validateAndUpdateValue(
				aCarModelSetITO.getYear(),
				aCarModelSetEO.getYear(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelSetYearFieldPermissionLevel(aSessionUser, aCarModelSetEO.getCarModelSetId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.YEAR,
				aCarModelSetEO::setYear,
				false);
		changed = validateAndUpdateValue(
				aCarModelSetITO.getPlanningInstrumentType(),
				aCarModelSetEO.getPlanningInstrumentType(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelSetPlanningInstrumentTypeFieldPermissionLevel(
						aSessionUser,
						aCarModelSetEO.getCarModelSetId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.PLANNING_INSTRUMENT_TYPE,
				aCarModelSetEO::setPlanningInstrumentType,
				changed);
		changed = validateAndUpdateValue(
				aCarModelSetITO.isActive(),
				aCarModelSetEO.getActive(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveCarModelSetActiveFieldPermissionLevel(aSessionUser, aCarModelSetEO.getCarModelSetId()),
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.ACTIVE,
				aCarModelSetEO::setActive,
				changed);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (aCarModelSetEO.getCarModelSetId() == null) {
			aCarModelSetEO.setCreatedBy(userEO);
			aCarModelSetEO.setCreatedAt(currentDate);
			aCarModelSetEO.setChangedBy(userEO);
			aCarModelSetEO.setChangedAt(currentDate);

			carDAO.insertCarModelSet(aCarModelSetEO);
		}

		boolean carModelItemCollectionChanged = updateCarModelSetItemCollection(
				aSessionUser,
				aCarModelSetEO,
				aCarModelSetITO.getCarModelIdList());

		if (changed || carModelItemCollectionChanged) {

			aCarModelSetEO.setChangedBy(userEO);
			aCarModelSetEO.setChangedAt(currentDate);
		}
	}

	private boolean updateCarModelSetItemCollection(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			Collection<BCcDataId> aCarModelIdCollection) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Collection<BCcCarModelContextEO> carModelSetItemCollection = aCarModelSetEO.getCarModelContextCollection();
		Map<BCcDataId, BCcCarModelContextEO> carModelMap = aCarModelSetEO.getCarModelContextCollection().stream().collect(Collectors.toMap(
				(aItem) -> aItem.getCarModel().getCarModelId(),
				item -> item));

		boolean updated = false;

		int startSortOrderNumber;
		int[] sortOrderValues = BCsCommonDaoUtils.resolveMinAndMaxSortOrder(carModelSetItemCollection);
		if ((sortOrderValues[0] == 0 && sortOrderValues[1] == 0) // if collection is empty
				|| (aCarModelIdCollection.size() < sortOrderValues[0])) { // if there is enough space
			startSortOrderNumber = 0;
		}
		else {
			startSortOrderNumber = sortOrderValues[1];
		}

		BCnPermissionLevel carModelAddingPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelAddingPermissionLevel(
				getSessionUser(),
				aCarModelSetEO.getCarModelSetId());

		for (BCcDataId carModelId : aCarModelIdCollection) {
			BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);

			BCcCarModelContextEO carModelContextEO = carModelMap.remove(carModelId);
			++startSortOrderNumber;
			if (carModelContextEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(carModelAddingPermissionLevel)) {
					throw new IllegalStateException("Adding a car model " + carModelEO.getCarModelId() + " is not permitted");
				}

				carModelContextEO = new BCcCarModelContextEO();
				carModelContextEO.setCarModel(carModelEO);
				carModelContextEO.setCarModelSet(aCarModelSetEO);
				carModelContextEO.setSortOrder(startSortOrderNumber);
				carModelContextEO.setActive(true);
				carDAO.insertCarModelContext(carModelContextEO);

				updated = true;
			}
			else {
				if (carModelContextEO.getSortOrder() == null || carModelContextEO.getSortOrder() != startSortOrderNumber) {
					carModelContextEO.setSortOrder(startSortOrderNumber);
					updated = true;
				}
			}
		}

		carDAO.flush();

		if (!carModelMap.isEmpty()) {
			for (BCcCarModelContextEO carModelContextEO : carModelMap.values()) {
				BCnPermissionLevel carModelRemovingPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelRemovingPermissionLevel(
						aSessionUser,
						aCarModelSetEO.getCarModelSetId(),
						carModelContextEO.getCarModelId());

				if (!BCnPermissionLevel.ENABLED.equals(carModelRemovingPermissionLevel)) {
					throw new IllegalStateException("Removing a car model " + carModelContextEO.getCarModel().getCarModelId() + " is not permitted");
				}
				carDAO.deleteCarModelContext(carModelContextEO);

			}
			updated = true;
		}

		return updated;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public void deleteCarModelSet(BCcDataId aCarModelSetId, Long aChangeTimestamp) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.PESSIMISTIC_WRITE);
		carModelSetEO.setChangeTimestamp(aChangeTimestamp);

		carDAO.deleteCarModelSet(carModelSetEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiAvailableCarModelSetMemberItemOTO> getAvailableCarModelSetMemberItemList(BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		validateCarModelSetCreationOrModificationAccess(sessionUser, aCarModelSetId);

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiGeneralCarBrandSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				false);
		BCnPermissionLevel carModelSetCarModelAddingPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelAddingPermissionLevel(
				sessionUser,
				aCarModelSetId);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelSecurityCondition.getCarBrandCondition(), true);
		Stream<BCcCarModelEO> carModelSetStream;
		Set<BCcCarModelEO> usedCarModelSet;
		if (aCarModelSetId != null) {
			List<BCcCarModelEO> usedCarModelList = carDAO.getCarModelList(aCarModelSetId, null, null);

			carModelSetStream = Stream.concat(carModelList.stream(), usedCarModelList.stream());
			usedCarModelSet = new HashSet<>(usedCarModelList);
		}
		else {
			carModelSetStream = carModelList.stream();
			usedCarModelSet = Collections.emptySet();
		}

		Map<BCnCarBrand, List<BCiAvailableCarModelSetMemberItemOTO>> carModelMap = carModelSetStream.distinct()
				.sorted(Comparator.comparing(BCcCarModelEO::getSortOrder))
				.collect(Collectors.groupingBy(
						BCcCarModelEO::getCarBrand,
						Collectors.mapping(
								aCarModelEO -> {

									BCnPermissionLevel modificationPermissionLevel;
									boolean existingModel = usedCarModelSet.contains(aCarModelEO);
									if (existingModel) {
										modificationPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelRemovingPermissionLevel(
												sessionUser,
												aCarModelSetId,
												aCarModelEO.getCarModelId());
									}
									else {
										modificationPermissionLevel = carModelSetCarModelAddingPermissionLevel;
									}

									BCiAvailableCarModelSetMemberItemOTO availableCarModelSetMemberItemOTO = carModelTOHelper.fillAvailableCarModelSetMemberItemOTO(
											new BCcgdAvailableCarModelSetMemberItemOTO(),
											aCarModelEO,
											modificationPermissionLevel);

									return availableCarModelSetMemberItemOTO;
								},
								Collectors.toList())));

		List<BCiAvailableCarModelSetMemberItemOTO> availableCarModelSetMemberItemList = carModelMap.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(e -> carModelTOHelper.fillAvailableCarModelSetMemberItemOTO(
						new BCcgdAvailableCarModelSetMemberItemOTO(),
						e.getKey(),
						BCnPermissionLevel.ENABLED,
						e.getValue()))
				.collect(Collectors.toList());

		return availableCarModelSetMemberItemList;
	}

	private void validateCarModelSetCreationOrModificationAccess(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel;
		if (aCarModelSetId != null) {
			permissionLevel = adminSecurityResolver.resolveCarModelSetModificationPermissionLevel(aSessionUser, aCarModelSetId);
		}
		else {
			permissionLevel = adminSecurityResolver.resolveCarModelSetCreationPermissionLevel(aSessionUser);
		}
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not access available data for car model set");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<Integer> getAvailableYearList(
			BCcDataId aCarModelSetId,
			BCnPlanningInstrumentType aPlanningInstrumentType) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		validateCarModelSetCreationOrModificationAccess(getSessionUser(), aCarModelSetId);

		Integer min = 2020;
		Integer max = resolveCurrentYear(getSessionUser()) + 1;
		Set<Integer> availableYearsSet = getYears(min, max);

		List<BCcCarModelSetEO> carModelSetList = carDAO.getCarModelSetList(min, max, aPlanningInstrumentType, true);
		carModelSetList.forEach(aItem -> availableYearsSet.remove(aItem.getYear()));

		if (aCarModelSetId != null) {
			BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
			availableYearsSet.add(carModelSetEO.getYear());
		}

		List<Integer> availableYearsSortedList = availableYearsSet.stream().sorted().collect(Collectors.toList());

		return availableYearsSortedList;
	}

	private Set<Integer> getYears(Integer aMin, Integer aMax) {
		Set<Integer> result = new HashSet<>();
		for (int i = aMin; i <= aMax; ++i) {
			result.add(i);
		}
		return result;
	}

	private int resolveCurrentYear(BCiSessionUser aSessionUser) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int year = calendar.get(Calendar.YEAR);
		return year;
	}

	private void validateCarModelSetYear(
			BCcCarModelSetEO aCarModelSetEO,
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCsFacadeValidationUtils.validateDuplicity2(
				aCarModelSetEO,
				aYear,
				(e) -> carDAO.findCarModelSet(e, aPlanningInstrumentType, aCarModelSetEO.getDataSourceType()),
				BCrgSDBPBundle.CARMODEL_FACADE_CARMODELSETALREADYEXISTS,
				BCcgFacadeTOMetadata.ADMIN_CAR_CAR_MODEL_SET_DETAIL_OTO.YEAR);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCnPlanningInstrumentType> getAvailablePlanningInstrumentTypeList(BCcDataId aCarModelSetId, Integer aYear) {

		validateCarModelSetCreationOrModificationAccess(getSessionUser(), aCarModelSetId);
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Set<BCnPlanningInstrumentType> planningInstrumentTypeSet = new HashSet<>(Set.of(
				BCnPlanningInstrumentType.POTENTIAL_BASED_VOLUME_PLANNING,
				BCnPlanningInstrumentType.VOLUME_FORECAST,
				BCnPlanningInstrumentType.VOLUME_BUDGET));

		if (aYear != null) {
			List<BCcCarModelSetEO> carModelSetList = carDAO.getCarModelSetList(aYear);
			carModelSetList.forEach((aItem) -> planningInstrumentTypeSet.remove(aItem.getPlanningInstrumentType()));
		}

		if (aCarModelSetId != null) {
			BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
			BCnPlanningInstrumentType usedPlanningInstrumentType = carModelSetEO.getPlanningInstrumentType();
			if (usedPlanningInstrumentType != null) {
				planningInstrumentTypeSet.add(carModelSetEO.getPlanningInstrumentType());
			}
		}

		List<BCnPlanningInstrumentType> availablePlanningInstrumentTypeList = new ArrayList<>(planningInstrumentTypeSet);
		Collections.sort(availablePlanningInstrumentTypeList);

		return availablePlanningInstrumentTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCarBrand> getAvailableCarBrandList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralCarBrandSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				false);

		return carTOResolver.getAvailableCarBrandList(carModelSecurityCondition.getCarBrandCondition());
	}

}