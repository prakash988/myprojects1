package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.math.BigDecimal;

import org.apache.commons.lang3.math.NumberUtils;

import com.bcpraha.common.util.datamng.parser.csv.converter.BCcBigDecimalCsvTypeConverter;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCcPercentageCsvTypeConverter}
 * </p>
 * <p>
 * Description: Cronos percentage converter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2021 23:36
 */
public class BCcPercentageCsvTypeConverter extends BCcBigDecimalCsvTypeConverter {

	public static final String PERCENTAGE_FORMAT_CODE = "percentage";

	@Override
	public BigDecimal convert(String aValue, String[] aMetadata) {

		if (aMetadata != null && (aMetadata.length == 1 && PERCENTAGE_FORMAT_CODE.equals(aMetadata[0]))) {
			BigDecimal value = NumberUtils.createBigDecimal(aValue);
			return BCsCommonUtils.convertPercentageToNumber(value);
		}

		return super.convert(aValue, aMetadata);
	}
}
