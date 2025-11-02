package com.bcpraha.prj.sdsc.bl.facade.community.member;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiMemberTOResolver}
 * </p>
 * <p>
 * Description: Member TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 20.10.2016 21:50:41
 */
public interface BCiMemberTOResolver {

	/**
	 * Gets the member info
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId Identifier of the member
	 * @return the member info
	 */
	BCiMemberInfoOTO getMemberInfo(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Gets the member info
	 *
	 * @param aSessionUser the session user
	 * @param aMemberEO the member EO
	 * @return the member info
	 */
	BCiMemberInfoOTO getMemberInfo(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO);

	/**
	 * Gets the member extended info OTO
	 *
	 * @param aSessionUser the session user
	 * @param aMemberEO the member EO
	 * @return the member extended info
	 */
	BCiMemberExtendedInfoOTO getExtendedMemberInfo(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO);

	/**
	 * Creates member
	 *
	 * @param aSessionUser the session user
	 * @param aUserEO the user
	 * @return created member
	 */
	BCcMemberEO createMember(BCiSessionUser aSessionUser, BCcUserEO aUserEO);

}
