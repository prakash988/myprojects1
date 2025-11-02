package com.bcpraha.prj.psafs.dal.eo.car;

/**
 * <p>
 * Title: {@link BCiCarModelDependentEO}
 * </p>
 * <p>
 * Description: Car model dependent data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2021 9:53
 */
public interface BCiCarModelDependentEO {

	/**
	 * @return car model
	 */
	BCcCarModelEO getCarModel();

	/**
	 * @return car model transaction
	 */
	BCcCarModelTransactionEO getCarModelTransaction();

	/**
	 * Gets the effective protocol value
	 *
	 * @return the protocol
	 */
	default BCiCarModelEO getEffectiveCarModel() {
		BCiCarModelEO carModelEO;
		if (this.getCarModel() != null) {
			carModelEO = this.getCarModel();
		}
		else if (this.getCarModelTransaction() != null) {
			carModelEO = this.getCarModelTransaction();
		}
		else {
			throw new IllegalStateException("The car model is not available for the car model attribute!");
		}
		return carModelEO;
	}

}
