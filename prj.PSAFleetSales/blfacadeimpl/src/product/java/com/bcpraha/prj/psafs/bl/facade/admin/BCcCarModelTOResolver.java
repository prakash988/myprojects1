package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarModelAttributeData;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdAffectedLcdvCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCarModelTOResolver}
 * </p>
 * <p>
 * Description: Car model TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2019 2:50 PM
 */
@Service
public class BCcCarModelTOResolver extends BCcCommonTOResolver implements BCiCarModelTOResolver {

	private static final Integer MAX_CAR_MODEL_ATTRIBUTE_COUNT = 25;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	public BCiCarModelDetailOTO getCarModelDetail(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

		boolean isCarModelUsed = carDAO.resolveIsCarModelUsed(aCarModelId);

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(carModelEO);
		BCcDataId externalCarLineId = externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null;

		Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> carModelAttributeDataMap = carModelEO.getCarModelAttributeCollection().stream()
				.map(e -> carTOResolver.resolveCarModelAttributeData(externalCarLineId, e))
				.collect(Collectors.groupingBy(BCiCarModelAttributeData::getAttributeType));

		BCiCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTO(
				new BCcgdCarModelDetailOTO(),
				carModelEO,
				externalCarLineEO,
				isCarModelUsed,
				carModelAttributeDataMap,
				aCarModelCopyingPermissionLevel,
				aCarModelModificationPermissionLevel,
				aCarModelDeletionPermissionLevel,
				aAffectedLcdvCodesReportGenerationPermissionLevel,
				aCarModelAttributeModificationPermissionLevel);

		return carModelDetailOTO;
	}

	@Override
	public BCiCarModelDetailOTO getCarModelDetailForNew(BCiSessionUser aSessionUser, BCnCarModelType aCarModelType, BCcDataId aCarModelId) {

		BCcCarModelEO carModelEO = null;
		BCcExternalCarLineEO externalCarLineEO = null;
		Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> carModelAttributeDataMap = Collections.emptyMap();

		if (aCarModelId != null) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();

			carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);
			externalCarLineEO = resolveExternalCarLine(carModelEO);

			BCcDataId externalCarLineId = externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null;

