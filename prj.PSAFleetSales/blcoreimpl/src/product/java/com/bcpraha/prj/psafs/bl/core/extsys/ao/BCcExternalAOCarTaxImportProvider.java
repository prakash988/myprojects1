package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarTax;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarTax;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarTaxImportProvider}
 * </p>
 * <p>
 * Description: AO tax import provider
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
public class BCcExternalAOCarTaxImportProvider extends BCcExternalAOCommonImportProvider<BCiAOCarTax>
		implements BCiExternalAOCarTaxImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarTax> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Integer sortOrder = BCsCommonUtils.coalesce(carDAO.resolveExternalCarTaxMaxSortOrder(mandantEO.getMandantId()), 0);

		for (BCiAOCarTax carTax : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carTax);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarTaxEO externalCarTaxEO = carDAO.findExternalCarTax(
					mandantEO.getMandantId(),
					carTax.getCarTaxCode());

			if (externalCarTaxEO == null) {
				externalCarTaxEO = new BCcExternalCarTaxEO();

				fillRecord(externalCarTaxEO, carTax, aImportDate);
				externalCarTaxEO.setMandant(mandantEO);
				externalCarTaxEO.setSortOrder(++sortOrder);

				boolean isValid = validateInsert(externalCarTaxEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarTax(externalCarTaxEO);
				}
			}
			else if (validateImportDate(externalCarTaxEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarTaxEO, carTax, aImportDate);
				validateUpdate(externalCarTaxEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;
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

		List<BCcExternalCarTaxEO> externalCarTaxList = carDAO.getExternalCarTaxList(
				mandantEO.getMandantId(),
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarTaxEO externalCarTaxEO : externalCarTaxList) {
			externalCarTaxEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarTaxEO aExternalCarTaxEO,
			BCiAOCarTax aCarTax,
			Date aImportDate) {

		aExternalCarTaxEO.setCarTaxCode(aCarTax.getCarTaxCode());
		aExternalCarTaxEO.setCarTaxName(aCarTax.getCarTaxName());
		aExternalCarTaxEO.setState(BCnCarModelAttributeState.OPEN);
		aExternalCarTaxEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarTax> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarTax.class;
	}

	@Override
	public String getFilePrefix() {
		return "PF_EXTRACT";
	}
}
