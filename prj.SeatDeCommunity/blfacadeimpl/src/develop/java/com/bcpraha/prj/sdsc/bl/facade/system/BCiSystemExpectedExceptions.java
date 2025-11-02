package com.bcpraha.prj.sdsc.bl.facade.system;

/**
 * <p>
 * Title: {@link BCiSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: System expected exceptions.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2019 9:42 AM
 */
public interface BCiSystemExpectedExceptions {

	/**
	 * @return expected exception for confirm system message
	 */
	Class<?> getExpectedConfirmSystemMessageException();

	/**
	 * @return expected salesman context selection data exception.
	 */
	Class<?> getExpectedSalesmanContextSelectionDataException();

	/**
	 * @return expected get available salesman list exception.
	 */
	Class<?> getExpectedGetAvailableSalesmanListException();

	/**
	 * @return expected get available region list exception.
	 */
	Class<?> getExpectedGetAvailableRegionListException();

	/**
	 * @return expected get available district list exception.
	 */
	Class<?> getExpectedGetAvailableDistrictListException();
}
