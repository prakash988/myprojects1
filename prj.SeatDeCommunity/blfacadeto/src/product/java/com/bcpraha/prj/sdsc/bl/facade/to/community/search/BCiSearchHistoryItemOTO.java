package com.bcpraha.prj.sdsc.bl.facade.to.community.search;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSearchHistoryItemOTO}
 * </p>
 * <p>
 * Description: Search history query item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 6. 2017 13:25:22
 * @version $Rev$
 */
@PlTO
public interface BCiSearchHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return query
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_NULLABLE)
	String getQuery();

}
