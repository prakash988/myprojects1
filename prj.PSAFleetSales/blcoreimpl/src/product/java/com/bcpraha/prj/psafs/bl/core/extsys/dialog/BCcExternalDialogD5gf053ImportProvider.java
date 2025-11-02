package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogD5gf053;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogDataIdentification;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogD5gf053ImportProvider}
 * </p>
 * <p>
 * Description: External DIALOG import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 11.12.2015 13:05:43
 */
@Service
public class BCcExternalDialogD5gf053ImportProvider extends BCcExternalDialogCommonImportProvider<BCiDialogD5gf053> implements
		BCiExternalDialogD5gf053ImportProvider {

	@Override
	protected boolean isOrderNumberSupported() {
		return false;
	}

	@Override
	protected String resolveOrderNumber(BCiDialogD5gf053 aCar) {
		return null;
	}

	@Override
	protected String resolveVin(BCiDialogD5gf053 aCar) {
		String vin = super.resolveVin(aCar);
		if ((vin != null) && (vin.length() == 17)) {
			return vin;
		}

		/*
		PSAFS-1286 2019-04-17 RKU: This "VIN" can't be used. It contains completely different value than ident.

		vin = aCar.getVin();
		if ((vin != null) && (vin.length() == 17)) {
			return vin.toUpperCase();
		}
		else {
			return null;
		}
		*/

		return null;
	}

	@Override
	protected String resolveProductionOrderNumber(BCiDialogD5gf053 aCar) {
		return null;
	}

	@Override
	protected String resolveSalesContractNumber(BCiDialogD5gf053 aCar) {
		String salesContractNumber = aCar.getSalesContractNumber();
		return salesContractNumber == null ? null : salesContractNumber.toUpperCase();
	}

	@Override
	protected Date resolveExportDate(BCiDialogD5gf053 aCar) {

		String buffer = aCar.getCustomerContractUsageType()
				+ aCar.getCustomerCareType()
				+ aCar.getSalesContractNumber();

		String value = buffer.trim();
		Date exportDate = parseExportDate(value);

		return exportDate;
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCar(BCiDialogDataIdentification aDataIdentification) {
		return false;
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCarWithoutOrderNumber(BCiDialogD5gf053 aCar) {
		return false;
	}

	@Override
	protected boolean fillExternalCarEO(BCcExternalCarEO aExternalCarEO, BCiDialogD5gf053 aCar, BCiGlobalDialogCarData aGlobalCarData) {

		String oldLcdvCode = aExternalCarEO.getLcdvCode();
		fillExternalCarLcdvCodeEO(aExternalCarEO, aCar);
		String newLcdvCode = aExternalCarEO.getLcdvCode();

		boolean carBonusApplicationRelevantChanges =
				!BCsObjectUtils.objectsEqual(aExternalCarEO.getSalesContractDate(), aCar.getSalesContractDate())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getCustomerContractUsageType(), aCar.getCustomerContractUsageType())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getDealerNumber(), aCar.getDealerNumber())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getRegistrationDate(), aCar.getRegistrationDate())
						|| !BCsObjectUtils.objectsEqual(oldLcdvCode, newLcdvCode);


		/* No order number field for this data type */
		/* VIN field can't be modify because the car was found according to the VIN */

		aExternalCarEO.setSalesContractNumber(aCar.getSalesContractNumber());
		aExternalCarEO.setSalesContractDate(aCar.getSalesContractDate());
		aExternalCarEO.setRegistrationDate(aCar.getRegistrationDate());

		aExternalCarEO.setCarLicencePlate(aCar.getCarLicencePlate());

		aExternalCarEO.setCustomerCareType(aCar.getCustomerCareType());
		aExternalCarEO.setCustomerSalutationType(aCar.getCustomerSalutationType());
		aExternalCarEO.setCustomerName1(aCar.getCustomerName1());
		aExternalCarEO.setCustomerName2(aCar.getCustomerName2());
		aExternalCarEO.setStreetAndNumber(aCar.getStreetAndNumber());
		aExternalCarEO.setStreetAndNumber2(aCar.getStreetAndNumber2());
		aExternalCarEO.setCity(aCar.getCity());
		aExternalCarEO.setZip(aCar.getZip());
		aExternalCarEO.setRegion(aCar.getRegion());
		aExternalCarEO.setCountry(aCar.getCountry());
		aExternalCarEO.setPhone(aCar.getPhone());
		aExternalCarEO.setBirthday(aCar.getBirthday());

		aExternalCarEO.setCustomerContractUsageType(aCar.getCustomerContractUsageType());
		aExternalCarEO.setDealerNumber(aCar.getDealerNumber());
		aExternalCarEO.setDealerSubsidiaryNumber(aCar.getDealerSubsidiaryNumber());
		aExternalCarEO.setSalesmanNumber(aCar.getSalesmanNumber());

		aExternalCarEO.setExportDate(aGlobalCarData.getExportDate());

		return carBonusApplicationRelevantChanges;
	}

}
