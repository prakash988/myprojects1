package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiBonusExpectedExceptions}
 * </p>
 * <p>
 * Description: Bonus expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/2/2021 2:13 PM
 */
public interface BCiBonusExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected bonus base data viewing exception
	 */
	Class<?> getExpectedBonusBaseDataViewingException();

	/**
	 * @return expected bonus base data modification exception
	 */
	Class<?> getExpectedBonusBaseDataModificationException();

	/**
	 * @return expected bonus customer recipient data viewing exception
	 */
	Class<?> getExpectedBonusCustomerRecipientDataViewingException();

	/**
	 * @return expected bonus customer recipient data modification exception
	 */
	Class<?> getExpectedBonusCustomerRecipientDataModificationException();

	/**
	 * @return expected bonus configuration data viewing exception
	 */
	Class<?> getExpectedBonusConfigurationDataViewingException();

	/**
	 * @return expected bonus configuration data viewing exception
	 */
	Class<?> getExpectedBonusConfigurationDataModificationException();

	/**
	 * @return expected bonus exclusions data viewing exception
	 */
	Class<?> getExpectedBonusExclusionsDataViewingException();

	/**
	 * @return expected bonus exclusions data modification exception
	 */
	Class<?> getExpectedBonusExclusionsDataModificationException();

	/**
	 * @return expected bonus payment data viewing exception
	 */
	Class<?> getExpectedBonusPaymentDataViewingException();

	/**
	 * @return expected bonus payment data modification exception
	 */
	Class<?> getExpectedBonusPaymentDataModificationException();
}
