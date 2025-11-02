package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;

import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignableTransactionEO}
 * </p>
 * <p>
 * Description: Car model option assignable transaction EO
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
public interface BCiCarModelOptionAssignableTransactionEO<T extends BCiCarModelOptionAssignableEO> extends BCiTransactionalDataEO {

	/**
	 * @return car model option assignable entity
	 */
	T getCarModelOptionAssignableEntity();

	/**
	 * @param aCarModelOptionAssignableEntity car model option assignable entity
	 */
	void setCarModelOptionAssignableEntity(T aCarModelOptionAssignableEntity);

	/**
	 * @return car model option
	 */
	BCcCarModelOptionEO getCarModelOption();

	/**
	 * @param aCarModelOption car model option
	 */
	void setCarModelOption(BCcCarModelOptionEO aCarModelOption);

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
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * Sets discount.
	 *
	 * @param aDiscount the discount
	 */
	void setDiscount(BigDecimal aDiscount);

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * Sets discount amount.
	 *
	 * @param aDiscountAmount the discount amount
	 */
	void setDiscountAmount(BigDecimal aDiscountAmount);

	/**
	 * @return is deleted
	 */
	boolean isDeleted();

	/**
	 * @param aDeleted is deleted
	 */
	void setDeleted(boolean aDeleted);

}
