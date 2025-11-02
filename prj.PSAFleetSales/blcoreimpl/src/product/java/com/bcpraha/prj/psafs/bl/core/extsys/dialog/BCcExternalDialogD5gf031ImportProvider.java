package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogD5gf031;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogDataIdentification;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCnExternalDialogDataIdentificationType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogD5gf031ImportProvider}
 * </p>
 * <p>
 * Description: External DIALOG import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 19. 11. 2015 10:28:43
 */
@Service
public class BCcExternalDialogD5gf031ImportProvider extends BCcExternalDialogCommonImportProvider<BCiDialogD5gf031> implements
		BCiExternalDialogD5gf031ImportProvider {

	@Override
	protected boolean isOrderNumberSupported() {
		return true;
	}

	@Override
	protected String resolveOrderNumber(BCiDialogD5gf031 aCar) {
		String orderNumber = aCar.getOrderNumber();
		return orderNumber == null ? null : orderNumber.toUpperCase();
	}

	@Override
	protected String resolveProductionOrderNumber(BCiDialogD5gf031 aCar) {
		String productionOrderNumber = aCar.getProductionOrderNumber();
		return productionOrderNumber == null ? null : productionOrderNumber.toUpperCase();
	}

	@Override
	protected String resolveSalesContractNumber(BCiDialogD5gf031 aCar) {
		String salesContractNumber = aCar.getSalesContractNumber();
		return salesContractNumber == null ? null : salesContractNumber.toUpperCase();
	}

	@Override
	protected Date resolveExportDate(BCiDialogD5gf031 aCar) {

		String buffer = aCar.getPosition()
				+ aCar.getCarLineCode()
				+ aCar.getCarBodyCode()
				+ aCar.getCarDesignCode();

		String value = buffer.trim();
		Date exportDate = parseExportDate(value);

		return exportDate;
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCar(BCiDialogDataIdentification aDataIdentification) {

		BCnExternalDialogDataIdentificationType dataIdentificationType = aDataIdentification.getDataIdentificationType();
		if (BCnExternalDialogDataIdentificationType.NO_VIN.equals(dataIdentificationType)) {
			/* If the car is identified by production number, the order will not be deleted! */
			return false;
		}

		String position = aDataIdentification.getPosition();
		return "0".equals(position);
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCarWithoutOrderNumber(BCiDialogD5gf031 aCar) {
		String vin = resolveVin(aCar);
		return StringUtils.isNotEmpty(vin);
	}

	@Override
	protected boolean fillExternalCarEO(BCcExternalCarEO aExternalCarEO, BCiDialogD5gf031 aCar, BCiGlobalDialogCarData aGlobalCarData) {

		String oldLcdvCode = aExternalCarEO.getLcdvCode();
		fillExternalCarLcdvCodeEO(aExternalCarEO, aCar);
		String newLcdvCode = aExternalCarEO.getLcdvCode();

		boolean carBonusApplicationRelevantChanges =
				!BCsObjectUtils.objectsEqual(aExternalCarEO.getSalesContractDate(), aCar.getSalesContractDate())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getRegistrationDate(), aCar.getFirstRegistrationDate())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getDealerNumber(), aCar.getDealerNumber())
						|| !BCsObjectUtils.objectsEqual(oldLcdvCode, newLcdvCode);

		String orderNumber = resolveOrderNumber(aCar);
		String vin = resolveVin(aCar);
		String productionOrderNumber = resolveProductionOrderNumber(aCar);

		aExternalCarEO.setVin(vin);
		aExternalCarEO.setOrderNumber(orderNumber);
		aExternalCarEO.setOrderDate(aCar.getOrderDate());
		aExternalCarEO.setSalesContractNumber(aCar.getSalesContractNumber());
		aExternalCarEO.setSalesContractDate(aCar.getSalesContractDate());
		aExternalCarEO.setProductionOrderNumber(productionOrderNumber);
		aExternalCarEO.setRegistrationDate(aCar.getFirstRegistrationDate());

		aExternalCarEO.setCarLineName(aCar.getCarLineName());
		aExternalCarEO.setCarModelVersion(aCar.getCarModelVersion());
		aExternalCarEO.setCarExternalEquipmentName(aCar.getCarExternalEquipmentName());
		aExternalCarEO.setCarExternalColourName(aCar.getCarExternalColourName());
		aExternalCarEO.setCarInternalEquipmentName(aCar.getCarInternalEquipmentName());
		aExternalCarEO.setCarInternalColourName(aCar.getCarInternalColourName());

		aExternalCarEO.setCarLicencePlate(aCar.getCarLicencePlate());

		aExternalCarEO.setDealerNumber(aCar.getDealerNumber());
		aExternalCarEO.setSalesmanNumber(aCar.getSalesmanNumber());

		aExternalCarEO.setExportDate(aGlobalCarData.getExportDate());

		return carBonusApplicationRelevantChanges;
	}

}
