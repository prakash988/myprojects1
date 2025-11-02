package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsModelSetData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsModelSetData;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsModelSetExportProvider}
 * </p>
 * <p>
 * Description: model set export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 18.05.2018 14:13
 */
@Service
public class BCcExternalProfleetsModelSetExportProvider extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsModelSetData>
		implements BCiExternalProfleetsModelSetExportProvider {

	private static final int DEFAULT_ATTRIBUTE_VALUES_PER_LINE = 5;

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId)
			throws Exception {

		BCiCsvSerializer<BCiProfleetsModelSetData> serializer = createCsvSerializer();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aDataIdCollection);

		serializer.serialize(aOutputStream, carModelList, this::createModelSetData);
	}

	private BCiProfleetsModelSetData createModelSetData(BCcCarModelEO aCarModelEO) {

		Collection<BCcCarModelAttributeEO> carModelAttributeCollection = aCarModelEO.getCarModelAttributeCollection();

		BCcProfleetsModelSetData profleetsModelSetData = new BCcProfleetsModelSetData();
		profleetsModelSetData.setCountryCode(COUNTRY_CODE);
		profleetsModelSetData.setBrandCode(resolveBrandCode(aCarModelEO));
		profleetsModelSetData.setMovementCode(resolveMovementCode());
		profleetsModelSetData.setModelSetId(aCarModelEO.getCarModelId());
		profleetsModelSetData.setModelSetName(aCarModelEO.getCarModelName());

		Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> attributeMap = carModelAttributeCollection.stream()
				.collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

		List<BCcCarModelAttributeEO> utilizationList = attributeMap.get(BCnCarModelAttributeType.UTILIZATION);
		String carUtilizationCode = null;
		if (utilizationList != null && !utilizationList.isEmpty()) {
			BCcCarModelAttributeEO carModelAttributeEO = utilizationList.get(0);
			carUtilizationCode = carModelAttributeEO.getValue();
		}

		profleetsModelSetData.setManufacturingCode(resolveManufacturingCode(carUtilizationCode));

		List<BCcCarModelAttributeEO> carLineList = attributeMap.get(BCnCarModelAttributeType.CAR_LINE);
		if (carLineList != null && !carLineList.isEmpty()) {
			profleetsModelSetData.setFamily(carLineList.get(0).getValue());
		}
		else {
			profleetsModelSetData.setFamily(StringUtils.EMPTY);
		}

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.BODY),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setBodyType,
				profleetsModelSetData::setBodyType1,
				profleetsModelSetData::setBodyType2,
				profleetsModelSetData::setBodyType3,
				profleetsModelSetData::setBodyType4,
				profleetsModelSetData::setBodyType5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.DESIGN),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setTrimLevel,
				profleetsModelSetData::setTrimLevel1,
				profleetsModelSetData::setTrimLevel2,
				profleetsModelSetData::setTrimLevel3,
				profleetsModelSetData::setTrimLevel4,
				profleetsModelSetData::setTrimLevel5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.ENGINE),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setEngine,
				profleetsModelSetData::setEngine1,
				profleetsModelSetData::setEngine2,
				profleetsModelSetData::setEngine3,
				profleetsModelSetData::setEngine4,
				profleetsModelSetData::setEngine5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.GEAR_BOX),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setGearBox,
				profleetsModelSetData::setGearBox1,
				profleetsModelSetData::setGearBox2,
				profleetsModelSetData::setGearBox3,
				profleetsModelSetData::setGearBox4,
				profleetsModelSetData::setGearBox5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.COUNTRY),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setBaseConception,
				profleetsModelSetData::setBaseConception1,
				profleetsModelSetData::setBaseConception2,
				profleetsModelSetData::setBaseConception3,
				profleetsModelSetData::setBaseConception4,
				profleetsModelSetData::setBaseConception5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				null,
				profleetsModelSetData::setCustomer,
				profleetsModelSetData::setCustomer1,
				profleetsModelSetData::setCustomer2,
				profleetsModelSetData::setCustomer3,
				profleetsModelSetData::setCustomer4,
				profleetsModelSetData::setCustomer5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.MODEL_YEAR),
				DEFAULT_ATTRIBUTE_VALUES_PER_LINE,
				e -> e.replace("*", "?"),
				profleetsModelSetData::setModelYear,
				profleetsModelSetData::setModelYear1,
				profleetsModelSetData::setModelYear2,
				profleetsModelSetData::setModelYear3,
				profleetsModelSetData::setModelYear4,
				profleetsModelSetData::setModelYear5);

		setConcatenatedValues(
				attributeMap.get(BCnCarModelAttributeType.FUEL),
				1,
				null,
				profleetsModelSetData::setEnergy,
				profleetsModelSetData::setEnergy1,
				profleetsModelSetData::setEnergy2,
				profleetsModelSetData::setEnergy3,
				profleetsModelSetData::setEnergy4,
				profleetsModelSetData::setEnergy5);

		profleetsModelSetData.setFiller(StringUtils.EMPTY);

		return profleetsModelSetData;
	}

	private void setConcatenatedValues(
			List<BCcCarModelAttributeEO> aCarModelAttributeList,
			int aAttributeValuesPerLine,
			Function<String, String> aValueModifier,
			Consumer<Boolean> aIncludeFlagSetter,
			BCiConcatenatedValueSetter... aValueSetters) {

		Boolean isIncluded;
		Map<Integer, List<String>> partitionList;

		if (aCarModelAttributeList != null) {
			isIncluded = aCarModelAttributeList.stream().anyMatch(BCcCarModelAttributeEO::isIncluded);

			AtomicInteger counter = new AtomicInteger(0);

			partitionList = aCarModelAttributeList.stream()
					.map(BCcCarModelAttributeEO::getValue)
					.map(e -> aValueModifier == null ? e : aValueModifier.apply(e))
					.collect(Collectors.groupingBy(e -> counter.getAndIncrement() / aAttributeValuesPerLine));
		}
		else {
			isIncluded = null;
			partitionList = Collections.emptyMap();
		}

		aIncludeFlagSetter.accept(isIncluded);

		for (int i = 0; i < aValueSetters.length; i++) {
			List<String> valueList = partitionList.get(i);
			String concatenatedValue = valueList == null ? StringUtils.EMPTY : StringUtils.join(valueList, ";");
			aValueSetters[i].setValue(concatenatedValue);
		}
	}

	private String resolveManufacturingCode(String aCarUtilizationCode) {

		if (StringUtils.isEmpty(aCarUtilizationCode)) {
			return "1";
		}
		else if (StringUtils.equalsIgnoreCase(aCarUtilizationCode, "VP")) {
			return "1";
		}
		else if (StringUtils.equalsIgnoreCase(aCarUtilizationCode, "VU")) {
			return "2";
		}
		else {
			getLogger().error("Unknown car utilization code [" + aCarUtilizationCode + "] - Default value is used !");
			return "1";
		}

	}

	@Override
	protected Class<BCiProfleetsModelSetData> getExportDataClass() {
		return BCiProfleetsModelSetData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "MODL";
	}

	private interface BCiConcatenatedValueSetter {

		/**
		 * @param aValue value
		 */
		void setValue(String aValue);
	}
}
