package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarOrderDataOTO}
 * </p>
 * <p>
 * Description: The car order data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/31/2021 9:58 AM
 */
@PlTO
public interface BCiCarOrderDataOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_ID_NULLABLE)
	BCcDataId getCarId();

	/**
	 * @return the dealer number of the current dealer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	String getCurrentDealerNumber();

	/**
	 * @return the dealer name of the current dealer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	String getCurrentDealerName();

	/* NADIN - order */

	/**
	 * @return the dealer number of the dealer which ordered the car in NADIN
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	String getNadinOrderDealerNumber();

	/**
	 * @return the dealer name of the dealer which ordered the car in NADIN
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	String getNadinOrderDealerName();

	/**
	 * @return the date of the order in NADIN
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DATE_NULLABLE)
	Date getNadinOrderDate();

	/**
	 * @return the date of the order cancellation
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ORDER_CANCELLATION_DATE_NULLABLE)
	Date getOrderCancellationDate();

	/* Car life cycle dates */

	/**
	 * @return the date of the importer invoice
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.IMPORTER_INVOICE_DATE_NULLABLE)
	Date getImporterInvoiceDate(); /* HPTASK marketa.jarkovska 8/31/2021 5:45 PM = Werksfaktur ? */

	/**
	 * @return the number of production week
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PRODUCTION_WEEK_NULLABLE)
	Integer getProductionWeek();

	/**
	 * @return the car status
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_LENGTH)
	String getCarStatusName();

	/**
	 * @return the date when the car arrived to the importer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ARRIVED_TO_IMPORTER_DATE_NULLABLE)
	Date getArrivedToImporterDate();

	/**
	 * @return the date when the car was shipped
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SHIPPED_FROM_IMPORTER_DATE_NULLABLE)
	Date getShippedFromImporterDate();

	/**
	 * @return the date when the invoice could be generated
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.PLANNED_INVOICE_DATE_NULLABLE)
	Date getPlannedInvoiceDate();

	/**
	 * @return the date when the car should be delivered
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.DESIRED_WEEK_DATE_NULLABLE)
	Date getDesiredWeekDate();

	/**
	 * @return the date when the car should be delivered
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SCHEDULED_WEEK_DATE_NULLABLE)
	Date getScheduledWeekDate();

	/* Order */

	/**
	 * @return the dealer number of the dealer which ordered the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	String getOrderDealerNumber();

	/**
	 * @return the dealer name of the dealer which ordered the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	String getOrderDealerName();

	/**
	 * @return the date of the car order
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.ORDER_DATE_NULLABLE)
	Date getOrderDate();

	/**
	 * @return the date of the selling contract
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_DATE_NULLABLE)
	Date getSellingContractDate();

	/**
	 * @return the date when the selling contract was reported
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_REPORT_DATE_NULLABLE)
	Date getSellingContractReportDate();

	/**
	 * @return the customer number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_LENGTH)
	String getCustomerNumber();

	/**
	 * @return the customer name
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_LENGTH)
	String getCustomerName();

	/**
	 * @return the customer category code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	String getCustomerCategoryCode();

	/**
	 * @return first registration date
	 */
	Date getFirstRegistrationDate();

	/**
	 * @return sale reporting date
	 */
	/* HPTASK simon.kohout 17.09.2021 15:30 meldedatum?  */
	Date getSaleReportingDate();

	/**
	 * @return licence plate
	 */
	String getLicensePlate();

	/**
	 * @return the list of car equipments
	 */
	@Valid
	List<BCiCarEquipmentOTO> getCarEquipmentList();
}
