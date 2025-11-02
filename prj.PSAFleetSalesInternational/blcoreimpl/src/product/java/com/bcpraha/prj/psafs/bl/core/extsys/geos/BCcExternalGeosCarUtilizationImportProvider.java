package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarUtilization;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarUtilization;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarUtilizationImportProvider}
 * </p>
 * <p>
 * Description: Geos car utilization import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 15:17
 */
@Service
public class BCcExternalGeosCarUtilizationImportProvider
		extends BCcExternalGeosCommonMandantDuplicationImportProvider<BCiGeosCarUtilization, BCcExternalCarUtilizationEO>
		implements BCiExternalGeosCarUtilizationImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarUtilization> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		for (BCiGeosCarUtilization carUtilization : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carUtilization, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarUtilizationEO externalCarUtilizationEO = carModelDAO.findExternalCarUtilization(
					marketMandantEO.getMarketMandantId(),
					carUtilization.getCarUtilizationCode());

			if (externalCarUtilizationEO == null) {
				externalCarUtilizationEO = new BCcExternalCarUtilizationEO();

				fillRecord(externalCarUtilizationEO, carUtilization, aImportDate);
				externalCarUtilizationEO.setMarketMandant(marketMandantEO);

				validateAndInsert(
						externalCarUtilizationEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarUtilization,
						dataIdentifier.getResultContext(),
						aImportResult);

			}
			else if (validateImportDate(
					externalCarUtilizationEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarUtilizationEO, carUtilization, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarUtilizationEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarUtilizationEO> externalCarUtilizationList = carModelDAO.getExternalCarUtilizationList(
				aMarketMandantId,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarUtilizationEO externalCarUtilizationEO : externalCarUtilizationList) {
			externalCarUtilizationEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarUtilizationEO aExternalCarUtilizationEO,
			BCiGeosCarUtilization aCarUtilization,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aCarUtilization.getCarUtilizationCode(),
				aExternalCarUtilizationEO.getCarUtilizationCode(),
				aExternalCarUtilizationEO::setCarUtilizationCode,
				false);
		isChanged = updateValue(
				aCarUtilization.getCarUtilizationName(),
				aExternalCarUtilizationEO.getCarUtilizationName(),
				aExternalCarUtilizationEO::setCarUtilizationName,
				isChanged);
		isChanged = updateValue(
				BCnCarModelAttributeState.OPEN,
				aExternalCarUtilizationEO.getState(),
				aExternalCarUtilizationEO::setState,
				isChanged);
		isChanged = updateValue(
				aCarUtilization.getSortOrder(),
				aExternalCarUtilizationEO.getSortOrder(),
				aExternalCarUtilizationEO::setSortOrder,
				isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarUtilizationEO, isChanged);

		return isChanged;
	}

	@Override
	protected Class<? extends BCiGeosCarUtilization> getExportDataClass() {
		return BCcGeosCarUtilization.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_UTILIZATION;
	}
}
