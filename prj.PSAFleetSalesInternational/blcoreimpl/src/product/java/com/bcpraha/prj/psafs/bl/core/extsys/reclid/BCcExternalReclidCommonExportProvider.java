package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.nio.charset.Charset;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonNotificationBasedExportProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidCommonExportProvider}
 * </p>
 * <p>
 * Description: External reclid export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.10.2020 15:54
 */
public abstract class BCcExternalReclidCommonExportProvider<T, S extends BCcCommonPersistentEO>
		extends BCcExternalCommonNotificationBasedExportProvider<T, S, BCiExternalReclidExportContextHolder, BCiExternalReclidExportMetadata>
		implements BCiExternalReclidCommonExportProvider {

	private static final int BUFFER_THRESHOLD = 10;

	protected BCiCsvSerializer<T> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<T> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				getExportDataClass());
		BCiCsvSerializer<T> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvSimpleWriter.class,
				Charset.forName(BCcExternalReclidConfiguration.getEncoding()));

		serializer.setGenerateHeader(true);
		serializer.setDelimiter(';');
		serializer.setLineBreak(StringUtils.CR + StringUtils.LF);
		serializer.setSkipLastDelimiter(true);
		serializer.setValueWrapper(aValue -> "\"" + aValue + "\"");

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
			return aValue.replace("\n", " ").replace("\"", "\"\"");
		});

		return serializer;
	}

	protected final String resolveCustomerCode(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		if (aCustomerEO == null) {
			return null;
		}

		String customerCode = aCustomerEO.getExternalCustomerCollection().stream()
				/* All external system dependent migrated data is stored under the IFDB external system */
				.filter(e -> BCsObjectUtils.objectsEqual(BCnExternalSystemType.IFDB.getItemCode(), e.getExternalSystem().getItemCode()))
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aMarketMandantEO))
				.map(BCcExternalCustomerEO::getExternalDataIdent)
				.filter(Objects::nonNull)
				.findFirst()
				.orElse(null);

		if (StringUtils.isEmpty(customerCode)) {
			customerCode = aCustomerEO.getCustomerCode();
		}

		String mandantSubsidiaryCode = aExportContextHolder.resolveMandantSubsidiaryCode(
				aMarketMandantEO.getMandant().getMandant(),
				resolveExportContextCode());
		String marketCode = resolveMarketCode(aExportContextHolder, aMarketMandantEO.getMarketId());

		customerCode = customerCode + "_" + mandantSubsidiaryCode + marketCode;
		return customerCode;
	}

	protected final String resolveBuyBackCode(BCcProtocolTypeEO aProtocolTypeEO) {
		if (aProtocolTypeEO == null) {
			return null;
		}

		BCnProtocolBuybackType protocolBuybackType = aProtocolTypeEO.getProtocolBuybackType();
		if (BCnProtocolBuybackType.NO_BUYBACK.equals(protocolBuybackType)) {
			return "0";
		}
		if (BCnProtocolBuybackType.SHORT_TERM_LEASER.equals(protocolBuybackType)) {
			return "1";
		}
		if (BCnProtocolBuybackType.LONG_TERM_LEASER.equals(protocolBuybackType)) {
			return "2";
		}

		return null;
	}

	@Override
	protected BCiExternalReclidExportMetadata resolveExportMetadata(
			BCiSessionUser aSessionUser,
			BCiExternalReclidExportContextHolder aContextHolder,
			int aRecordCount) {

		BCcExternalReclidExportMetadata externalReclidExportMetadata = new BCcExternalReclidExportMetadata(
				aRecordCount,
				resolveExportName(aSessionUser, aContextHolder),
				resolveIsExportedDataRelevant(aRecordCount));

		return externalReclidExportMetadata;
	}

	private String resolveExportName(BCiSessionUser aSessionUser, BCiExternalReclidExportContextHolder aExportContextHolder) {
		return resolveExportName(aSessionUser, aExportContextHolder, resolveExportNameCode());
	}

	protected boolean resolveIsExportedDataRelevant(int aRecordCount) {
		return aRecordCount > 0;
	}

	protected abstract String resolveExportNameCode();

	@Override
	protected int getBufferSize() {
		return BUFFER_THRESHOLD;
	}

	private static final class BCcExternalReclidExportMetadata extends BCcExternalCommonExportMetadata
			implements BCiExternalReclidExportMetadata {

		private final String exportName;
		private final boolean relevantDataExported;

		public BCcExternalReclidExportMetadata(Integer aRecordCount, String aExportName, boolean aRelevantDataExported) {

			super(aRecordCount);

			exportName = aExportName;
			relevantDataExported = aRelevantDataExported;
		}

		@Override
		public String getExportName() {
			return exportName;
		}

		@Override
		public boolean isRelevantDataExported() {
			return relevantDataExported;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcExternalReclidExportMetadata that = (BCcExternalReclidExportMetadata) aO;
			return Objects.equals(exportName, that.exportName);
		}

		@Override
		public int hashCode() {
			return Objects.hash(exportName);
		}
	}

}
