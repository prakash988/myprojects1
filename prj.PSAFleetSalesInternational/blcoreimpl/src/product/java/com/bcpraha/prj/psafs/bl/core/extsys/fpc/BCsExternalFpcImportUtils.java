package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCsExternalC1stExportUtils;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;

/**
 * <p>
 * Title: {@link BCsExternalFpcImportUtils}
 * </p>
 * <p>
 * Description: External FPC import utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 11:43
 */
public final class BCsExternalFpcImportUtils {

	/**
	 * Constructs {@link BCsExternalC1stExportUtils}
	 */
	private BCsExternalFpcImportUtils() {
	}

	/**
	 * Configures FPC csv parser
	 *
	 * @param aCsvParser csv parser
	 */
	public static void configureCsvParser(BCiCsvParser<?, ?> aCsvParser) {

		aCsvParser.setDelimiter('|');
		aCsvParser.registerConverter(BCnExternalFpcDataType.class, (aValue, aMetadata) -> {
			BCnExternalFpcDataType dataType = BCnExternalFpcDataType.findDataType(aValue);
			if (dataType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalFpcDataType.class.getSimpleName() + "!", null);
			}
			return dataType;
		});

		aCsvParser.registerConverter(Boolean.class, (aValue, aMetadata) -> {

			if (aValue.equalsIgnoreCase("true") || aValue.equalsIgnoreCase("1") || aValue.equalsIgnoreCase("S")) {
				return true;
			}
			else if (aValue.equalsIgnoreCase("false") || aValue.equalsIgnoreCase("0") || aValue.equalsIgnoreCase("N")) {
				return false;
			}
			else {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a Boolean!", null);
			}
		});

//		aCsvParser.registerConverter(BCnCarModelAttributeType.class, (aValue, aMetadata) -> {
//			if ("RB54".equals(aValue)) {
//				return BCnCarModelAttributeType.BODY;
//			}
//			if ("RB61".equals(aValue)) {
//				return BCnCarModelAttributeType.GEAR_BOX;
//			}
//			if ("AN01".equals(aValue)) {
//				return BCnCarModelAttributeType.ENGINE;
//			}
//			if ("RB52".equals(aValue)) {
//				return BCnCarModelAttributeType.FUEL;
//			}
//			/* HPTASK simon.kohout 10.01.2023 15:12 RB71 battery size? */
//			return null;
//		});

	}

	/**
	 * Resolves car model attribute type
	 *
	 * @param aTechnicalDataTypeCode technical data type code
	 * @return attribute type
	 */
	public static BCnCarModelAttributeType resolveCarModelAttributeType(String aTechnicalDataTypeCode) {
		if (BCsCommonDaoConsts.FPC_CAR_BODY_ATTRIBUTE_CODE.equals(aTechnicalDataTypeCode)) {
			return BCnCarModelAttributeType.BODY;
		}
		if (BCsCommonDaoConsts.FPC_CAR_GEAR_BOX_ATTRIBUTE_CODE.equals(aTechnicalDataTypeCode)) {
			return BCnCarModelAttributeType.GEAR_BOX;
		}
		if (BCsCommonDaoConsts.FPC_CAR_ENGINE_ATTRIBUTE_CODE.equals(aTechnicalDataTypeCode)) {
			return BCnCarModelAttributeType.ENGINE;
		}
		if (BCsCommonDaoConsts.FPC_CAR_FUEL_ATTRIBUTE_CODE.equals(aTechnicalDataTypeCode)) {
			return BCnCarModelAttributeType.FUEL;
		}
		/* HPTASK simon.kohout 10.01.2023 15:12 RB71 battery size? */
		return null;
	}

	/**
	 * Resolves car model attribute state
	 *
	 * @param aStartDateOrder start date
	 * @param aEndDateOrder end date
	 * @param aStartDateSales start date sales
	 * @param aEndDateSales end date sales
	 * @return attribute state
	 */
	public static BCnCarModelAttributeState resolveCarModelAttributeState(
			Date aStartDateOrder,
			Date aEndDateOrder,
			Date aStartDateSales, Date aEndDateSales) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aStartDateOrder == null || aStartDateOrder.before(currentDate)) {
			return BCnCarModelAttributeState.NEVER_OPENED;
		}
		if (aEndDateSales != null && aEndDateSales.after(currentDate)) {
			return BCnCarModelAttributeState.CLOSED;
		}
		if (aEndDateOrder != null && aEndDateOrder.after(currentDate)) {
			return BCnCarModelAttributeState.DEPRECATED;
		}

		return BCnCarModelAttributeState.OPEN;
	}

	/**
	 * Helper method to process detached input data
	 *
	 * @param aInputDataLoader data loader function
	 * @param aFunction process function
	 * @param aBufferSize buffer size
	 * @param aTransactionalConcurrencyMediator mediator
	 * @param aCommandType command type
	 * @param <T> input data type
	 */
	public static <T> void processData(
			Supplier<Collection<T>> aInputDataLoader,
			Consumer<List<T>> aFunction,
			int aBufferSize,
			BCiTransactionalConcurrencyMediator aTransactionalConcurrencyMediator,
			BCiTransactionalConcurrencyMediator.BCnCommandType aCommandType) {

		Collection<T> inputData = aTransactionalConcurrencyMediator.execute(aInputDataLoader, aCommandType, "Car line import");
		BCsConcurrencyUtils.executeInBatch(inputData, aFunction, aBufferSize, aTransactionalConcurrencyMediator, aCommandType);

	}

}
