package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogD5df005;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogDataIdentification;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogD5df005ImportProvider}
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
public class BCcExternalDialogD5df005ImportProvider extends BCcExternalDialogCommonImportProvider<BCiDialogD5df005> implements
		BCiExternalDialogD5df005ImportProvider {

	@Override
	protected boolean isOrderNumberSupported() {
		return true;
	}

	@Override
	protected String resolveOrderNumber(BCiDialogD5df005 aCar) {
		String orderNumber = aCar.getOrderNumber();
		return orderNumber == null ? null : orderNumber.toUpperCase();
	}

	@Override
	protected String resolveProductionOrderNumber(BCiDialogD5df005 aCar) {
		String productionOrderNumber = aCar.getProductionOrderNumber();
		return productionOrderNumber == null ? null : productionOrderNumber.toUpperCase();
	}

	@Override
	protected String resolveSalesContractNumber(BCiDialogD5df005 aCar) {
		String salesContractNumber = aCar.getSalesContractNumber();
		return salesContractNumber == null ? null : salesContractNumber.toUpperCase();
	}

	@Override
	protected Date resolveExportDate(BCiDialogD5df005 aCar) {

		String buffer = aCar.getCarLineCode()
				+ aCar.getCarBodyCode()
				+ aCar.getCarDesignCode()
				+ aCar.getCarEngineType();

		String value = buffer.trim();
		Date exportDate = parseExportDate(value);

		return exportDate;
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCar(BCiDialogDataIdentification aDataIdentification) {
		return true;
	}

	@Override
	protected boolean resolveIsPossibleToDeleteCarWithoutOrderNumber(BCiDialogD5df005 aCar) {
		return true;
	}

	@Override
	protected boolean fillExternalCarEO(BCcExternalCarEO aExternalCarEO, BCiDialogD5df005 aCar, BCiGlobalDialogCarData aGlobalCarData) {

		String oldLcdvCode = aExternalCarEO.getLcdvCode();
		fillExternalCarLcdvCodeEO(aExternalCarEO, aCar);
		String newLcdvCode = aExternalCarEO.getLcdvCode();

		boolean carBonusApplicationRelevantChanges =
				!BCsObjectUtils.objectsEqual(aExternalCarEO.getSalesContractDate(), aCar.getSalesContractDate())
						|| !BCsObjectUtils.objectsEqual(aExternalCarEO.getDealerNumber(), aCar.getDealerNumber())
						|| !BCsObjectUtils.objectsEqual(oldLcdvCode, newLcdvCode);

		/* No VIN field for this data type */
		String productionOrderNumber = resolveProductionOrderNumber(aCar);

		aExternalCarEO.setOrderDate(aCar.getOrderDate());
		aExternalCarEO.setSalesContractNumber(aCar.getSalesContractNumber());
		aExternalCarEO.setSalesContractDate(aCar.getSalesContractDate());
		aExternalCarEO.setProductionOrderNumber(productionOrderNumber);

		aExternalCarEO.setCarLineName(aCar.getCarLineName());
		aExternalCarEO.setCarModelVersion(aCar.getCarModelVersion());
		aExternalCarEO.setCarExternalEquipmentName(aCar.getCarExternalEquipmentName());
		aExternalCarEO.setCarExternalColourName(aCar.getCarExternalColourName());
		aExternalCarEO.setCarInternalEquipmentName(aCar.getCarInternalEquipmentName());
		aExternalCarEO.setCarInternalColourName(aCar.getCarInternalColourName());

		aExternalCarEO.setDealerNumber(aCar.getDealerNumber());

		aExternalCarEO.setExportDate(aGlobalCarData.getExportDate());

		return carBonusApplicationRelevantChanges;
	}

}
