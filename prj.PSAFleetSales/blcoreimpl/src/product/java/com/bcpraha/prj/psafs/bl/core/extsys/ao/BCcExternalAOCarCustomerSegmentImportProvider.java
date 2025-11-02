package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarCustomerSegment;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarCustomerSegment;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarCustomerSegmentImportProvider}
 * </p>
 * <p>
 * Description: External AO car customer segment import provider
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
public class BCcExternalAOCarCustomerSegmentImportProvider
		extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarCustomerSegment>
		implements BCiExternalAOCarCustomerSegmentImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarCustomerSegment> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		Integer sortOrder = BCsCommonUtils.coalesce(carDAO.resolveExternalCarCustomerSegmentMaxSortOrder(mandantEO.getMandantId()), 0);

		for (BCiAOCarCustomerSegment carCustomerSegment : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carCustomerSegment);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carCustomerSegment, carLineCache);
			BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = carDAO.findExternalCarCustomerSegment(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carCustomerSegment.getCarCustomerSegmentCode());

			if (externalCarCustomerSegmentEO == null) {
				externalCarCustomerSegmentEO = new BCcExternalCarCustomerSegmentEO();

				fillRecord(externalCarCustomerSegmentEO, carCustomerSegment, externalCarLineEO, aImportDate);
				externalCarCustomerSegmentEO.setSortOrder(++sortOrder);

				boolean isValid = validateInsert(externalCarCustomerSegmentEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarCustomerSegment(externalCarCustomerSegmentEO);
				}
			}
			else if (validateImportDate(externalCarCustomerSegmentEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarCustomerSegmentEO, carCustomerSegment, externalCarLineEO, aImportDate);
				validateUpdate(externalCarCustomerSegmentEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;

	}

	private void fillRecord(
			BCcExternalCarCustomerSegmentEO aExternalCarCustomerSegmentEO,
			BCiAOCarCustomerSegment aCarCustomerSegment,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		aExternalCarCustomerSegmentEO.setExternalCarLine(aExternalCarLineEO);
		aExternalCarCustomerSegmentEO.setCarCustomerSegmentCode(aCarCustomerSegment.getCarCustomerSegmentCode());
		aExternalCarCustomerSegmentEO.setCarCustomerSegmentName(aCarCustomerSegment.getCarCustomerSegmentName());
		aExternalCarCustomerSegmentEO.setState(aCarCustomerSegment.getState());
		aExternalCarCustomerSegmentEO.setImportDate(aImportDate);

	}

	@Override
	protected void processOutdatedData(
			BCnMandant aMandant,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcExternalCarCustomerSegmentEO> externalCarCustomerSegmentList = carDAO.getExternalCarCustomerSegmentList(
				mandantEO.getMandantId(),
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
	protected Class<? extends BCiAOCarCustomerSegment> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarCustomerSegment.class;
	}

	@Override
	public String getFilePrefix() {
		return "CLIENTELE_EXTRACT";
	}
}
