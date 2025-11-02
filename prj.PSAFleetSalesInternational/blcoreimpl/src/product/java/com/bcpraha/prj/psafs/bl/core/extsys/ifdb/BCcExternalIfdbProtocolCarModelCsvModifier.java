package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datamng.parser.BCiDataReader;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCiCsvFixedLengthMappingStrategy;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcCsvModifier;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolCarModel;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolCarModelCsvModifier}
 * </p>
 * <p>
 * Description: External IFDB Protocol Car Model CSV Modifier
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 27.12.2021 14:00
 */
@Service
public class BCcExternalIfdbProtocolCarModelCsvModifier
		extends BCcCsvModifier<BCiIfdbProtocolCarModel, BCcIfdbProtocolCarModel> {

	private static final char DELIMITER = ';';

	@Autowired
	private BCiExternalIfdbProtocolCarModelExportProvider protocolCarModelExportProvider;

	@Override
	protected void modifyData(BCcIfdbProtocolCarModel aData) {
		aData.setDealerRestMargin(null);
		aData.setDealerRestMarginAmount(null);
	}

	@Override
	protected BCiCsvSerializer<BCiIfdbProtocolCarModel> createCsvSerializer() {
		BCiCsvSerializer<BCiIfdbProtocolCarModel> serializer = protocolCarModelExportProvider.resolveCsvSerializer();
		return serializer;
	}

	@Override
	protected BCiCsvParser<BCiIfdbProtocolCarModel, BCcIfdbProtocolCarModel> createCsvParser() {
		BCcSkipHeaderMappingStrategy strategy = new BCcSkipHeaderMappingStrategy(BCcIfdbProtocolCarModel.class);
		BCiCsvParser<BCiIfdbProtocolCarModel, BCcIfdbProtocolCarModel> parser = new BCcCsvParser<>(strategy);

		Charset charset = Charset.forName(BCcExternalIfdbConfiguration.getEncoding());
		parser.setCharset(charset);
		parser.setReaderClass(BCcCsvRegexReader.class);
		parser.setDelimiter(DELIMITER);

		parser.setBarberCommand(aString -> {
			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);
			return s;
		});

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(BCcExternalIfdbConfiguration.getLocale());
		decimalFormatSymbols.setDecimalSeparator(BCcExternalIfdbConfiguration.getDecimalSeparator());

		parser.registerConverter(Boolean.class, (aValue, aMetadata) -> {
			switch (aValue) {
			case StringUtils.EMPTY:    /* Hynek Noll 23.12.2021 11:24 Null values not parsed (missing in the default..)? */
				return null;
			case "1":
				return true;
			case "0":
				return false;
			default:
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a " + Boolean.class.getSimpleName()
						+ "!", null);
			}
		});
		parser.registerConverter(BigDecimal.class, (aValue, aMetadata) -> {
			if (aMetadata == null || aMetadata.length < 1 || StringUtils.isEmpty(aMetadata[0])) {
				return new BigDecimal(aValue);
			}
			DecimalFormat decimalFormat = new DecimalFormat(aMetadata[0], decimalFormatSymbols);
			decimalFormat.setParseBigDecimal(true);

			try {
				BigDecimal parsedValue = (BigDecimal) decimalFormat.parse(aValue);
				return parsedValue;
			}
			catch (ParseException aE) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a " + BigDecimal.class.getSimpleName()
						+ "!", aE);
			}
		});

		return parser;
	}

	@Override
	protected Class<BCiIfdbProtocolCarModel> getMetadataClass() {
		return BCiIfdbProtocolCarModel.class;
	}

	@Override
	protected Class<BCcIfdbProtocolCarModel> getDataClass() {
		return BCcIfdbProtocolCarModel.class;
	}

	private static final class BCcSkipHeaderMappingStrategy extends BCcCsvAnnotationTranslateMappingStrategy<BCcIfdbProtocolCarModel> implements
			BCiCsvFixedLengthMappingStrategy<BCcIfdbProtocolCarModel> {

		private BCcSkipHeaderMappingStrategy(Class<BCcIfdbProtocolCarModel> aClass) {
			super(aClass);
		}

		@Override
		public void captureHeader(BCiDataReader<?> aReader) throws IOException {
			if (isHeaderExpected()) {
				super.captureHeader(aReader);
			}
			else {
				aReader.readHeader();
			}
		}
	}

}
