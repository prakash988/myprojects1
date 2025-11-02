package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarCustomerSegment;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarCustomerSegment;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarCustomerSegmentImportProvider}
 * </p>
 * <p>
 * Description: External Geos car customer segment import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:12
 */
@Service
public class BCcExternalGeosCarCustomerSegmentImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarCustomerSegment, BCcExternalCarCustomerSegmentEO>
		implements BCiExternalGeosCarCustomerSegmentImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarCustomerSegment> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();
		BCcSortOrderResolver sortOrderResolver = new BCcSortOrderResolver(carModelDAO::resolveExternalCarCustomerSegmentMaxSortOrder);

		for (BCiGeosCarCustomerSegment carCustomerSegment : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carCustomerSegment, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carCustomerSegment,
					aImportDate,
					carLineCache);
			BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = carModelDAO.findExternalCarCustomerSegment(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carCustomerSegment.getCarCustomerSegmentCode());

			if (externalCarCustomerSegmentEO == null) {
				externalCarCustomerSegmentEO = new BCcExternalCarCustomerSegmentEO();

				fillRecord(externalCarCustomerSegmentEO, carCustomerSegment, externalCarLineEO, aImportDate);
				externalCarCustomerSegmentEO.setSortOrder(sortOrderResolver.getNextSortOrder(dataIdentifier.getMarketMandantId()));

				validateAndInsert(
						externalCarCustomerSegmentEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarCustomerSegment,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(externalCarCustomerSegmentEO.getImportDate(), aImportDate, dataIdentifier, aImportResult)) {
				boolean isChanged = fillRecord(externalCarCustomerSegmentEO, carCustomerSegment, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(
							externalCarCustomerSegmentEO,
							dataIdentifier.getIdentifierCode(),
							dataIdentifier.getResultContext(),
							aImportResult);
				}
			}
		}

	}

	private boolean fillRecord(
			BCcExternalCarCustomerSegmentEO aExternalCarCustomerSegmentEO,
			BCiGeosCarCustomerSegment aCarCustomerSegment,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarLineEO,
				aExternalCarCustomerSegmentEO.getExternalCarLine(),
				aExternalCarCustomerSegmentEO::setExternalCarLine,
				false);
		isChanged = updateValue(
				aCarCustomerSegment.getCarCustomerSegmentCode(),
				aExternalCarCustomerSegmentEO.getCarCustomerSegmentCode(),
				aExternalCarCustomerSegmentEO::setCarCustomerSegmentCode,
				isChanged);
		isChanged = updateValue(
				aCarCustomerSegment.getCarCustomerSegmentName(),
				aExternalCarCustomerSegmentEO.getCarCustomerSegmentName(),
				aExternalCarCustomerSegmentEO::setCarCustomerSegmentName,
				isChanged);
		isChanged = updateValue(
				aCarCustomerSegment.getState(),
				aExternalCarCustomerSegmentEO.getState(),
				aExternalCarCustomerSegmentEO::setState,
				isChanged);

		isChanged = updateImportDate(aImportDate, aExternalCarCustomerSegmentEO, isChanged);

		return isChanged;
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarCustomerSegmentEO> externalCarCustomerSegmentList = carModelDAO.getExternalCarCustomerSegmentList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO : externalCarCustomerSegmentList) {
			externalCarCustomerSegmentEO.setState(aOutdatedAttributeState);
		}

	}

	@Override
	protected Class<? extends BCiGeosCarCustomerSegment> getExportDataClass() {
		return BCcGeosCarCustomerSegment.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_CUSTOMER_SEGMENT;
	}
}
