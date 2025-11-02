package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCnCustomerAccountType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsCommonExportProvider}
 * </p>
 * <p>
 * Description: External profleets common data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 10:48
 */
public abstract class BCcExternalProfleetsCommonExportProvider<T> implements BCiExternalProfleetsCommonExportProvider {

	protected static final String COUNTRY_CODE = "DE";

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets logger
	 *
	 * @return logger
	 */
	protected Logger getLogger() {
		return log;
	}

	protected String resolveBrandCode(BCiMandantDependentEO aMandantDependentEO) {

		String brandCode = resolveBrandCode(aMandantDependentEO.getMandant().getMandant());
		return brandCode;
	}

	protected String resolveBrandCode(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return "AP";
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			return "AC";
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return "AC";
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant [" + aMandant + "]");
		}
	}

	protected BCcDataId resolveUserId(BCcCommonPersistentEO aDataEO, Set<BCcDataId> aUserIdSet) {

		BCcDataId userId = aDataEO.getCreateUserId();
		if (!aUserIdSet.contains(userId)) {
			userId = null;
		}

		return userId;
	}

	protected BCiCsvSerializer<T> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<T> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				getExportDataClass());
		BCiCsvSerializer<T> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvFixedLengthWriter.class,
				Charset.forName(BCcExternalProfleetsConfiguration.getEncoding()));

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(BCcExternalProfleetsConfiguration.getLocale());
		decimalFormatSymbols.setDecimalSeparator(BCcExternalProfleetsConfiguration.getDecimalSeparator());

		serializer.registerSerializer(BCcDataId.class, (aValue, aMetadata) -> {
			BCcEntityDependentDataId entityDependentDataId = new BCcEntityDependentDataId(aValue);
			return entityDependentDataId.getDataIdValue().toString();
		});
		serializer.registerSerializer(Boolean.class, (aValue, aMetadata) -> {
					if (aValue == null) {
						return StringUtils.EMPTY;
					}
					else {
						return aValue ? "1" : "0";
					}
				}
		);
		serializer.registerSerializer(BigDecimal.class, (aValue, aMetadata) -> {
			if (aMetadata == null || aMetadata.length < 1 || StringUtils.isEmpty(aMetadata[0])) {
				return String.valueOf(aValue);
			}
			NumberFormat decimalFormat = new DecimalFormat(aMetadata[0], decimalFormatSymbols);

			String formattedValue = decimalFormat.format(aValue);
			return formattedValue;
		});
		serializer.registerSerializer(BCnCustomerAccountType.class, (aValue, aMetadata) -> aValue.getItemCode());

		return serializer;
	}

	@Override
	public void performExportRollback(BCcDataId aExternalSystemLogId) {
	}

	protected abstract Class<T> getExportDataClass();

	/**
	 * @return movement code
	 */
	protected abstract String resolveMovementCode();
}
