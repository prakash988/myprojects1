package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCapReference;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCapReference;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCapReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCapReferenceImportProvider}
 * </p>
 * <p>
 * Description: External Geos cap reference import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/31/2022 1:27 PM
 */
@Service
public class BCcExternalGeosCapReferenceImportProvider
		extends BCcExternalGeosCommonImportProvider<BCiGeosCapReference, BCcExternalCapReferenceEO>
		implements BCiExternalGeosCapReferenceImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCapReference> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcGeosDataCache<BCcExternalCarModelVersionEO> carModelVersionCache = new BCcGeosDataCache<>();

		for (BCiGeosCapReference capReference : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, capReference, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCapReferenceEO externalCapReferenceEO = carModelDAO.findExternalCapReference(
					dataIdentifier.getMarketMandantId(),
					capReference.getCapId(),
					capReference.getCapCode());

			BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveExternalCarModelVersion(
					dataIdentifier.getMarketMandantId(),
					capReference.getLcdvCode(),
					aImportResult,
					aImportDate,
					carModelVersionCache);

			if (externalCapReferenceEO == null) {
				BCcMarketMandantEO marketMandantEO = externalCarModelVersionEO.getMarketMandant();

				externalCapReferenceEO = new BCcExternalCapReferenceEO();

				fillRecord(externalCapReferenceEO, capReference, aImportDate);
				externalCapReferenceEO.setMarketMandant(marketMandantEO);

				validateAndInsert(
						externalCapReferenceEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCapReferenceEO,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(externalCapReferenceEO.getImportDate(), aImportDate, dataIdentifier, aImportResult)) {
				boolean isChanged = fillRecord(externalCapReferenceEO, capReference, aImportDate);
				if (isChanged) {
					validateUpdate(
							externalCapReferenceEO,
							dataIdentifier.getIdentifierCode(),
							dataIdentifier.getResultContext(),
							aImportResult);
				}
			}
			Date externalCapReferenceEffectiveDate = externalCarModelVersionEO.getExternalCapReferenceEffectiveDate();

			if (externalCapReferenceEffectiveDate == null
					|| externalCapReferenceEffectiveDate.compareTo(capReference.getCapEffectiveDate()) < 0) {
				externalCarModelVersionEO.setExternalCapReference(externalCapReferenceEO);
				externalCarModelVersionEO.setExternalCapReferenceEffectiveDate(capReference.getCapEffectiveDate());
			}
		}
	}

	private boolean fillRecord(
			BCcExternalCapReferenceEO aExternalCapReferenceEO,
			BCiGeosCapReference aCapReference,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aCapReference.getCapId(),
				aExternalCapReferenceEO.getCapIdent(),
				aExternalCapReferenceEO::setCapIdent,
				false);
		isChanged = updateValue(
				aCapReference.getCapCode(),
				aExternalCapReferenceEO.getCapCode(),
				aExternalCapReferenceEO::setCapCode,
				isChanged);
		isChanged = updateValue(
				aCapReference.getCapModelDescription(),
				aExternalCapReferenceEO.getCapModelDescription(),
				aExternalCapReferenceEO::setCapModelDescription,
				isChanged);
		isChanged = updateValue(
				aCapReference.getCapManufacturer(),
				aExternalCapReferenceEO.getManufacturer(),
				aExternalCapReferenceEO::setManufacturer,
				isChanged);
		isChanged = updateValue(
				aCapReference.getCapDerivativeDescription(),
				aExternalCapReferenceEO.getDerivativeDescription(),
				aExternalCapReferenceEO::setDerivativeDescription,
				isChanged);
		isChanged = updateValue(
				aCapReference.getCapLatestModelYear(),
				aExternalCapReferenceEO.getLatestCarModelYear(),
				aExternalCapReferenceEO::setLatestCarModelYear,
				isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCapReferenceEO, isChanged);

		return isChanged;
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return false;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId, Date aMinimalImportDate, BCnCarModelAttributeState aOutdatedAttributeState) {

	}

	@Override
	protected Class<? extends BCiGeosCapReference> getExportDataClass() {
		return BCcGeosCapReference.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAP_REFERENCE;
	}
}
