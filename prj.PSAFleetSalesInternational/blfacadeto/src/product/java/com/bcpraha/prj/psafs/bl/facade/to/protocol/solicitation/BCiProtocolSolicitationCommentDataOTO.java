package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCommentDataOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation comment data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:37
 */
@PlTO
public interface BCiProtocolSolicitationCommentDataOTO extends BCiOutputDataObject {

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return document list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getDocumentList();

}
