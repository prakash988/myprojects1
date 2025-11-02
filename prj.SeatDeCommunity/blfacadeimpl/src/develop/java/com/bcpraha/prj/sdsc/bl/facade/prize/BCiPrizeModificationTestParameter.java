package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPrizeModificationTestParameter}
 * </p>
 * <p>
 * Description: Prize ITO test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojta
 * @date 23.05.2019 15:30
 */
public interface BCiPrizeModificationTestParameter {

	/**
	 * @return the active
	 */
	boolean isActive();

	/**
	 * @return the descripton
	 */
	String getDescription();

	/**
	 * @return the documentId
	 */
	BCcDataId getDocumentId();

	/**
	 * @return the prizeAvailableAt
	 */
	Date getPrizeAvailableAt();

	/**
	 * @return won at
	 */
	Date getWonAt();

	/**
	 * @return the prizeCount
	 */
	int getPrizeCount();

	/**
	 * @return the refused
	 */
	boolean isRefused();

	/**
	 * @return the salesmanId
	 */
	BCcDataId getSalesmanId();

}
