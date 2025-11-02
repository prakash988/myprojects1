package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnMemberListType}
 * </p>
 * <p>
 * Description: Member browse type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.03.2019 10:02
 */
@PlEnum(generateConstants = true)
public enum BCnMemberListType {
	ALL,
	/* HPTASK simon.kohout 13.03.2019 11:34 only for classic */
	ALL_CONTACTS,
	PENDING_CONTACTS,
	ACCEPTED_CONTACTS
}
