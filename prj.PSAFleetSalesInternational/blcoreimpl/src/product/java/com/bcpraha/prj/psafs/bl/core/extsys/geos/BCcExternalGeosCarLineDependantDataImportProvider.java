package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiCarLineDependentGeosData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelData;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarLineDependantDataImportProvider}
 * </p>
 * <p>
 * Description: External Geos Car line dependant data import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.10.2018 12:11
 */
public abstract class BCcExternalGeosCarLineDependantDataImportProvider<T extends BCiCarLineDependentGeosData, S extends BCiExternalCarModelData>
		extends BCcExternalGeosCommonImportProvider<T, S> {

	@Override
	protected BCcDataIdentifier resolveDataIdentifier(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			T aCarLineDependentGeosData,
			BCiExternalGeosImportResult aGeosImportResult) {

		BCcDataIdentifier dataIdentifier = super.resolveDataIdentifier(
				aExternalSystemConfigurationResolver,
				aCarLineDependentGeosData,
				aGeosImportResult);

		if (dataIdentifier == null) {
			return null;
		}

		String carLineIdentifier = aCarLineDependentGeosData.getCarLineCode();

		if (StringUtils.isEmpty(carLineIdentifier)) {
			aGeosImportResult.appendWarning(null, "[SKIPPED] The data identifier is missing!");
			aGeosImportResult.incrementFailedRecordCount(null);
			return null;
		}

		dataIdentifier.appendIdentifierCode(carLineIdentifier);

		return dataIdentifier;
	}

	protected BCcExternalCarLineEO resolveExternalCarLine(
			BCcDataId aMarketMandantId,
			BCiCarLineDependentGeosData aCarLineDependentGeosData,
			Date aImportDate, Map<String, BCcExternalCarLineEO> aCarLineCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		String carLineIdentifier = aCarLineDependentGeosData.getCarLineCode();
		BCcExternalCarLineEO externalCarLineEO = aCarLineCache.computeIfAbsent(carLineIdentifier, (aKey) -> {
					BCcExternalCarLineEO locExternalCarLineEO = carModelDAO.findExternalCarLine(aMarketMandantId, aKey);
					if (locExternalCarLineEO == null) {
						BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

						locExternalCarLineEO = new BCcExternalCarLineEO();
						locExternalCarLineEO.setMarketMandant(marketMandantEO);
						locExternalCarLineEO.setCarLineCode(aKey);
						locExternalCarLineEO.setCarLineName(aKey);
						locExternalCarLineEO.setSortOrder(-1);
						locExternalCarLineEO.setState(BCnCarModelAttributeState.NEVER_OPENED);
						locExternalCarLineEO.setImportDate(aImportDate);
						locExternalCarLineEO.setIncomplete(true);

						locExternalCarLineEO = carModelDAO.insertExternalCarLine(locExternalCarLineEO);
					}

					return locExternalCarLineEO;
				}
		);

		return externalCarLineEO;
	}

}
