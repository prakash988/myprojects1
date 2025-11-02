package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbCarModelExportProvider}
 * </p>
 * <p>
 * Description: Ifdb car model export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2020 18:03
 */
@Service
public class BCcExternalIfdbCarModelExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbCarModel, BCcExternalCarModelEO>
		implements BCiExternalIfdbCarModelExportProvider {

	private static final int DEFAULT_ATTRIBUTE_VALUES_PER_LINE = 5;
	private static final int CAR_MODEL_NAME_LENGTH = 100;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		List<BCcDataId> externalCarModelIdList = carModelDAO.getExternalCarModelIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				BCnExternalCarModelType.CAR_MODEL,
				aIsExportRequired,
				aLastExportLogId);

		return externalCarModelIdList;
	}

	@Override
	protected BCcExternalCarModelEO loadExportedData(BCcDataId aDataId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcExternalCarModelEO externalCarModelEO = carModelDAO.getExternalCarModel(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalCarModelEO;
	}

	@Override
	protected BCiIfdbCarModel convertRecord(
			BCcExternalCarModelEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcCarModelEO carModelEO = aDataEO.getCarModel();
		int sortOrder = resolveCarModelSortOrder(aExportContextHolder, carModelEO);

		Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> attributeMap = carModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

		String carLineCode = resolveCarLineCode(attributeMap);
		String carUtilizationCode = resolveCarUtilizationCode(attributeMap);

		BCcIfdbCarModel ifdbCarModel = new BCcIfdbCarModel();
		ifdbCarModel.setCarModelCode(resolveCarModelCode(carModelEO));
		ifdbCarModel.setCarModelName(StringUtils.substring(carModelEO.getCarModelName(), 0, CAR_MODEL_NAME_LENGTH));
		ifdbCarModel.setMarketCode(resolveMarketCode(aExportContextHolder, carModelEO.getMarketId()));
		ifdbCarModel.setAvailable(resolveIsCarModelAvailable(carModelEO));
		ifdbCarModel.setSortOrder(sortOrder);

		ifdbCarModel.setUtilizationCode(carUtilizationCode);
		ifdbCarModel.setCarLineCode(carLineCode);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.BODY),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setBodyAssignment,
				ifdbCarModel::setBody1,
				ifdbCarModel::setBody2,
				ifdbCarModel::setBody3,
				ifdbCarModel::setBody4,
				ifdbCarModel::setBody5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.DESIGN),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setDesignAssignmentTypeCode,
				ifdbCarModel::setDesign1,
				ifdbCarModel::setDesign2,
				ifdbCarModel::setDesign3,
				ifdbCarModel::setDesign4,
				ifdbCarModel::setDesign5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.ENGINE),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setEngineAssignmentTypeCode,
				ifdbCarModel::setEngine1,
				ifdbCarModel::setEngine2,
				ifdbCarModel::setEngine3,
				ifdbCarModel::setEngine4,
				ifdbCarModel::setEngine5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.GEAR_BOX),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setGearBoxAssignmentTypeCode,
				ifdbCarModel::setGearBox1,
				ifdbCarModel::setGearBox2,
				ifdbCarModel::setGearBox3,
				ifdbCarModel::setGearBox4,
				ifdbCarModel::setGearBox5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.COUNTRY),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setCountryAssignmentTypeCode,
				ifdbCarModel::setCountry1,
				ifdbCarModel::setCountry2,
				ifdbCarModel::setCountry3,
				ifdbCarModel::setCountry4,
				ifdbCarModel::setCountry5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				ifdbCarModel::setCustomerSegmentAssignmentTypeCode,
				ifdbCarModel::setCustomerSegment1,
				ifdbCarModel::setCustomerSegment2,
				ifdbCarModel::setCustomerSegment3,
				ifdbCarModel::setCustomerSegment4,
				ifdbCarModel::setCustomerSegment5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.MODEL_YEAR),
				10,
				ifdbCarModel::setModelYearAssignmentTypeCode,
				ifdbCarModel::setModelYear2,
				ifdbCarModel::setModelYear3,
				ifdbCarModel::setModelYear4,
				ifdbCarModel::setModelYear4,
				ifdbCarModel::setModelYear5);
		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.FUEL),
				1,
				ifdbCarModel::setFuelAssignmentTypeCode,
				ifdbCarModel::setFuel1,
				ifdbCarModel::setFuel2,
				ifdbCarModel::setFuel3,
				ifdbCarModel::setFuel4,
				ifdbCarModel::setFuel5);

		return ifdbCarModel;
	}

	private String trimToLength(String aOriginalValue, int aLimit) {

		if (aOriginalValue == null) {
			return null;
		}

		if (aOriginalValue.length() <= aLimit) {
			return aOriginalValue;
		}

		return aOriginalValue.substring(0, aLimit);
	}

	private void setConcatenatedValues(
			List<BCcCarModelAttributeEO> aCarModelAttributeList,
			int aAttributeValuesPerLine,
			Consumer<String> aAssigmentTypeSetter,
			BCiConcatenatedValueSetter... aValueSetters) {

		String assigmentCode;
		Map<Integer, List<String>> partitions;

		if (aCarModelAttributeList != null) {
			boolean isIncluded = aCarModelAttributeList.stream().anyMatch(BCcCarModelAttributeEO::isIncluded);
			assigmentCode = isIncluded ? "1" : "0";
			AtomicInteger counter = new AtomicInteger(0);

			partitions = aCarModelAttributeList.stream()
					.map(BCcCarModelAttributeEO::getValue)
					.collect(Collectors.groupingBy(e -> counter.getAndIncrement() / aAttributeValuesPerLine));
		}
		else {
			assigmentCode = StringUtils.EMPTY;
			partitions = Collections.emptyMap();
		}
		aAssigmentTypeSetter.accept(assigmentCode);

		for (int i = 0; i < aValueSetters.length; i++) {
			List<String> valueList = partitions.get(i);
			String concatenatedValue = valueList == null ? StringUtils.EMPTY : StringUtils.join(valueList, ";");
			aValueSetters[i].setValue(concatenatedValue);
		}
	}

	private String resolveCarLineCode(Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> aAttributeMap) {

		List<BCcCarModelAttributeEO> carLineList = aAttributeMap.get(BCnCarModelAttributeType.CAR_LINE);
		if (carLineList != null && !carLineList.isEmpty()) {
			return carLineList.get(0).getValue();
		}
		else {
			return StringUtils.EMPTY;
		}
	}

	private String resolveCarUtilizationCode(Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> aAttributeMap) {

		List<BCcCarModelAttributeEO> utilizationList = aAttributeMap.get(BCnCarModelAttributeType.UTILIZATION);
		String carUtilizationCode = null;
		if (utilizationList != null && !utilizationList.isEmpty()) {
			BCcCarModelAttributeEO carModelAttributeEO = utilizationList.get(0);
			carUtilizationCode = carModelAttributeEO.getValue();
		}

		if (StringUtils.isEmpty(carUtilizationCode)) {
			return "1";
		}
		else if (StringUtils.equalsIgnoreCase(carUtilizationCode, "VP")) {
			return "1";
		}
		else if (StringUtils.equalsIgnoreCase(carUtilizationCode, "VU")) {
			return "2";
		}
		else {
			getLogger().warn("Unknown car utilization code [" + carUtilizationCode + "] - Default value is used !");
			return "1";
		}

	}

	@Override
	protected void processExportedEntity(
			BCcExternalCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		aDataEO.setExportRequired(false);

		BCcExternalCarModelLogEO externalCarModelLogEO = new BCcExternalCarModelLogEO();
		externalCarModelLogEO.setExternalCarModel(aDataEO);

		externalCarModelLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalCarModelLogEO = carModelDAO.insertExternalCarModelLog(externalCarModelLogEO);
		aDataEO.setLastExternalExportLog(externalCarModelLogEO);
	}

	@Override
	protected void rollbackExport(
			BCcExternalCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getCarModelDAO().deleteExternalCarModelLog(e));
	}

	@Override
	protected Class<BCiIfdbCarModel> getExportDataClass() {
		return BCiIfdbCarModel.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.CAR_MODEL;
	}

	private interface BCiConcatenatedValueSetter {
		/**
		 * @param aValue value
		 */
		void setValue(String aValue);
	}

}
