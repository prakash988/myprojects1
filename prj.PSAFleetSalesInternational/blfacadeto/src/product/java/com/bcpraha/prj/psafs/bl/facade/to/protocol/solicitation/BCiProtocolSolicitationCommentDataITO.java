package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCommentDataITO}
 * </p>
 * <p>
 * Description: Protocol solicitation comment data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.03.2023 14:29
 */
@PlTO
public interface BCiProtocolSolicitationCommentDataITO extends BCiInputDataObject {

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return document id list
	 */
	List<BCcDataId> getDocumentIdList();

}
