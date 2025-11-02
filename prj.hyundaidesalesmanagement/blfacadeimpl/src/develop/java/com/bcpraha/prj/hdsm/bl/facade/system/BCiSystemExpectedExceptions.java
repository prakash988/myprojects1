package com.bcpraha.prj.hdsm.bl.facade.system;

/**
 * <p>
 * Title: {@link BCiSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: System expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 25.25.2018 15:51
 */
public interface BCiSystemExpectedExceptions {

	/**
	 * @return expected give consent to personal data exception
	 */
	Class<?> getExpectedGiveConsentToPersonalDataException();

	/**
	 * @return expected withdraw consent to personal data exception
	 */
	Class<?> getExpectedWithdrawConsentToPersonalDataException();
}
