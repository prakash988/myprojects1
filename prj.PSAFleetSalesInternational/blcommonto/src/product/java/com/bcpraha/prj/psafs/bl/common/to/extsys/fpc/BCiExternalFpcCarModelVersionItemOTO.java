package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelVersionItemOTO}
 * </p>
 * <p>
 * Description: External FPC car model version item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.01.2023 10:24
 */
@BlTO
public interface BCiExternalFpcCarModelVersionItemOTO extends BCiOutputDataObject {

	/**
	 * Gets fpc vehicle id.
	 *
	 * @return the fpc vehicle id
	 */
	BCcDataId getFpcVehicleId();

	/**
	 * @return external car model version id
	 */
	BCcDataId getExternalCarModelVersionId();

	/**
	 * Gets market mandant id.
	 *
	 * @return the market mandant id
	 */
	BCcDataId getMarketMandantId();

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	String getCarLineCode();

	/**
	 * Gets car serie code.
	 *
	 * @return the car serie code
	 */
	String getCarModelSerieCode();

	/**
	 * Gets car special serie code.
	 *
	 * @return the car special serie code
	 */
	String getCarModelSpecialSerieCode();

	/**
	 * Gets bmvs code.
	 *
	 * @return the bmvs code
	 */
	String getCarModelVersionCode();

	/**
	 * Gets car model version name.
	 *
	 * @return the car model version name
	 */
	String getCarModelVersionName();

	/**
	 * Gets commercial model code.
	 *
	 * @return the commercial model code
	 */
	String getCommercialCarModelCode();

	/**
	 * Gets commercial version code.
	 *
	 * @return the commercial version code
	 */
	String getCommercialCarModelVersionCode();

	/**
	 * Gets logistic version code.
	 *
	 * @return the logistic version code
	 */
	String getLogisticCarModelVersionCode();

	/**
	 * Gets vehicle type code.
	 *
	 * @return the vehicle type code
	 */
	String getCarUtilizationCode();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	Integer getSortOrder();

	/**
	 * Gets start date order.
	 *
	 * @return the start date order
	 */
	Date getStartDateOrder();

	/**
	 * Gets end date order.
	 *
	 * @return the end date order
	 */
	Date getEndDateOrder();

	/**
	 * @return sales date
	 */
	Date getStartDateSales();

	/**
	 * @return sales date
	 */
	Date getEndDateSales();

	/**
	 * Gets car body code.
	 *
	 * @return the car body code
	 */
	String getCarBodyCode();

	/**
	 * Gets car gear box code.
	 *
	 * @return the car gear box code
	 */
	String getCarGearBoxCode();

	/**
	 * Gets car engine code.
	 *
	 * @return the car engine code
	 */
	String getCarEngineCode();

	/**
	 * Gets car fuel code.
	 *
	 * @return the car fuel code
	 */
	String getCarFuelCode();

}