			carModelAttributeDataMap = carModelEO.getCarModelAttributeCollection().stream()
					.map(e -> carTOResolver.resolveCarModelAttributeData(externalCarLineId, e))
					.collect(Collectors.groupingBy(BCiCarModelAttributeData::getAttributeType));
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);

		BCnPermissionLevel carModelCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel affectedLcdvCodesReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTOForNew(
				new BCcgdCarModelDetailOTO(),
				aCarModelType,
				carModelEO,
				externalCarLineEO,
				carModelAttributeDataMap,
				currentYear,
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				affectedLcdvCodesReportGenerationPermissionLevel,
				carModelAttributeModificationPermissionLevel);

		return carModelDetailOTO;
	}

	private BCcExternalCarLineEO resolveExternalCarLine(BCcCarModelEO aCarModelEO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelAttributeEO carModelCarLineAttributeEO = aCarModelEO.getCarModelAttributeCollection().stream()
				.filter((aCarModelAttribute) -> BCnCarModelAttributeType.CAR_LINE.equals(aCarModelAttribute.getAttributeType()))
				.findFirst()
				.orElse(null);

		BCcExternalCarLineEO carLineEO = null;
		if (carModelCarLineAttributeEO != null) {
			carLineEO = carDAO.findExternalCarLine(aCarModelEO.getMandantId(), carModelCarLineAttributeEO.getValue());
		}

		return carLineEO;
	}

	@Override
	public BCcDataId createCarModel(BCiSessionUser aSessionUser, BCiCarModelITO aCarModelITO, BCnCarModelType aCarModelType) {
		BCiDaoManager daoManager = getDaoManager();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aSessionUser.getCurrentMandantId());

		BCcCarModelEO carModelEO = new BCcCarModelEO();
		carModelEO.setMandant(mandantEO);
		updateCarModelData(aSessionUser, carModelEO, aCarModelITO, aCarModelType);
		carModelEO = carDAO.insertCarModel(carModelEO);

		updateCarModelAttributes(carModelEO, aCarModelITO, BCnPermissionLevel.ENABLED);

		return carModelEO.getCarModelId();
	}

	@Override
	public BCiCarModelModificationResultOTO modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType,
			boolean aUpdateUsedCarModel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);

		List<BCcCustomerContractConditionEO> customerContractConditionList = customerDAO.resolveCustomerContractConditionList(
				null,
				null,
				null,
				null,
				carModelEO.getCarModelId());

		BCiCarModelModificationResultOTO carModelModificationResultOTO;

		if (!customerContractConditionList.isEmpty() && !aUpdateUsedCarModel) {
			Integer carBonusApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
					null,
					null,
					null,
					carModelEO.getCarModelId());

			carModelModificationResultOTO = carModelTOHelper.fillCarModelModificationResultOTO(
					new BCcgdCarModelModificationResultOTO(),
					false,
					true,
					customerContractConditionList.size(),
					carBonusApplicationCount);

		}
		else {

			updateCarModelData(aSessionUser, carModelEO, aCarModelITO, aCarModelType);
			if (aChangeTimestamp != null) {
				carModelEO.setChangeTimestamp(aChangeTimestamp);
			}

			boolean updated = updateCarModelAttributes(carModelEO, aCarModelITO, aCarModelAttributeModificationPermissionLevel);
			if (updated) {
				carModelEO.setForceDirty(true);
				carDAO.flush();
				validateCarModelSetConsistency(carModelEO);
			}

			carModelModificationResultOTO = carModelTOHelper.fillCarModelModificationResultOTO(
					new BCcgdCarModelModificationResultOTO(),
					true,
					false,
					null,
					null);
		}

		return carModelModificationResultOTO;
	}

	@Override
	public List<BCcExternalCarModelVersionEO> resolveExternalCarModelVersionList(BCcCarModelEO aCarModelEO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Map<BCnCarModelAttributeType, BCcCarModelAttributeCondition> attributeConditionMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(
						BCcCarModelAttributeEO::getAttributeType,
						Collectors.collectingAndThen(Collectors.toSet(), BCcCarModelAttributeCondition::new)));

		BCcCarModelAttributeCondition carLineCondition = attributeConditionMap.get(BCnCarModelAttributeType.CAR_LINE);
		BCcCarModelAttributeCondition bodyCondition = attributeConditionMap.get(BCnCarModelAttributeType.BODY);
		BCcCarModelAttributeCondition designCondition = attributeConditionMap.get(BCnCarModelAttributeType.DESIGN);
		BCcCarModelAttributeCondition engineCondition = attributeConditionMap.get(BCnCarModelAttributeType.ENGINE);
		BCcCarModelAttributeCondition gearBoxCondition = attributeConditionMap.get(BCnCarModelAttributeType.GEAR_BOX);
		BCcCarModelAttributeCondition countryCondition = attributeConditionMap.get(BCnCarModelAttributeType.COUNTRY);
		BCcCarModelAttributeCondition customerSegmentCondition = attributeConditionMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT);
		BCcCarModelAttributeCondition utilizationCondition = attributeConditionMap.get(BCnCarModelAttributeType.UTILIZATION);
		BCcCarModelAttributeCondition fuelCondition = attributeConditionMap.get(BCnCarModelAttributeType.FUEL);
		BCcCarModelAttributeCondition modelYearCondition = attributeConditionMap.get(BCnCarModelAttributeType.MODEL_YEAR);

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carDAO.getExternalCarModelVersionList(
				aCarModelEO.getMandantId(),
				carLineCondition != null ? carLineCondition.getIncludeCodeSet() : null,
				carLineCondition != null ? carLineCondition.getExcludeCodeSet() : null,
				bodyCondition != null ? bodyCondition.getIncludeCodeSet() : null,
				bodyCondition != null ? bodyCondition.getExcludeCodeSet() : null,
				designCondition != null ? designCondition.getIncludeCodeSet() : null,
				designCondition != null ? designCondition.getExcludeCodeSet() : null,
				engineCondition != null ? engineCondition.getIncludeCodeSet() : null,
				engineCondition != null ? engineCondition.getExcludeCodeSet() : null,
				gearBoxCondition != null ? gearBoxCondition.getIncludeCodeSet() : null,
				gearBoxCondition != null ? gearBoxCondition.getExcludeCodeSet() : null,
				countryCondition != null ? countryCondition.getIncludeCodeSet() : null,
				countryCondition != null ? countryCondition.getExcludeCodeSet() : null,
				customerSegmentCondition != null ? customerSegmentCondition.getIncludeCodeSet() : null,
				customerSegmentCondition != null ? customerSegmentCondition.getExcludeCodeSet() : null,
				modelYearCondition != null ? modelYearCondition.getIncludeCodeSet() : null,
				modelYearCondition != null ? modelYearCondition.getExcludeCodeSet() : null,
				fuelCondition != null ? fuelCondition.getIncludeCodeSet() : null,
				fuelCondition != null ? fuelCondition.getExcludeCodeSet() : null,
				utilizationCondition != null ? utilizationCondition.getIncludeCodeSet() : null,
				utilizationCondition != null ? utilizationCondition.getExcludeCodeSet() : null,
				BCnCarModelAttributeState.OPEN,
				BCnCarModelAttributeState.DEPRECATED);
		return externalCarModelVersionList;
	}

	@Override
	public BCiAffectedLcdvCodesReportDataOTO resolveAffectedLcdvCodesReportData(BCcDataId aCarModelId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = resolveExternalCarModelVersionList(carModelEO);

		List<BCiAffectedLcdvCodesReportItemOTO> reportItemList = externalCarModelVersionList.stream().map(e -> carModelTOHelper.fillAffectedLcdvCodesReportItemOTO(
				new BCcgdAffectedLcdvCodesReportItemOTO(), e))
				.collect(Collectors.toList());

		BCiAffectedLcdvCodesReportDataOTO affectedLcdvCodesReportDataOTO = carModelTOHelper.fillAffectedLcdvCodesReportDataOTO(
				new BCcgdAffectedLcdvCodesReportDataOTO(),
				carModelEO,
				reportItemList);

		return affectedLcdvCodesReportDataOTO;
	}

	private void validateCarModelSetConsistency(BCcCarModelEO aCarModelEO) {

		String invalidCarModelSetCodes = aCarModelEO.getCarModelSetItemCollection().stream()
				.map(BCcCarModelSetItemEO::getCarModelSet)
				.filter(e -> {
					List<BCcDataId> carModelIdList = e.getCarModelSetItemCollection().stream()
							.map(BCcCarModelSetItemEO::getCarModel)
							.map(BCcCarModelEO::getCarModelId)
							.collect(Collectors.toList());

					List<BCcDataId> invalidCarModelIdList = carCoreService.validateCarModelSet(carModelIdList);
					return !invalidCarModelIdList.isEmpty();
				})
				.map(e -> e.getCarModelSetCode() + " " + e.getCarModelSetName())
				.collect(Collectors.joining(", "));

		if (StringUtils.isNotEmpty(invalidCarModelSetCodes)) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELSETSCONSISTENCYHASBEENCORRUPTED,
							invalidCarModelSetCodes),
					BCnMessageType.ERROR);
		}
	}

	/**
	 * Updates the car model data
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelEO the car model EO
	 * @param aCarModelITO the car model ITO
	 */
	private void updateCarModelData(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			BCiCarModelITO aCarModelITO,
			BCnCarModelType aCarModelType) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		validateCarModelName(
				aCarModelEO,
				aCarModelEO.getMandant().getMandantId(),
				aCarModelITO.getYear(),
				aCarModelType,
				aCarModelITO.getCarModelName());

		if (!BCsObjectUtils.objectsEqual(aCarModelITO.getYear(), aCarModelEO.getYear())) {
			aCarModelEO.setCarModelCode(carDAO.generateCarModelCode(aCarModelEO.getMandant(), aCarModelType, aCarModelITO.getYear()));
		}
		aCarModelEO.setCarModelName(aCarModelITO.getCarModelName());
		aCarModelEO.setCarModelDescription(aCarModelITO.getDescription());
		aCarModelEO.setYear(aCarModelITO.getYear());
		aCarModelEO.setLcdvCode(null);
		aCarModelEO.setFullLcdvCode(null);
		aCarModelEO.setActive(aCarModelITO.isActive());
		aCarModelEO.setSpecificCarModel(false);
		aCarModelEO.setState(null);
		aCarModelEO.setSignificant(null);

		if (aCarModelEO.getCarModelId() == null) {
			aCarModelEO.setCarModelType(aCarModelType);
			aCarModelEO.setUpdateEnabled(true);
			aCarModelEO.setCreatedBy(userEO);
			aCarModelEO.setCreatedAt(currentDate);
		}

		aCarModelEO.setChangedBy(userEO);
		aCarModelEO.setChangedAt(currentDate);
	}

	/**
	 * Validates the car model name
	 *
	 * @param aCarModelEO the tested car model
	 * @param aMandantId the identifier of the mandant
	 * @param aYear the year
	 * @param aCarModelType the car model type
	 * @param aCarModelName the new car model name
	 */
	private void validateCarModelName(
			BCcCarModelEO aCarModelEO,
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		if (BCnCarModelType.CUSTOM.equals(aCarModelType)) {
			/* There can be many custom car models with the same name but in different context. The unique names are ensured in the context of the particular customer contract period. */
			return;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcCarModelEO foundCarModelEO = carDAO.findCarModelByName(aMandantId, aYear, aCarModelType, aCarModelName);

		if ((foundCarModelEO == null) || (BCsObjectUtils.objectsEqual(aCarModelEO, foundCarModelEO))) {
			return;
		}

		throw validationException(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITO.CAR_MODEL_NAME,
				BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELNAMEALREADYEXIST),
				BCnMessageType.WARNING);
	}

	private boolean updateCarModelAttributes(
			BCcCarModelEO aCarModelEO,
			BCiCarModelITO aCarModelITO,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalCarLineEO externalCarLineEO = carDAO.getExternalCarLine(aCarModelITO.getCarLineId(), LockMode.NONE);

		Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> carModelAttributeTypeMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(
						BCcCarModelAttributeEO::getAttributeType,
						Collectors.toMap(BCcCarModelAttributeEO::getValue, Function.identity())));

		boolean carLineUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.CAR_LINE,
				Collections.singletonList(externalCarLineEO.getCarLineCode()),
				carModelAttributeTypeMap);
		boolean carUtilizationUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.UTILIZATION,
				Collections.singletonList(aCarModelITO.getCarUtilization()),
				carModelAttributeTypeMap);
		boolean carBodyUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarBody(),
				BCnCarModelAttributeType.BODY,
				carModelAttributeTypeMap);
		boolean carDesignUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarDesign(),
				BCnCarModelAttributeType.DESIGN,
				carModelAttributeTypeMap);
		boolean carEngineUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarEngine(),
				BCnCarModelAttributeType.ENGINE,
				carModelAttributeTypeMap);
		boolean carGearBoxUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarGearBox(),
				BCnCarModelAttributeType.GEAR_BOX,
				carModelAttributeTypeMap);
		boolean carCountryUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarCountry(),
				BCnCarModelAttributeType.COUNTRY,
				carModelAttributeTypeMap);
		boolean carCustomerSegmentUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarCustomerSegment(),
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				carModelAttributeTypeMap);
		boolean carModelYearUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarModelYear(),
				BCnCarModelAttributeType.MODEL_YEAR,
				carModelAttributeTypeMap);
		boolean carFuelUpdated = updateCarModelAttribute(
				aCarModelEO,
				externalCarLineEO.getExternalCarLineId(),
				aCarModelITO.getCarFuel(),
				BCnCarModelAttributeType.FUEL,
				carModelAttributeTypeMap);

		boolean updated = carLineUpdated || carBodyUpdated || carDesignUpdated || carEngineUpdated || carGearBoxUpdated || carCountryUpdated
				|| carCustomerSegmentUpdated || carModelYearUpdated || carFuelUpdated || carUtilizationUpdated;

		if (updated && !BCnPermissionLevel.ENABLED.equals(aCarModelAttributeModificationPermissionLevel)) {
			throw new IllegalArgumentException("The car model attributes can not be modified!");
		}

		return updated;
	}

	private boolean updateCarModelAttribute(
			BCcCarModelEO aCarModelEO,
			BCcDataId aCarLineId,
			BCiCarModelAttributeITO aCarModelAttributeITO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> aCarModelAttributeTypeMap) {

		return updateCarModelAttribute(
				aCarModelEO,
				aCarLineId,
				aCarModelAttributeITO.getCarModelAttributeAssignmentType(),
				aCarModelAttributeType,
				aCarModelAttributeITO.getValueList(),
				aCarModelAttributeTypeMap);

	}

	private boolean updateCarModelAttribute(
			BCcCarModelEO aCarModelEO,
			BCcDataId aCarLineId,
			BCnCarModelAttributeAssignmentType aCarModelAttributeAssignmentType,
			BCnCarModelAttributeType aCarModelAttributeType,
			List<String> aValueList,
			Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> aCarModelAttributeTypeMap) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		boolean updated = false;
		boolean newIncludedValue = resolveIsAttributeIncluded(aCarModelAttributeAssignmentType, aValueList);

		Map<String, BCcCarModelAttributeEO> carModelAttributeMap = aCarModelAttributeTypeMap.getOrDefault(
				aCarModelAttributeType,
				Collections.emptyMap());

		if (aValueList != null) {

			if (aValueList.size() > MAX_CAR_MODEL_ATTRIBUTE_COUNT) {
				throw localizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_TOOMANYATTRIBUTES), BCnMessageType.WARNING);
			}

			HashSet<String> carModelAttributeSet = new HashSet<>();

			for (String attributeValue : aValueList) {
				BCcCarModelAttributeEO carModelAttributeEO = carModelAttributeMap.remove(attributeValue);

				if (carModelAttributeEO == null) {
					validateCarModelAttribute(aCarModelEO, aCarLineId, aCarModelAttributeType, attributeValue, carModelAttributeSet, true);

					carModelAttributeEO = new BCcCarModelAttributeEO();
					carModelAttributeEO.setCarModel(aCarModelEO);
					carModelAttributeEO.setAttributeType(aCarModelAttributeType);
					carModelAttributeEO.setValue(attributeValue);
					carModelAttributeEO.setIncluded(newIncludedValue);
					carDAO.insertCarModelAttribute(carModelAttributeEO);
					updated = true;
				}
				else {
					validateCarModelAttribute(aCarModelEO, aCarLineId, aCarModelAttributeType, attributeValue, carModelAttributeSet, false);

					if (newIncludedValue != carModelAttributeEO.isIncluded()) {
						updated = true;
					}
					carModelAttributeEO.setIncluded(newIncludedValue);
				}
			}
		}

		if (!carModelAttributeMap.isEmpty()) {
			updated = true;
		}

		for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeMap.values()) {
			carDAO.deleteCarModelAttribute(carModelAttributeEO);
		}

		return updated;
	}

	private boolean resolveIsAttributeIncluded(BCnCarModelAttributeAssignmentType aCarModelAttributeAssignmentType, List<String> aValueList) {

		if (BCnCarModelAttributeAssignmentType.IGNORE.equals(aCarModelAttributeAssignmentType) && !(aValueList == null
				|| aValueList.isEmpty())) {
			throw new IllegalArgumentException("The attribute value list must be empty!");
		}

		return aCarModelAttributeAssignmentType.isIncluded();
	}

	private void validateCarModelAttribute(
			BCcCarModelEO aCarModelEO,
			BCcDataId aCarLineId,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aAttributeValue,
			Set<String> aCarModelAttributeSet,
			boolean aValidateExternalAttribute) {

		if (StringUtils.isEmpty(aAttributeValue)) {
			throw new IllegalArgumentException("Car model attribute cant be empty!");
		}

		boolean isAttributeUnique = aCarModelAttributeSet.add(aAttributeValue);
		if (!isAttributeUnique) {
			throw new IllegalArgumentException("The car model attribute is duplicated [" + aAttributeValue + "] !");
		}

		if (BCnCarModelAttributeType.MODEL_YEAR.equals(aCarModelAttributeType)) {

			if (aAttributeValue.length() != 2 || aAttributeValue.startsWith("*")) {
				throw new IllegalArgumentException("Car model year attribute code must have 2 characters and can't start with star!!");
			}

		}
		else if (aValidateExternalAttribute) {
			BCiExternalCarModelAttributeEO externalCarModelAttributeEO = carTOResolver.resolveExternalCarModelAttribute(
					aCarModelEO.getMandantId(),
					aCarLineId,
					aCarModelAttributeType,
					aAttributeValue);

			if (externalCarModelAttributeEO == null) {
				throw new IllegalArgumentException("There does not exist external car model attribute for [" + aAttributeValue + "]!");
			}
		}
	}

	private static final class BCcCarModelAttributeCondition {

		private final Set<String> includeCodeSet = new HashSet<>();
		private final Set<String> excludeCodeSet = new HashSet<>();

		private BCcCarModelAttributeCondition(Collection<BCcCarModelAttributeEO> aCarModelAttributeCollection) {

			for (BCcCarModelAttributeEO carModelAttributeEO : aCarModelAttributeCollection) {
				if (carModelAttributeEO.isIncluded()) {
					includeCodeSet.add(carModelAttributeEO.getValue());
				}
				else {
					excludeCodeSet.add(carModelAttributeEO.getValue());
				}
			}
		}

		/**
		 * Gets includeCodeSet
		 *
		 * @return value of includeCodeSet
		 */
		public Set<String> getIncludeCodeSet() {
			return includeCodeSet;
		}

		/**
		 * Gets excludeCodeSet
		 *
		 * @return value of excludeCodeSet
		 */
		public Set<String> getExcludeCodeSet() {
			return excludeCodeSet;
		}
	}

}
