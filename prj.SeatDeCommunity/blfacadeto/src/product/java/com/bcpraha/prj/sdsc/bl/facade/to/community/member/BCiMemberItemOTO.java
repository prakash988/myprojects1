package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;

/**
 * <p>
 * Title: {@link BCiMemberItemOTO}
 * </p>
 * <p>
 * Description: The member item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2016 11:12:17
 * @version $Rev$
 */
@PlTO(idProperty = "memberId")
public interface BCiMemberItemOTO extends BCiMemberInfoOTO {

	/**
	 * @return <code>true</code> if the member is logged in and online
	 */
	boolean isOnline();

	/**
	 * @return signature
	 */
	String getSignature();

	/**
	 * @return hobby description
	 */
	String getHobbyDescription();

	/* Member contact data */

	/**
	 * @return <code>true</code> when the member contact data is filled
	 */
	boolean isMemberContact();

	/**
	 * @return the identifier of the member contact
	 */
	BCcDataId getMemberContactId();

	/**
	 * @return the member contact state
	 */
	BCnMemberContactState getMemberContactState();

	/**
	 * @return the member contact change timestamp
	 */
	Long getMemberContactChangeTimestamp();

}
