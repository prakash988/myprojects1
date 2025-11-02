package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiValueHistoryOTO;

/**
 * <p>
 * Title: ;@link BCiCarPlanningDataOTO}
 * </p>
 * <p>
 * Description: Car planning data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 20:03
 */
@PlTO
public interface BCiCarPlanningDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_ID_NULLABLE)
	BCcDataId getCarId();

	/**
	 * @return the production date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PRODUCTION_DATE_NULLABLE)
	Date getProductionDate();

	/**
	 * Gets planned transship point arrival date.
	 *
	 * @return the planned transship point arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_NULLABLE)
	Date getPlannedTransshipPointArrivalDate();

	/**
	 * Gets planned transship point arrival date value history list.
	 *
	 * @return the planned transship point arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getPlannedTransshipPointArrivalDateHistoryList();

	/**
	 * Gets calculated transship point arrival date.
	 *
	 * @return the calculated transship point arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CALCULATED_TP_ARRIVAL_DATE_NULLABLE)
	Date getCalculatedTransshipPointArrivalDate();

	/**
	 * @return calculated value descriptor
	 */
	@Valid
	BCiCalculatedValueDescriptorOTO getCalculatedTransshipPointArrivalDateDescriptor();

	/**
	 * Gets calculated transship point arrival date value history list
	 *
	 * @return the calculated transship point arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCalculatedTransshipPointArrivalDateHistoryList();

	/**
	 * Gets actual transship point arrival date.
	 *
	 * @return the actual transship point arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	Date getActualTransshipPointArrivalDate();

	/**
	 * Gets corrected actual transship point arrival date.
	 *
	 * @return the corrected actual transship point arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	Date getCorrectedActualTransshipPointArrivalDate();

	/**
	 * Gets corrected actual transship point arrival date value history list.
	 *
	 * @return the corrected actual transship point arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCorrectedActualTransshipPointArrivalDateHistoryList();

	/**
	 * Gets current transship point arrival date.
	 *
	 * @return the current transship point arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_TP_ARRIVAL_DATE_NULLABLE)
	Date getCurrentTransshipPointArrivalDate();

	/**
	 * Gets planned transship point departure date.
	 *
	 * @return the planned transship point departure date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_DATE_NULLABLE)
	Date getPlannedTransshipPointDepartureDate();

	/**
	 * Gets planned transship point departure date value history list.
	 *
	 * @return the planned transship point departure date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getPlannedTransshipPointDepartureDateHistoryList();

	/**
	 * Gets calculated transship point departure date.
	 *
	 * @return the calculated transship point departure date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CALCULATED_TP_DEPARTURE_DATE_NULLABLE)
	Date getCalculatedTransshipPointDepartureDate();

	/**
	 * @return calculated value descriptor
	 */
	@Valid
	BCiCalculatedValueDescriptorOTO getCalculatedTransshipPointDepartureDateDescriptor();

	/**
	 * Gets calculated transship point departure date value history list
	 *
	 * @return the calculated transship point departure date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCalculatedTransshipPointDepartureDateHistoryList();

	/**
	 * Gets actual transship point departure date.
	 *
	 * @return the actual transship point departure date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	Date getActualTransshipPointDepartureDate();

	/**
	 * Gets corrected actual transship point departure date.
	 *
	 * @return the corrected actual transship point departure date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	Date getCorrectedActualTransshipPointDepartureDate();

	/**
	 * Gets corrected actual transship point departure date value history list.
	 *
	 * @return the corrected actual transship point departure date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCorrectedActualTransshipPointDepartureDateHistoryList();

	/**
	 * @return the current transship point departure date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_TP_DEPARTURE_DATE_NULLABLE)
	Date getCurrentTransshipPointDepartureDate();

	/**
	 * @return the planned stock arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_NULLABLE)
	Date getPlannedStockArrivalDate();

	/**
	 * @return the planned stock arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getPlannedStockArrivalDateHistoryList();

	/**
	 * @return the calculated stock arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CALCULATED_STOCK_ARRIVAL_DATE_NULLABLE)
	Date getCalculatedStockArrivalDate();

	/**
	 * @return calculated value descriptor
	 */
	@Valid
	BCiCalculatedValueDescriptorOTO getCalculatedStockArrivalDateDescriptor();

	/**
	 * Gets calculated stock arrival date value history list
	 *
	 * @return the calculated stock arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCalculatedStockArrivalDateHistoryList();

	/**
	 * @return the actual stock arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	Date getActualStockArrivalDate();

	/**
	 * @return the corrected actual stock arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	Date getCorrectedActualStockArrivalDate();

	/**
	 * @return the corrected actual stock arrival date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCorrectedActualStockArrivalDateHistoryList();

	/**
	 * @return the current stock arrival date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_STOCK_ARRIVAL_DATE_NULLABLE)
	Date getCurrentStockArrivalDate();

	/**
	 * @return the planned customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DELIVERY_DATE_NULLABLE)
	Date getPlannedCustomerDeliveryDate();

	/**
	 * @return the planned customer delivery date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getPlannedCustomerDeliveryDateHistoryList();

	/**
	 * @return the calculated customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CALCULATED_CUST_DELIVERY_DATE_NULLABLE)
	Date getCalculatedCustomerDeliveryDate();

	/**
	 * @return calculated value descriptor
	 */
	@Valid
	BCiCalculatedValueDescriptorOTO getCalculatedCustomerDeliveryDateDescriptor();

	/**
	 * Gets calculated customer delivery date value history list
	 *
	 * @return the calculated customer delivery date value history list
	 */
	@Valid
	List<BCiValueHistoryOTO<Date>> getCalculatedCustomerDeliveryDateHistoryList();

	/**
	 * @return the expected customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.EXPECTED_CUST_DELIVERY_DATE_NULLABLE)
	Date getExpectedCustomerDeliveryDate();

	/**
	 * @return the reported customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.REPORTED_CUST_DELIVERY_DATE_NULLABLE)
	Date getReportedCustomerDeliveryDate();

	/**
	 * @return the actual customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	Date getActualCustomerDeliveryDate();

	/**
	 * @return the current customer delivery date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_CUST_DELIVERY_DATE_NULLABLE)
	Date getCurrentCustomerDeliveryDate();

	/**
	 * @return invoice date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.INVOICE_DATE_NULLABLE)
	Date getInvoiceDate();

	/* Field modification securities */

	/**
	 * Indicates whether "PlannedTransshipPointArrivalDate" can be modified or not
	 *
	 * @return permission level for the "PlannedTransshipPointArrivalDate" modification
	 */
	BCnPermissionLevel getPlannedTransshipPointArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualTransshipPointArrivalDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualTransshipPointArrivalDate" modification
	 */
	BCnPermissionLevel getCorrectedActualTransshipPointArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedTransshipPointDepartureDate" can be modified or not
	 *
	 * @return permission level for the "PlannedTransshipPointDepartureDate" modification
	 */
	BCnPermissionLevel getPlannedTransshipPointDepartureDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualTransshipPointDepartureDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualTransshipPointDepartureDate" modification
	 */
	BCnPermissionLevel getCorrectedActualTransshipPointDepartureDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedStockArrivalDate" can be modified or not
	 *
	 * @return permission level for the "PlannedStockArrivalDate" modification
	 */
	BCnPermissionLevel getPlannedStockArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualStockArrivalDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualStockArrivalDate" modification
	 */
	BCnPermissionLevel getCorrectedActualStockArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedCustomerDeliveryDate" can be modified or not
	 *
	 * @return permission level for the "PlannedCustomerDeliveryDate" modification
	 */
	BCnPermissionLevel getPlannedCustomerDeliveryDateModificationPermissionLevel();


	/* Action security */

	/**
	 * Indicates whether "car planning data" can be modified or not
	 *
	 * @return permission level for the "car planning data" modification
	 */
	BCnPermissionLevel getCarPlanningDataModificationPermissionLevel();

}
