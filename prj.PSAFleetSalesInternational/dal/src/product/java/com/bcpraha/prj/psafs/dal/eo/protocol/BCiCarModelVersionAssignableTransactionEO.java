package com.bcpraha.prj.psafs.dal.eo.protocol;

import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignableTransactionEO}
 * </p>
 * <p>
 * Description: Car mdeol version assignable transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.03.2022 13:18
 */
public interface BCiCarModelVersionAssignableTransactionEO<T extends BCiCarModelVersionAssignableEO> extends BCiTransactionalDataEO {

	/**
	 * @return car model version assignable entity
	 */
	T getCarModelVersionAssignableEntity();

	/**
	 * @param aCarModelVersionAssignableEntity car model version assignable entity
	 */
	void setCarModelVersionAssignableEntity(T aCarModelVersionAssignableEntity);

	/**
	 * @return car model version
	 */
	BCcCarModelVersionEO getCarModelVersion();

	/**
	 * @param aCarModelVersion car model version
	 */
	void setCarModelVersion(BCcCarModelVersionEO aCarModelVersion);

	/**
	 * @return transaction
	 */
	BCcTransactionEO getTransaction();

	/**
	 * @param aTransaction transaction
	 */
	void setTransaction(BCcTransactionEO aTransaction);

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	Boolean getSelected();

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	void setSelected(Boolean aSelected);

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	Integer getCarCount();

	/**
	 * Sets discount amount.
	 *
	 * @param aDiscountAmount the discount amount
	 */
	void setCarCount(Integer aDiscountAmount);

	/**
	 * @return is deleted
	 */
	boolean isDeleted();

	/**
	 * @param aDeleted is deleted
	 */
	void setDeleted(boolean aDeleted);

}
