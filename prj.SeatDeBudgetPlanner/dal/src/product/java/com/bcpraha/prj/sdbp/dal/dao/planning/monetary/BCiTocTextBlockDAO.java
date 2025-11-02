package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockTransactionEO;

/**
 * <p>
 * Title: {@link BCiTocTextBlockDAO}
 * </p>
 * <p>
 * Description: Toc Text Block DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.09.2022 10:53
 */
public interface BCiTocTextBlockDAO {

	/* Toc Text Block */

	/**
	 * Gets toc text block
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aLockMode lock mode
	 * @return toc text block
	 */
	BCcTocTextBlockEO getTocTextBlock(BCcDataId aTocTextBlockId, LockMode aLockMode);

	/**
	 * Inserts promote action
	 *
	 * @param aTocTextBlockEO toc text block EO
	 * @return reloaded promote action
	 */
	BCcTocTextBlockEO insertTocTextBlock(BCcTocTextBlockEO aTocTextBlockEO);

	/**
	 * Deletes promote action
	 *
	 * @param aTocTextBlockEO toc text block EO
	 */
	void deleteTocTextBlock(BCcTocTextBlockEO aTocTextBlockEO);

	/**
	 * @return generates code
	 */
	String generateTocTextBlockCode();

	/**
	 * Resolves whether the TOC text block is referenced or not
	 *
	 * @param aTocTextBlockId toc text block id
	 * @return <code>true</code> if the pTOC text block is referenced or not
	 */
	boolean resolveIsTocTextBlockReferenced(BCcDataId aTocTextBlockId);

	/**
	 * Gets toc text block item list
	 *
	 * @param aTransactionId excluded promote action version id
	 * @param aActive active
	 * @param aDataFilter data filter
	 * @return toc text block item list
	 */
	List<BCiTocTextBlockItemOTO> getTocTextBlockItemList(BCcDataId aTransactionId, Boolean aActive, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets toc text block item count
	 *
	 * @param aTransactionId excluded promote action version id
	 * @param aActive active
	 * @param aDataFilter data filter
	 * @return toc text block item count
	 */
	Long getTocTextBlockItemCount(BCcDataId aTransactionId, Boolean aActive, BCiDataFilterITO<?> aDataFilter);

	/* Toc Text Block Promote Action */

	/**
	 * Gets toc text block promote action item list
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aPromoteActionVersionStateCollection the promote action version state collection
	 * @param aDataFilter data filter
	 * @return toc text block promote action item list
	 */
	List<BCiTocTextBlockPromoteActionItemOTO> getTocTextBlockPromoteActionItemList(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets toc text block promote action item count
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aPromoteActionVersionStateCollection the promote action version state collection
	 * @param aDataFilter data filter
	 * @return toc text block promote action item count
	 */
	Long getTocTextBlockPromoteActionItemCount(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			BCiDataFilterITO<?> aDataFilter);

	/* Toc Text Block Transaction */

	/**
	 * Finds toc text block transaction
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aTransactionId transaction id
	 * @return toc text block transaction or null
	 */
	BCcTocTextBlockTransactionEO findTocTextBlockTransaction(BCcDataId aTocTextBlockId, BCcDataId aTransactionId);

	/**
	 * Gets toc text block transaction list
	 *
	 * @param aTransactionId transaction id
	 * @param aIsSelected is selected
	 * @return toc text block transaction list
	 */
	List<BCcTocTextBlockTransactionEO> getTocTextBlockTransactionList(BCcDataId aTransactionId, Boolean aIsSelected);

	/**
	 * Inserts toc text block transaction
	 *
	 * @param aTocTextBlockTransactionEO toc text block transaction eo
	 * @return reloaded toc text block transaction
	 */
	BCcTocTextBlockTransactionEO insertTocTextBlockTransaction(BCcTocTextBlockTransactionEO aTocTextBlockTransactionEO);

	/* Toc Category */

	/**
	 * Gets toc category
	 *
	 * @param aTocCategoryId toc category id
	 * @param aLockMode lock mode
	 * @return toc category
	 */
	BCcTocCategoryEO getTocCategory(BCcDataId aTocCategoryId, LockMode aLockMode);

	/**
	 * Gets toc category list
	 *
	 * @return toc category list
	 */
	List<BCcTocCategoryEO> getTocCategoryList();


}
