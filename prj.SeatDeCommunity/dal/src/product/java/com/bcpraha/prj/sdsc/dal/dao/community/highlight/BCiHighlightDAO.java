package com.bcpraha.prj.sdsc.dal.dao.community.highlight;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightForGridEO;

/**
 * <p>
 * Title: {@link BCiHighlightDAO}
 * </p>
 * <p>
 * Description: The highlight DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 28.2.2019 21:35:21
 */
public interface BCiHighlightDAO extends BCiCommonDAO {

	/**
	 * Gets the highlight
	 *
	 * @param aHighlightId the identifier of the highlight
	 * @param aLockMode the lock mode
	 * @return the highlight
	 */
	BCcHighlightEO getHighlight(BCcDataId aHighlightId, LockMode aLockMode);

	/**
	 * Gets the highlight for grid EO.
	 *
	 * @param aHighlightId the identifier of the highlight
	 * @param aLockMode the lock mode
	 * @return highlight for grid EO
	 */
	BCcHighlightForGridEO getHighlightForGrid(BCcDataId aHighlightId, LockMode aLockMode);

	/**
	 * Gets highlight list
	 *
	 * @param aDepartmentId department id
	 * @param aActive active
	 * @return highlight list
	 */
	List<BCcHighlightEO> getHighlightList(BCcDataId aDepartmentId, Boolean aActive);

	/**
	 * Gets the list of all highlight items
	 *
	 * @param aDepartmentId department id
	 * @param aDataFilter data filter to apply to the criteria.
	 * @return list of highlight for grid item.
	 */
	List<BCiHighlightItemOTO> getHighlightItemList(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Highlight count.
	 *
	 * @param aDepartmentId department id
	 * @param aDataFilter data filter to apply to the criteria.
	 * @return highlight count.
	 */
	Long getHighlightCount(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts the highlight
	 *
	 * @param aHighlightEO Highlight EO
	 * @return Highlight EO
	 */
	BCcHighlightEO insertHighlight(BCcHighlightEO aHighlightEO);

	/**
	 * Delete the Highlight
	 *
	 * @param aHighlightEO Highlight EO
	 */
	void deleteHighlight(BCcHighlightEO aHighlightEO);

}
