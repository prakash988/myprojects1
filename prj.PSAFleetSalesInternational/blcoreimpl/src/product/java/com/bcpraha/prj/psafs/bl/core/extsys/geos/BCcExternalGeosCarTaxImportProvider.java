package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarTax;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarTax;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarTaxImportProvider}
 * </p>
 * <p>
 * Description: Geos tax import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 15:10
 */
@Service
public class BCcExternalGeosCarTaxImportProvider extends BCcExternalGeosCommonImportProvider<BCiGeosCarTax, BCcExternalCarTaxEO>
		implements BCiExternalGeosCarTaxImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarTax> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSortOrderResolver sortOrderResolver = new BCcSortOrderResolver(carModelDAO::resolveExternalCarTaxMaxSortOrder);

		for (BCiGeosCarTax carTax : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carTax, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarTaxEO externalCarTaxEO = carModelDAO.findExternalCarTax(
					marketMandantEO.getMarketMandantId(),
					carTax.getCarTaxCode());

			if (externalCarTaxEO == null) {
				externalCarTaxEO = new BCcExternalCarTaxEO();

				fillRecord(externalCarTaxEO, carTax, aImportDate);
				externalCarTaxEO.setMarketMandant(marketMandantEO);
				externalCarTaxEO.setSortOrder(sortOrderResolver.getNextSortOrder(dataIdentifier.getMarketMandantId()));

				validateAndInsert(
						externalCarTaxEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarTax,
						dataIdentifier.getResultContext(),
						aImportResult);

			}
			else if (validateImportDate(externalCarTaxEO.getImportDate(), aImportDate, dataIdentifier, aImportResult)) {
				boolean isChanged = fillRecord(externalCarTaxEO, carTax, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarTaxEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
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

		List<BCcExternalCarTaxEO> externalCarTaxList = carModelDAO.getExternalCarTaxList(
				aMarketMandantId,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarTaxEO externalCarTaxEO : externalCarTaxList) {
			externalCarTaxEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarTaxEO aExternalCarTaxEO,
			BCiGeosCarTax aCarTax,
			Date aImportDate) {

		boolean isChanged = updateValue(aCarTax.getCarTaxCode(), aExternalCarTaxEO.getCarTaxCode(), aExternalCarTaxEO::setCarTaxCode, false);
		isChanged = updateValue(aCarTax.getCarTaxName(), aExternalCarTaxEO.getCarTaxName(), aExternalCarTaxEO::setCarTaxName, isChanged);
		isChanged = updateValue(BCnCarModelAttributeState.OPEN, aExternalCarTaxEO.getState(), aExternalCarTaxEO::setState, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarTaxEO, isChanged);

		return isChanged;
	}

	@Override
	protected Class<? extends BCiGeosCarTax> getExportDataClass() {
		return BCcGeosCarTax.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_TAX;
	}
}
