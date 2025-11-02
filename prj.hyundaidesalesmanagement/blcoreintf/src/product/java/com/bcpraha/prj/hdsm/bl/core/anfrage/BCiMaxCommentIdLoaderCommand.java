package com.bcpraha.prj.hdsm.bl.core.anfrage;

/**
 * <p>
 * Title: {@link BCiMaxCommentIdLoaderCommand}
 * </p>
 * <p>
 * Description: Command for loading of maximal ID of comment.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 11-07-2023 11:57
 */
public interface BCiMaxCommentIdLoaderCommand {

	/**
	 * @param aIdParent identifier of the parental record
	 * @return maximal ID of the Bemerkung to the given detail
	 */
	Long getMaxIdBemerkung(final Long aIdParent);
}
