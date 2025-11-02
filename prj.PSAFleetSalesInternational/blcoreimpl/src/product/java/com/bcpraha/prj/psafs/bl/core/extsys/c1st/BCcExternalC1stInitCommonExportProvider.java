package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitCommonExportProvider}
 * </p>
 * <p>
 * Description: external C1st init common export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.10.2022 16:40
 */
public abstract class BCcExternalC1stInitCommonExportProvider<T, S extends BCcCommonPersistentEO> extends BCcExternalCommonExportProvider
		implements BCiExternalC1stInitCommonExportProvider<T, S> {

	private static final Map<BCnMandant, String> MANDANT_MAP = Map.of(
			BCnMandant.CITROEN,
			"AC",
			BCnMandant.PEUGEOT,
			"AP",
			BCnMandant.DS,
			"DS",
			BCnMandant.OPEL,
			"OP",
			BCnMandant.VAUXHALL,
			"VX");

	@Override
	public BCiCsvSerializer<T> initializeExport(OutputStream aOutputStream) {

		BCiCsvSerializer<T> csvSerializer = createCsvSerializer();
		try {
			csvSerializer.generateHeader(aOutputStream);
			csvSerializer.setGenerateHeader(false);
		}
		catch (Exception aException) {
			throw new RuntimeException(aException);
		}

		return csvSerializer;
	}

	@Override
	public void exportData(OutputStream aOutputStream, BCiCsvSerializer<T> aCsvSerializer, S aData) {
		try {
			aCsvSerializer.serialize(aOutputStream, convertRecords(aData));
		}
		catch (Exception aException) {
			throw new RuntimeException(aException);
		}
	}

	@Override
	public void exportData(OutputStream aOutputStream, BCiCsvSerializer<T> aCsvSerializer, Collection<S> aDataCollection) {
		try {
			aCsvSerializer.serialize(aOutputStream, aDataCollection, this::convertRecord);
		}
		catch (Exception aException) {
			throw new RuntimeException(aException);
		}
	}

	private BCiCsvSerializer<T> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<T> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				getExportDataClass());
		BCiCsvSerializer<T> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvSimpleWriter.class,
				StandardCharsets.UTF_8);

		serializer.setGenerateHeader(true);
		serializer.setDelimiter(";".charAt(0));
		serializer.setLineBreak(StringUtils.CR + StringUtils.LF);
		serializer.setSkipLastDelimiter(true);
		serializer.setValueWrapper(aValue -> "\"" + aValue + "\"");

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(Locale.GERMANY);
		decimalFormatSymbols.setDecimalSeparator('.');

		serializer.registerSerializer(Boolean.class, (aValue, aMetadata) -> {
					if (aValue == null) {
						return StringUtils.EMPTY;
					}
					else {
						return aValue ? "1" : "0";
					}
				}
		);
		serializer.registerSerializer(String.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return null;
			}
			return aValue.replace("\n", " ");
		});
		serializer.registerSerializer(BigDecimal.class, (aValue, aMetadata) -> {
			if (aMetadata == null || aMetadata.length < 1 || StringUtils.isEmpty(aMetadata[0])) {
				return String.valueOf(aValue);
			}
			NumberFormat decimalFormat = new DecimalFormat(aMetadata[0], decimalFormatSymbols);

			String formattedValue = decimalFormat.format(aValue);
			return formattedValue;
		});

		return serializer;
	}

	protected abstract Class<T> getExportDataClass();

	protected List<T> convertRecords(S aSource) {
		return List.of(convertRecord(aSource));
	}

	protected abstract T convertRecord(S aSource);
}
