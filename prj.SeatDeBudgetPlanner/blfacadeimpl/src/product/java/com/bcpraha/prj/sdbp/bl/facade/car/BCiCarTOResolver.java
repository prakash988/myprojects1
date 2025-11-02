package com.bcpraha.prj.sdbp.bl.facade.car;

import java.util.List;
import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterCondition;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiDateValueHistoryITO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCiCarTOResolver}
 * </p>
 * <p>
 * Description: Car TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2021 14:55
 */
public interface BCiCarTOResolver {

	/**
	 * Selects the car
	 *
	 * @param aCarEO the identifier of the car
	 * @param aTransactionEO the transaction
	 */
	void selectCar(
			BCcCarEO aCarEO,
			BCcTransactionEO aTransactionEO);

	/**
	 * Selects all cars
	 *
	 * @param aTransactionId the transaction identifier
	 * @param aProcessTask the process task
	 * @param aCarIdListSupplier car id list supplier
	 */
	void selectCars(
			BCcDataId aTransactionId,
			BCcProcessTask<Void> aProcessTask,
			Supplier<List<BCcDataId>> aCarIdListSupplier);

	/**
	 * Selects cars from document
	 *
	 * @param aTransactionId the transaction identifier
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 * @param aPlanningParameterCondition planning parameter condition
	 * @param aDocumentId document id
	 * @param aCarSelectionDocumentType car selection document type
	 * @param aProcessTask the process task
	 * @return selection result
	 */
	BCiCarSelectionResultOTO selectCars(
			BCcDataId aTransactionId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiPlanningParameterCondition aPlanningParameterCondition,
			BCcDataId aDocumentId,
			BCnCarSelectionDocumentType aCarSelectionDocumentType,
			BCcProcessTask<?> aProcessTask);

	/**
	 * Deselects the car
	 *
	 * @param aCarEO the identifier of the car
	 * @param aTransactionEO the transaction
	 */
	void deselectCar(
			BCcCarEO aCarEO,
			BCcTransactionEO aTransactionEO);

	/**
	 * Deselects all cars
	 *
	 * @param aTransactionId the transaction
	 * @param aProcessTask the process task
	 */
	void deselectCars(
			BCcDataId aTransactionId,
			BCcProcessTask<Void> aProcessTask);

	/**
	 * Updates the car data
	 *
	 * @param aSessionUser Session user
	 * @param aCarId Identifier of the car
	 * @param aPlannedTransshipPointArrivalDateValueITO The planned transship point arrival date data
	 * @param aCorrectedActualTransshipPointArrivalDateValueITO The corrected actual transship point arrival date data
	 * @param aPlannedTransshipPointDepartureDateValueITO The planned transship point departure date data
	 * @param aCorrectedActualTransshipPointDepartureDateValueITO The corrected actual transship point departure date data
	 * @param aPlannedStockArrivalDateValueITO The planned stock arrival date data
	 * @param aCorrectedActualStockArrivalDateValueITO The corrected actual stock arrival date data
	 * @param aPlannedCustomerDeliveryDateValueITO The planning customer delivery date data
	 * @param aPlanningParameterResolver Planing parameter resolver
	 * @param aIgnoreFieldPermissions Indicates if the field permission checking is ignored or not
	 */
	void modifyCarData(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId,
			BCiDateValueHistoryITO aPlannedTransshipPointArrivalDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualTransshipPointArrivalDateValueITO,
			BCiDateValueHistoryITO aPlannedTransshipPointDepartureDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualTransshipPointDepartureDateValueITO,
			BCiDateValueHistoryITO aPlannedStockArrivalDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualStockArrivalDateValueITO,
			BCiDateValueHistoryITO aPlannedCustomerDeliveryDateValueITO,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			boolean aIgnoreFieldPermissions);

	/**
	 * Gets available car brand list
	 *
	 * @param aCarBrandCondition the car brand condition
	 * @return available car brand list
	 */
	List<BCnCarBrand> getAvailableCarBrandList(BCiCarBrandCondition aCarBrandCondition);

}
