package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionTemplateReportService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.report.BCiAffectedLcdvCodesReportService;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiCarModelSetConditionTemplateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCarModelFacade}
 * </p>
 * <p>
 * Description: Car Model facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 09:14
 */
@Service
public class BCcCarModelFacade extends BCcCommonFacade implements BCiCarModelFacade {

	private static final String CAR_MODEL_SET_ID_PARAM_NAME = "aCarModelSetId";
	private static final String CAR_MODEL_ID_PARAM_NAME = "aCarModelId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiCustomerContractTOResolver customerContractTOResolver;

	@Autowired
	private BCiCustomerContractConditionTemplateReportService customerContractConditionTemplateReportService;

	@Autowired
	private BCiAffectedLcdvCodesReportService affectedLcdvCodesReportService;

	/* Car Model Set */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId currentMandantId = sessionUser.getCurrentMandantId();

		List<BCiCarModelSetItemOTO> carModelSetItemList = carDAO.getCarModelSetItemList(
				currentMandantId,
				aDataFilter);
		Long carModelSetItemCount = carDAO.getCarModelSetItemCount(currentMandantId, aDataFilter);

		BCnPermissionLevel carModelSetListExportPermissionLevel = adminSecurityResolver.resolveCarModelListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel carModelSetCreationPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser, null);
		BCnPermissionLevel carModelSetConditionTemplateGenerationPermissionLevel = adminSecurityResolver.resolveCarModelSetConditionTemplateGenerationPermissionLevel(
				sessionUser,
				null);

		BCiCarModelSetBrowseViewOTO carModelSetBrowseViewOTO = carModelTOHelper.fillCarModelSetBrowseViewOTO(
				new BCcgdCarModelSetBrowseViewOTO(),
				carModelSetItemList,
				carModelSetItemCount,
				carModelSetListExportPermissionLevel,
				carModelSetCreationPermissionLevel,
				carModelSetConditionTemplateGenerationPermissionLevel);

		return carModelSetBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiGridConfigurationOTO modifyCarModelSetGridConfiguration(
			BCnCarModelSetGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_SET_LIST)
	public String getCarModelSetBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelSetBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_SET_LIST)
	public BCcDataId getCarModelSetBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCarModelSetBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarModelSetBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carDAO.getCarModelSetItemList(getSessionUser().getCurrentMandantId(), filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiCarModelSetDetailOTO getCarModelSetDetail(BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		boolean isCarModelSetUsed = carDAO.resolveIsCarModelSetUsed(aCarModelSetId);

		BCnPermissionLevel carModelSetCopyingPermissionLevel = adminSecurityResolver.resolveCarModelSetCreationPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetModificationPermissionLevel = adminSecurityResolver.resolveCarModelSetModificationPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetDeletionPermissionLevel = adminSecurityResolver.resolveCarModelSetDeletionPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetConditionTemplateGenerationPermissionLevel = adminSecurityResolver.resolveCarModelSetConditionTemplateGenerationPermissionLevel(
				sessionUser,
				aCarModelSetId);

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTO(
				new BCcgdCarModelSetDetailOTO(),
				carModelSetEO,
				isCarModelSetUsed,
				carModelSetCopyingPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel,
				carModelSetConditionTemplateGenerationPermissionLevel
		);

		return carModelSetDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiCarModelSetDetailOTO getCarModelSetDetailForNew(BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcCarModelSetEO carModelSetEO = null;
		if (aCarModelSetId != null) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();
			carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		}

		int currentYear = resolveCurrentYear(sessionUser);

		BCnPermissionLevel carModelSetCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetConditionTemplateGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTOForNew(
				new BCcgdCarModelSetDetailOTO(),
				carModelSetEO,
				currentYear,
				carModelSetCopyingPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel,
				carModelSetConditionTemplateGenerationPermissionLevel);

		return carModelSetDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCarModelSetMemberItemOTO getNewCarModelSetMember(BCcDataId aCarModelId, Integer aSortOrder) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

		BCiCarModelSetMemberItemOTO carModelSetMemberItemOTO = carModelTOHelper.fillCarModelSetMemberItemOTO(
				new BCcgdCarModelSetMemberItemOTO(),
				carModelEO,
				aSortOrder);

		return carModelSetMemberItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET)
	public BCcDataId createCarModelSet(BCiNewCarModelSetITO aNewCarModelSetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());

		BCcCarModelSetEO carModelSetEO = new BCcCarModelSetEO();
		carModelSetEO.setMandant(mandantEO);
		updateCarModelSetData(sessionUser, carModelSetEO, aNewCarModelSetITO);
		carModelSetEO = carDAO.insertCarModelSet(carModelSetEO);
		updateCarModelSetItemCollection(carModelSetEO, aNewCarModelSetITO);

		return carModelSetEO.getCarModelSetId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL_SET, paramName = "aChangedCarModelSetITO.carModelSetId")
	public void modifyCarModelSet(BCiChangedCarModelSetITO aChangedCarModelSetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aChangedCarModelSetITO.getCarModelSetId(), LockMode.PESSIMISTIC_WRITE);

		updateCarModelSetData(sessionUser, carModelSetEO, aChangedCarModelSetITO);
		carModelSetEO.setChangeTimestamp(aChangedCarModelSetITO.getChangeTimestamp());

		boolean updated = updateCarModelSetItemCollection(carModelSetEO, aChangedCarModelSetITO);
		if (updated) {
			carModelSetEO.setForceDirty(true);
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public void deleteCarModelSet(BCcDataId aCarModelSetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.PESSIMISTIC_WRITE);

		carDAO.deleteCarModelSet(carModelSetEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCarModelSetValidationResultOTO validateCarModelSet(List<BCcDataId> aCarModelIdList) {

		List<BCcDataId> invalidCarModelIdList = carCoreService.validateCarModelSet(aCarModelIdList);

		BCiMessageOTO messageOTO = null;
		boolean valid = true;

		if (invalidCarModelIdList != null && !invalidCarModelIdList.isEmpty()) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();

			List<BCcCarModelEO> carModelList = carDAO.getCarModelList(invalidCarModelIdList);
			String carModelNames = carModelList.stream()
					.sorted(Comparator.comparing(BCcCarModelEO::getCarModelCode))
					.map(e -> e.getCarModelCode() + " " + e.getCarModelName())
					.collect(Collectors.joining(", "));

			messageOTO = carModelTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING,
					BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELSETVALIDATION, carModelNames));
			valid = false;
		}

		BCiCarModelSetValidationResultOTO carModelSetValidationResultOTO = carModelTOHelper.fillCarModelSetValidationResultOTO(
				new BCcgdCarModelSetValidationResultOTO(),
				messageOTO,
				invalidCarModelIdList,
				valid
		);

		return carModelSetValidationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_CAR_MODEL_SET_CONDITION_TEMPLATE, paramName = "aCarModelSetConditionTemplateDataITO.carModelSetId")
	public BCcDataId getCarModelSetConditionTemplate(BCiCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO) {
		return createCarModelSetConditionTemplate(aCarModelSetConditionTemplateDataITO, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_CAR_MODEL_SET_CONDITION_TEMPLATE, paramName = "aCarModelSetConditionTemplateDataITO.carModelSetId")
	public String getCarModelSetConditionTemplateAsyncProcess(BCiCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelSetConditionTemplate(
				aCarModelSetConditionTemplateDataITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCarModelSetConditionTemplate(
			BCiCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractConditionTemplateReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractConditionTemplateReportData(
						aCarModelSetConditionTemplateDataITO.getCarModelSetId(),
						aCarModelSetConditionTemplateDataITO.getTemplateType(),
						aCarModelSetConditionTemplateDataITO.getCustomerContractTypeList()));
		return docId;
	}

	/**
	 * Updates the car model set data
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetEO the car model set EO
	 * @param aCarModelSetITO the car model set ITO
	 */
	private void updateCarModelSetData(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			BCiCarModelSetITO aCarModelSetITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		validateCarModelSetName(
				aCarModelSetEO,
				aCarModelSetITO.getCarModelSetName(),
				aCarModelSetITO.getYear(),
				aCarModelSetEO.getMandant().getMandantId());

		if (!aCarModelSetITO.getYear().equals(aCarModelSetEO.getYear())) {
			String carModelSetCode = carDAO.generateCarModelSetCode(
					aCarModelSetEO.getMandant(),
					BCnCarModelType.MANUAL,
					aCarModelSetITO.getYear());
			aCarModelSetEO.setCarModelSetCode(carModelSetCode);
		}

		validateCarModelSetActivity(aCarModelSetEO, aCarModelSetITO.isActive());

		aCarModelSetEO.setCarModelSetName(aCarModelSetITO.getCarModelSetName());
		aCarModelSetEO.setCarModelSetDescription(aCarModelSetITO.getDescription());
		aCarModelSetEO.setYear(aCarModelSetITO.getYear());
		aCarModelSetEO.setActive(aCarModelSetITO.isActive());
		aCarModelSetEO.setCarModelSetType(BCnCarModelType.MANUAL);

		if (aCarModelSetEO.getCarModelSetId() == null) {
			aCarModelSetEO.setCreatedBy(userEO);
			aCarModelSetEO.setCreatedAt(currentDate);
		}

		aCarModelSetEO.setChangedBy(userEO);
		aCarModelSetEO.setChangedAt(currentDate);
	}

	private void validateCarModelSetActivity(
			BCcCarModelSetEO aCarModelSetEO,
			boolean aIsActive) {

		if (!aIsActive && aCarModelSetEO.getCarModelSetId() != null) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			List<BCcCustomerContractConditionEO> customerContractConditionList = customerDAO.resolveCustomerContractConditionList(
					null,
					null,
					currentDate,
					aCarModelSetEO.getCarModelSetId(),
					null);

			if (!customerContractConditionList.isEmpty()) {

				String contractTypeNames = customerContractConditionList.stream()
						.map(e -> e.getCustomerContractType().getCustomerContractTypeName())
						.collect(Collectors.joining(","));

				throw validationException(
						BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_SET_DETAIL_OTO.ACTIVE,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.FACADE_CARMODEL_CANTDEACTIVATEMODELSET,
								contractTypeNames),
						BCnMessageType.ERROR);
			}
		}
	}

	/**
	 * Updates the car model set item collection data
	 *
	 * @param aCarModelSetEO the car model set EO
	 * @param aCarModelSetITO the car model set ITO
	 * @return <code>true</code> if the car model set item collection have been changed; <code>false</code> otherwise
	 */
	private boolean updateCarModelSetItemCollection(BCcCarModelSetEO aCarModelSetEO, BCiCarModelSetITO aCarModelSetITO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Collection<BCcCarModelSetItemEO> carModelSetItemCollection = aCarModelSetEO.getCarModelSetItemCollection();
		Map<BCcDataId, BCcCarModelSetItemEO> carModelMap = carModelSetItemCollection.stream()
				.collect(Collectors.toMap((aItem) -> aItem.getCarModel().getCarModelId(), item -> item));

		boolean updated = false;

		int startSortOrderNumber;
		int[] sortOrderValues = BCsCommonDaoUtils.resolveMinAndMaxSortOrder(carModelSetItemCollection);
		if ((sortOrderValues[0] == 0 && sortOrderValues[1] == 0) // if collection is empty
				|| (aCarModelSetITO.getCarModelIdList().size() < sortOrderValues[0])) { // if there is enough space
			startSortOrderNumber = 0;
		}
		else {
			startSortOrderNumber = sortOrderValues[1];
		}

		for (BCcDataId carModelId : aCarModelSetITO.getCarModelIdList()) {
			BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(carModelEO.getMandant().getMandant(), aCarModelSetEO.getMandant().getMandant())) {
				throw new BCxInvalidDataException("Mandant from car model set is different!");
			}
			if (!BCsObjectUtils.objectsEqual(carModelEO.getCarModelType(), aCarModelSetEO.getCarModelSetType())) {
				throw new BCxInvalidDataException("Incompatible car model/set type! The car model+[" + carModelEO.getCarModelId()
						+ "] must have the same type as car model set!");
			}

			BCcCarModelSetItemEO carModelSetItemEO = carModelMap.remove(carModelId);
			++startSortOrderNumber;
			if (carModelSetItemEO == null) {
				carModelSetItemEO = new BCcCarModelSetItemEO();
				carModelSetItemEO.setCarModel(carModelEO);
				carModelSetItemEO.setCarModelSet(aCarModelSetEO);
				carModelSetItemEO.setSortOrder(startSortOrderNumber);
				carDAO.insertCarModelSetItem(carModelSetItemEO);
				updated = true;
			}
			else {
				if (carModelSetItemEO.getSortOrder() != startSortOrderNumber) {
					carModelSetItemEO.setSortOrder(startSortOrderNumber);
					updated = true;
				}
			}
		}

		carDAO.flush();

		if (!carModelMap.isEmpty()) {
			for (BCcCarModelSetItemEO carModelSetItemEO : carModelMap.values()) {
				carDAO.deleteCarModelSetItem(carModelSetItemEO);
			}
			updated = true;
		}

		List<BCcDataId> carModelIdList = carCoreService.validateCarModelSet(aCarModelSetITO.getCarModelIdList());
		if (!carModelIdList.isEmpty()) {
			List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelIdList);
			String carModelNames = carModelList.stream()
					.sorted(Comparator.comparing(BCcCarModelEO::getCarModelCode))
					.map(e -> e.getCarModelCode() + " " + e.getCarModelName())
					.collect(Collectors.joining(", "));

			throw validationException(
					BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_SET_ITO.CAR_MODEL_ID_LIST,
					BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELIDLIST, carModelNames),
					BCnMessageType.WARNING);
		}

		return updated;
	}

	/**
	 * Validates the car model set name
	 *
	 * @param aCarModelSetEO the tested car model set
	 * @param aCarModelSetName the new car model set name
	 */
	private void validateCarModelSetName(BCcCarModelSetEO aCarModelSetEO, String aCarModelSetName, Integer aYear, BCcDataId aMandantId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcCarModelSetEO foundCarModelSetEO = carDAO.findCarModelSetByName(aMandantId, aYear, aCarModelSetName);

		if ((foundCarModelSetEO == null) || (BCsObjectUtils.objectsEqual(aCarModelSetEO, foundCarModelSetEO))) {
			return;
		}

		throw validationException(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_SET_ITO.CAR_MODEL_SET_NAME,
				BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELSETNAMEALREADYEXIST),
				BCnMessageType.WARNING);
	}

	/* Car Model */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiCarModelBrowseViewOTO getCarModelBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId currentMandantId = sessionUser.getCurrentMandantId();

		List<BCiCarModelFlatItemOTO> carModelFlatItemList = carDAO.getCarModelItemList(currentMandantId, aDataFilter);
		Long carModelItemCount = carDAO.getCarModelItemCount(currentMandantId, aDataFilter);

		List<BCiCarModelItemOTO> carModelItemList = carModelFlatItemList.stream()
				.map(e -> carModelTOHelper.fillCarModelItemOTO(new BCcgdCarModelItemOTO(), e))
				.collect(Collectors.toList());

		BCnPermissionLevel carModelListExportPermissionLevel = adminSecurityResolver.resolveCarModelListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel carModelCreationPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser, null);
		BCnPermissionLevel affectedLcdvCodesReportGenerationPermissionLevel = adminSecurityResolver.resolveAffectedLcdvCodesReportGenerationPermissionLevel(
				sessionUser,
				null);

		BCiCarModelBrowseViewOTO carModelBrowseViewOTO = carModelTOHelper.fillCarModelBrowseViewOTO(
				new BCcgdCarModelBrowseViewOTO(),
				carModelItemList,
				carModelItemCount,
				carModelListExportPermissionLevel,
				carModelCreationPermissionLevel,
				affectedLcdvCodesReportGenerationPermissionLevel);

		return carModelBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			BCnCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_LIST)
	public String getCarModelBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_LIST)
	public BCcDataId getCarModelBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCarModelBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarModelBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carDAO.getCarModelItemList(getSessionUser().getCurrentMandantId(), filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetail(BCcDataId aCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel carModelCopyingPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelModificationPermissionLevel = adminSecurityResolver.resolveCarModelModificationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelDeletionPermissionLevel = adminSecurityResolver.resolveCarModelDeletionPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel affectedLcdvCodesReportGenerationPermissionLevel = adminSecurityResolver.resolveAffectedLcdvCodesReportGenerationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = adminSecurityResolver.resolveCarModelAttributeModificationPermissionLevel(
				sessionUser,
				aCarModelId);

		return carModelTOResolver.getCarModelDetail(
				sessionUser,
				aCarModelId,
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				affectedLcdvCodesReportGenerationPermissionLevel,
				carModelAttributeModificationPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetailForNew(BCcDataId aCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();
		return carModelTOResolver.getCarModelDetailForNew(sessionUser, BCnCarModelType.MANUAL, aCarModelId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL)
	public BCcDataId createCarModel(BCiNewCarModelITO aNewCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();
		return carModelTOResolver.createCarModel(sessionUser, aNewCarModelITO, BCnCarModelType.MANUAL);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL, paramName = "aChangedCarModelITO.carModelId")
	public BCiCarModelModificationResultOTO modifyCarModel(BCiChangedCarModelITO aChangedCarModelITO, boolean aUpdateUsedCarModel) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel carModelAttributeModificationPermissionLevel = adminSecurityResolver.resolveCarModelAttributeModificationPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());

		return carModelTOResolver.modifyCarModel(
				sessionUser,
				aChangedCarModelITO.getCarModelId(),
				aChangedCarModelITO,
				aChangedCarModelITO.getChangeTimestamp(),
				BCnCarModelType.MANUAL,
				aUpdateUsedCarModel,
				carModelAttributeModificationPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public void deleteCarModel(BCcDataId aCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);

		carDAO.deleteCarModel(carModelEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_AFFECTED_LCDV_CODES_REPORT, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCcDataId getAffectedLcdvCodesReport(BCcDataId aCarModelId) {
		return createAffectedLcdvCodesReport(aCarModelId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_AFFECTED_LCDV_CODES_REPORT, paramName = CAR_MODEL_ID_PARAM_NAME)
	public String getAffectedLcdvCodesReportAsyncProcess(BCcDataId aCarModelId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createAffectedLcdvCodesReport(
				aCarModelId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createAffectedLcdvCodesReport(final BCcDataId aCarModelId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				affectedLcdvCodesReportService,
				aProcessTask,
				() -> carModelTOResolver.resolveAffectedLcdvCodesReportData(aCarModelId));
		return docId;
	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = carTOResolver.getAvailableCarLineList(
				sessionUser.getCurrentMandantId(),
				aSearchPattern);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aCarLineId,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<String, String>> keyValueList = carTOResolver.getAvailableCarModelAttributeValueList(
				sessionUser.getCurrentMandantId(),
				aCarModelAttributeType,
				aCarLineId,
				aSearchPattern);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiKeyValueOTO<String, String> getDefaultCarUtilization(@NotNull BCcDataId aCarLineId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcExternalCarLineEO externalCarLineEO = carDAO.getExternalCarLine(aCarLineId, LockMode.NONE);
		String attributeCode = externalCarLineEO.getAttributeCode();

		String utilizationCode = null;
		if (StringUtils.startsWith(attributeCode, "1")) {
			utilizationCode = BCsCommonDaoConsts.PRIVATE_CAR_MODEL_UTILIZATION_CODE;
		}
		else if (StringUtils.startsWith(attributeCode, "2")) {
			utilizationCode = BCsCommonDaoConsts.BUSINESS_CAR_MODEL_UTILIZATION_CODE;
		}

		BCiKeyValueOTO<String, String> defaultKeyValueOTO = null;
		if (utilizationCode != null) {
			BCcExternalCarUtilizationEO externalCarUtilizationEO = carDAO.findExternalCarUtilization(
					externalCarLineEO.getMandantId(),
					utilizationCode);

			if (externalCarUtilizationEO != null) {
				defaultKeyValueOTO = carModelTOHelper.fillCarModelAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), externalCarUtilizationEO);
			}
		}

		return defaultKeyValueOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			Integer aYear,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(
				sessionUser.getCurrentMandantId(),
				aYear,
				BCnCarModelType.MANUAL,
				null,
				null,
				aExcludedCarModelIdList,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelOTOList = carModelList.stream()
				.map(e -> carModelTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), e.getCarModelName()))
				.collect(Collectors.toList());

		return carModelOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableYearList() {

		BCiSessionUser sessionUser = getSessionUser();

		int year = resolveCurrentYear(sessionUser) + 1;
		final int minYear = 2018;

		List<Integer> yearList = new ArrayList<>();
		while (minYear <= year) {
			yearList.add(year--);
		}

		return yearList;
	}

	private int resolveCurrentYear(BCiSessionUser aSessionUser) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int year = calendar.get(Calendar.YEAR);
		return year;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCustomerContractConditionTemplateType> getAvailableCustomerContractConditionTemplateTypeList() {

		BCnMandant mandant = getSessionUser().getCurrentMandant();

		List<BCnCustomerContractConditionTemplateType> availableList = Stream.of(BCnCustomerContractConditionTemplateType.values())
				.filter(e -> !e.isInternal())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMandant(), mandant))
				.collect(Collectors.toList());

		return availableList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerContractTypeList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				true,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = carModelTOHelper.createLibraryItemList(customerContractTypeList);
		return keyValueList;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiLocalizedEnumOTO> getAvailableCarModelTypeListForFilter() {

		List<BCiLocalizedEnumOTO> enumList = Stream.of(
				BCnCarModelType.IMPORT,
				BCnCarModelType.MANUAL)
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());

		return enumList;
	}

}
