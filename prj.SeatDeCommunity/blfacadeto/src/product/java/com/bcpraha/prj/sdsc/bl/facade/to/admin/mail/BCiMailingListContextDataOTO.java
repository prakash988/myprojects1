package com.bcpraha.prj.sdsc.bl.facade.to.admin.mail;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiMailingListContextDataOTO}
 * </p>
 * <p>
 * Description: Mailing list context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.03.2024 10:54
 */
@PlTO
public interface BCiMailingListContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return mailing list
	 */
	BCcDataId getMailingListId();

	/**
	 * @return mailing list type
	 */
	BCnMailingListType getMailingListType();

}
