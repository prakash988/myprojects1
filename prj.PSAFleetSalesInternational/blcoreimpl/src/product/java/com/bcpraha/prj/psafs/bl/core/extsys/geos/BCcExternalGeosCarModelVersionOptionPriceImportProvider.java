package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelVersionOptionPrice;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelVersionOptionPrice;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelVersionOptionPriceImportProvider}
 * </p>
 * <p>
 * Description: external geos car model version option price import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 10:01 AM
 */
@Service
public class BCcExternalGeosCarModelVersionOptionPriceImportProvider
		extends BCcExternalGeosCommonImportProvider<BCiGeosCarModelVersionOptionPrice, BCcExternalCarModelVersionOptionEO>
		implements BCiExternalGeosCarModelVersionOptionPriceImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelVersionOptionPrice> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
				aImportResult.getExternalSystemLogId(),
				LockMode.NONE);

		BCcGeosDataCache<BCcExternalCarModelVersionEO> carModelVersionCache = new BCcGeosDataCache<>();
		BCcGeosDataCache<BCcExternalCarModelOptionEO> carModelOptionCache = new BCcGeosDataCache<>();
		Map<Triple<BCcDataId, String, String>, BCcExternalCarModelVersionOptionEO> carModelVersionOptionMap = new HashMap<>();
		for (BCiGeosCarModelVersionOptionPrice carModelVersionOptionPrice : aDataList) {
			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(
					aExternalSystemConfigurationResolver,
					carModelVersionOptionPrice,
					aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			boolean isValid = validateRecord(carModelVersionOptionPrice, aImportDate);
			if (!isValid) {
				continue;
			}

			BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = resolveExternalCarModelVersionOption(
					dataIdentifier.getMarketMandantId(),
					carModelVersionOptionPrice.getLcdvCode(),
					carModelVersionOptionPrice.getCarModelOptionCode(),
					aImportResult,
					aImportDate,
					carModelVersionCache,
					carModelOptionCache,
					carModelVersionOptionMap);

			if (externalCarModelVersionOptionEO == null) {
				aImportResult.incrementFailedRecordCount(dataIdentifier.getResultContext());
			}
			else {
				boolean isChanged = fillRecord(externalCarModelVersionOptionEO, carModelVersionOptionPrice, externalSystemLogEO);
				if (isChanged) {
					validateUpdate(
							externalCarModelVersionOptionEO,
							dataIdentifier.getIdentifierCode(),
							dataIdentifier.getResultContext(),
							aImportResult);
				}
			}
		}

	}

	private boolean validateRecord(BCiGeosCarModelVersionOptionPrice aCarModelVersionOptionPrice, Date aImportDate) {
		if (aCarModelVersionOptionPrice.getCarModelOptionType() == null) {
			return false;
		}

		Date validUntil = resolveValidUntil(aCarModelVersionOptionPrice.getValidUntil());
		if (aImportDate.after(validUntil)) {
			return false;
		}

		return true;
	}

	private boolean fillRecord(
			BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO,
			BCiGeosCarModelVersionOptionPrice aCarModelVersionOptionPrice,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		BigDecimal minimalPrice = BCsCommonUtils.resolveMinValue(
				aExternalCarModelVersionOptionEO.getMinimalPrice(),
				aCarModelVersionOptionPrice.getPrice3());
		BigDecimal maximalPrice = BCsCommonUtils.resolveMaxValue(
				aExternalCarModelVersionOptionEO.getMaximalPrice(),
				aCarModelVersionOptionPrice.getPrice3());

		Date validSince = BCsCommonUtils.resolveMinValue(
				aExternalCarModelVersionOptionEO.getValidSince(),
				resolveValidSince(aCarModelVersionOptionPrice.getValidSince()));
		Date validUntil = BCsCommonUtils.resolveMaxValue(
				aExternalCarModelVersionOptionEO.getValidUntil(),
				resolveValidUntil(aCarModelVersionOptionPrice.getValidUntil()));

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aExternalCarModelVersionOptionEO.getExternalCarModelOption();

		boolean changed = updateValue(
				resolveCarModelOptionType(aCarModelVersionOptionPrice.getCarModelOptionType(), externalCarModelOptionEO.getCarModelOptionCode()),
				externalCarModelOptionEO.getCarModelOptionType(),
				externalCarModelOptionEO::setCarModelOptionType,
				false);
		changed = updateValue(
				minimalPrice,
				aExternalCarModelVersionOptionEO.getMinimalPrice(),
				aExternalCarModelVersionOptionEO::setMinimalPrice,
				changed);
		changed = updateValue(
				maximalPrice,
				aExternalCarModelVersionOptionEO.getMaximalPrice(),
				aExternalCarModelVersionOptionEO::setMaximalPrice,
				changed);
		changed = updateValue(
				BCsCommonUtils.normalizeValidSince(validSince),
				aExternalCarModelVersionOptionEO.getValidSince(),
				aExternalCarModelVersionOptionEO::setValidSince,
				changed);
		changed = updateValue(
				BCsCommonUtils.normalizeValidUntil(validUntil),
				aExternalCarModelVersionOptionEO.getValidUntil(),
				aExternalCarModelVersionOptionEO::setValidUntil,
				changed);

		if (changed) {
			aExternalCarModelVersionOptionEO.getExternalCarModelVersion().setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return changed;
	}

	private Date resolveValidSince(Date aValidSince) {
		if (aValidSince != null) {
			return aValidSince;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		calendar.set(Calendar.DATE, 1);
		calendar.set(Calendar.MONTH, Calendar.JANUARY);
		calendar.set(Calendar.YEAR, 1900);

		BCsDateTimeUtils.resolveStartOfMonth(calendar);
		return calendar.getTime();
	}

	private Date resolveValidUntil(Date aValidUntil) {
		if (aValidUntil != null) {
			return aValidUntil;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		calendar.set(Calendar.DATE, 1);
		calendar.set(Calendar.MONTH, Calendar.DECEMBER);
		calendar.set(Calendar.YEAR, 2099);

		BCsDateTimeUtils.resolveEndOfMonth(calendar);
		return calendar.getTime();
	}

	private BCcExternalCarModelVersionOptionEO resolveExternalCarModelVersionOption(
			BCcDataId aMarketMandantId,
			String aLcdvCode,
			String aCarModelOptionCode,
			BCiExternalGeosImportResult aImportResult,
			Date aImportDate,
			BCcGeosDataCache<BCcExternalCarModelVersionEO> aCarModelVersionCache,
			BCcGeosDataCache<BCcExternalCarModelOptionEO> aCarModelOptionCache,
			Map<Triple<BCcDataId, String, String>, BCcExternalCarModelVersionOptionEO> aCarModelVersionOptionCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		if (aCarModelOptionCode == null || aLcdvCode == null) {
			return null;
		}

		BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = aCarModelVersionOptionCache.computeIfAbsent(ImmutableTriple.of(
				aMarketMandantId,
				aLcdvCode,
				aCarModelOptionCode), (aKey) -> {

			BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveExternalCarModelVersion(
					aMarketMandantId,
					aLcdvCode,
					aImportResult,
					aImportDate,
					aCarModelVersionCache);
			if (externalCarModelVersionEO == null) {
				return null;
			}
			BCcExternalCarModelOptionEO externalCarModelOptionEO = resolveExternalCarModelOption(
					aMarketMandantId,
					aCarModelOptionCode,
					aImportDate,
					aCarModelOptionCache);
			if (externalCarModelOptionEO == null) {
				return null;
			}

					BCcExternalCarModelVersionOptionEO locExternalCarModelVersionOptionEO = carModelDAO.findExternalCarModelVersionOption(
							externalCarModelVersionEO.getExternalCarModelVersionId(),
							externalCarModelOptionEO.getExternalCarModelOptionId());
					if (locExternalCarModelVersionOptionEO == null) {
						locExternalCarModelVersionOptionEO = new BCcExternalCarModelVersionOptionEO();
						locExternalCarModelVersionOptionEO.setExternalCarModelVersion(externalCarModelVersionEO);
						locExternalCarModelVersionOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
						locExternalCarModelVersionOptionEO.setValidSince(null);
						locExternalCarModelVersionOptionEO.setValidUntil(null);
						locExternalCarModelVersionOptionEO.setMinimalPrice(null);
						locExternalCarModelVersionOptionEO.setMaximalPrice(null);
						locExternalCarModelVersionOptionEO.setState(BCnCarModelAttributeState.NEVER_OPENED);
						locExternalCarModelVersionOptionEO.setSignificant(false);
						locExternalCarModelVersionOptionEO.setSortOrder(-1);
						locExternalCarModelVersionOptionEO.setImportDate(aImportDate);
						locExternalCarModelVersionOptionEO.setIncomplete(true);

						locExternalCarModelVersionOptionEO = carModelDAO.insertExternalCarModelVersionOption(locExternalCarModelVersionOptionEO);
					}
					return locExternalCarModelVersionOptionEO;
				}
		);

		return externalCarModelVersionOptionEO;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId, Date aMinimalImportDate, BCnCarModelAttributeState aOutdatedAttributeState) {

	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return false;
	}

	@Override
	protected Class<? extends BCiGeosCarModelVersionOptionPrice> getExportDataClass() {
		return BCcGeosCarModelVersionOptionPrice.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_VERSION_OPTION_PRICE;
	}
}
