package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Map;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonNotificationBasedExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbCommonExportProvider}
 * </p>
 * <p>
 * Description: External ifdb export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:55
 */
public abstract class BCcExternalIfdbCommonExportProvider<T, S extends BCcCommonPersistentEO>
		extends BCcExternalCommonNotificationBasedExportProvider<T, S, BCiExternalIfdbExportContextHolder, BCiExternalIfdbExportMetadata>
		implements BCiExternalIfdbCommonExportProvider {

	@Override
	protected BCiExternalIfdbExportMetadata resolveExportMetadata(
			BCiSessionUser aSessionUser,
			BCiExternalIfdbExportContextHolder aContextHolder,
			int aRecordCount) {

		BCnIfdbDataType dataType = getDataType();

		String exportName = resolveExportName(aSessionUser, aContextHolder, dataType.getExportNameCode());
		BCcDataId externalSystemLogItemId = getTransactionalConcurrencyMediator().execute(() -> {
			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			BCcExternalSystemLogItemEO externalSystemLogItemEO = externalSystemDAO.findExternalSystemLogItem(
					aContextHolder.getExternalSystemLogId(),
					aContextHolder.getPrimaryMarketMandantId(),
					dataType.getItemCode());
			return externalSystemLogItemEO != null ? externalSystemLogItemEO.getExternalSystemLogItemId() : null;

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Export provider");

		if (externalSystemLogItemId == null) {
			throw new IllegalStateException("The export log item can not be found!");
		}

		return new BCcExternalIfdbExportMetadata(aRecordCount, dataType, externalSystemLogItemId, exportName);
	}

	protected BCiCsvSerializer<T> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<T> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				getExportDataClass());
		BCiCsvSerializer<T> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvSimpleWriter.class,
				Charset.forName(BCcExternalIfdbConfiguration.getEncoding()));

		serializer.setGenerateHeader(true);
		serializer.setDelimiter(';');
		serializer.setLineBreak(StringUtils.CR + StringUtils.LF);
		serializer.setSkipLastDelimiter(true);
		serializer.setValueWrapper(aValue -> "\"" + aValue + "\"");

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(BCcExternalIfdbConfiguration.getLocale());
		decimalFormatSymbols.setDecimalSeparator(BCcExternalIfdbConfiguration.getDecimalSeparator());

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

	@Override
	protected final String resolveProtocolTypeCode(BCcProtocolEO aProtocolEO) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolEO.getProtocolDealerAccessType();

		/* PSAFSI-1905 */
		if (BCnProtocolLevel.NATIONAL.equals(protocolTypeEO.getProtocolLevel())
				&& BCnProtocolSalesType.INDIRECT.equals(protocolTypeEO.getProtocolSalesType())
				&& (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolDealerAccessType)
				|| BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType))) {

			boolean nationalProtocolExportedAsLocal = getSystemConfigurationHelper().isNationalProtocolExportedAsLocal(aProtocolEO.getMarketMandantId());
			if (nationalProtocolExportedAsLocal) {
				return "Local";
			}
		}

		return super.resolveProtocolTypeCode(aProtocolEO);
	}

	protected final String resolveCustomerCode(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		if (aCustomerEO == null) {
			return null;
		}

		return aCustomerEO.getCustomerCode();
	}

	protected final String resolveCarModelCode(BCcCarModelEO aCarModelEO) {

		if (aCarModelEO == null) {
			return null;
		}

		String carModelCode = aCarModelEO.getExternalCarModelCollection().stream()
				/* All external system dependent migrated data is stored under the IFDB external system */
				.filter(e -> BCsObjectUtils.objectsEqual(BCnExternalSystemType.IFDB.getItemCode(), e.getExternalSystem().getItemCode()))
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aCarModelEO.getMarketMandant()))
				.map(BCcExternalCarModelEO::getExternalDataIdent)
				.filter(Objects::nonNull)
				.findFirst()
				.orElse(null);

		if (StringUtils.isNotEmpty(carModelCode)) {
			return carModelCode;
		}

		return aCarModelEO.getCarModelCode();
	}

	protected boolean resolveIsCarModelAvailable(BCcCarModelEO aCarModelEO) {
		if (aCarModelEO.isSpecificCarModel()) {
			return BCnCarModelAttributeState.OPEN.equals(aCarModelEO.getState())
					|| BCnCarModelAttributeState.DEPRECATED.equals(aCarModelEO.getState());
		}
		else {
			return aCarModelEO.isActive();
		}
	}

	protected int resolveCarModelSortOrder(BCiExternalIfdbExportContextHolder aExportContextHolder, BCcCarModelEO aCarModelEO) {

		Map<BCcDataId, Integer> availableForDealersCarModelMap = aExportContextHolder.getAvailableForDealersCarModelMap(aCarModelEO.getMarketMandantId());
		Integer sortOrder = availableForDealersCarModelMap.get(aCarModelEO.getCarModelId());
		if (sortOrder == null) {
			return 10000;
		}
		return sortOrder * 10;
	}

	@Override
	protected String resolveExportContextCode() {
		return getDataType().getItemCode();
	}

	protected abstract BCnIfdbDataType getDataType();

	@Override
	protected int getBufferSize() {
		return 10;
	}

	private static final class BCcExternalIfdbExportMetadata extends BCcExternalCommonExportMetadata
			implements BCiExternalIfdbExportMetadata {

		private final BCnIfdbDataType dataType;
		private final BCcDataId externalSystemLogItemId;
		private final String exportName;

		private BCcExternalIfdbExportMetadata(
				Integer aRecordCount,
				BCnIfdbDataType aDataType,
				BCcDataId aExternalSystemLogItemId,
				String aExportName) {

			super(aRecordCount);

			dataType = aDataType;
			externalSystemLogItemId = aExternalSystemLogItemId;
			exportName = aExportName;
		}

		/**
		 * @return the dataType
		 */
		@Override
		public BCnIfdbDataType getDataType() {
			return dataType;
		}

		/**
		 * @return the externalSystemLogItemId
		 */
		@Override
		public BCcDataId getExternalSystemLogItemId() {
			return externalSystemLogItemId;
		}

		/**
		 * @return the exportName
		 */
		@Override
		public String getExportName() {
			return exportName;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcExternalIfdbExportMetadata that = (BCcExternalIfdbExportMetadata) aO;
			return dataType == that.dataType && Objects.equals(externalSystemLogItemId, that.externalSystemLogItemId)
					&& Objects.equals(exportName, that.exportName);
		}

		@Override
		public int hashCode() {
			return Objects.hash(dataType, externalSystemLogItemId, exportName);
		}
	}

}
