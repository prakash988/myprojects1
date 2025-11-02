package com.bcpraha.prj.sdsc.bl.common.community;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnCommunityActivityGroupType}
 * </p>
 * <p>
 * Description: The community activity group type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 6. 12. 2016 23:05:51
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnCommunityActivityGroupType {
	MEMBER,
	MEMBER_IMAGE,
	FORUM_TOPIC_ARTICLE,
	GALLERY,
	GALLERY_MEDIA,
	GALLERY_MEDIA_ARTICLE
}
