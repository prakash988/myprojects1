package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMemberExtendedInfoOTO}
 * </p>
 * <p>
 * Description: The member extended info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25. 10. 2016 22:50:28
 * @version $Rev$
 */
@PlTO
public interface BCiMemberExtendedInfoOTO extends BCiMemberInfoOTO {

	/**
	 * @return the member's signature
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.SIGNATURE_NULLABLE)
	String getSignature();
	
	/**
	 * @return the number of articles posted by the member
	 */
	@NotNull
	Integer getArticleCount();

}
