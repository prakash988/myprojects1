package com.bcpraha.prj.sdsc.bl.common.to.community.member;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;

/**
 * <p>
 * Title: {@link BCiMemberContactMailDataOTO}
 * </p>
 * <p>
 * Description: Member contact mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19. 12. 2016 13:38:13
 * @version $Rev$
 */
public interface BCiMemberContactMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return user name
	 */
	String getUserName();

	/**
	 * @return date
	 */
	Date getDate();

	/**
	 * @return member contact state
	 */
	BCnMemberContactState getMemberContactState();

	/**
	 * @return is incoming request
	 */
	boolean isIncomingRequest();

}
