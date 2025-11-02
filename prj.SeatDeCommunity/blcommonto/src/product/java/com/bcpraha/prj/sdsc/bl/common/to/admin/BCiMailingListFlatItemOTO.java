package com.bcpraha.prj.sdsc.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiMailingListFlatItemOTO}
 * </p>
 * <p>
 * Description: Mailing list item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2024 12:14
 */
@BlTO
public interface BCiMailingListFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return mailing
	 */
	BCcDataId getMailingListItemId();

	/**
	 * @return email
	 */
	String getEmail();

	/**
	 * @return change date
	 */
	Date getChangeDate();
}
